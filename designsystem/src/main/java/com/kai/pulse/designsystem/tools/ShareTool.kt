package com.kai.pulse.designsystem.tools

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.view.View
import android.view.View.MeasureSpec
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCompositionContext
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.core.content.FileProvider
import androidx.core.graphics.createBitmap
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

/**
 * Remembers a renderer that turns Compose content into a PNG file.
 *
 * The returned suspending function renders its content at the current window width and lets the
 * content determine its height. It waits for the first successful composition, then measures and
 * draws the content into a bitmap. View operations run on the main thread; PNG encoding and file
 * writing run on the IO dispatcher.
 *
 * The renderer temporarily attaches a transparent [ComposeView] to the current Android content
 * root. It requires a measurable window width and content with a positive measured height. It does
 * not wait for asynchronous resources, such as remotely loaded images, to finish loading.
 *
 * The generated file is stored under the app's cache directory in `shareable/`. The caller owns the
 * returned file and should delete it when it is no longer needed. When sharing it with another app,
 * keep it available long enough for the receiving app to read it through a `FileProvider` URI.
 *
 * Example:
 * ```
 * @Composable
 * fun ShareReceiptButton() {
 *     val renderPng = rememberComposablePngRenderer()
 *     val scope = rememberCoroutineScope()
 *
 *     Button(onClick = {
 *         scope.launch {
 *             val file = renderPng {
 *                 ReceiptContent()
 *             }
 *             // Share file through FileProvider, then delete it when it is no longer needed.
 *         }
 *     }) {
 *         Text("Share receipt")
 *     }
 * }
 * ```
 *
 * @return A suspending function that accepts composable content and returns its PNG file.
 * @throws IllegalArgumentException if the window width or rendered content height is not positive.
 * @throws IllegalStateException if the Android content root cannot be found or PNG encoding fails.
 */
@Composable
fun rememberComposablePngRenderer(): suspend (
    @Composable () -> Unit
) -> File {
    val context = LocalContext.current
    val hostView = LocalView.current
    val parentComposition = rememberCompositionContext()
    val density = LocalDensity.current
    val layoutDirection = LocalLayoutDirection.current
    val widthPx = LocalWindowInfo.current.containerSize.width

    require(widthPx > 0) {
        "The current window has no measurable width"
    }

    return remember(
        context,
        hostView,
        parentComposition,
        density,
        layoutDirection,
        widthPx
    ) {
        suspend { content ->
            val bitmap = withContext(Dispatchers.Main.immediate) {
                val parent = hostView.rootView
                    .findViewById<ViewGroup>(android.R.id.content)
                    ?: error("Could not find the Android content root")

                val view = ComposeView(context)
                val ready = CompletableDeferred<Unit>()

                view.alpha = 0f
                view.importantForAccessibility =
                    View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS

                try {
                    // Attach first so the view inherits valid tree owners.
                    parent.addView(
                        view,
                        ViewGroup.LayoutParams(
                            widthPx,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                        )
                    )

                    view.setParentCompositionContext(parentComposition)

                    view.setContent {
                        CompositionLocalProvider(
                            LocalDensity provides density,
                            LocalLayoutDirection provides layoutDirection
                        ) {
                            SideEffect {
                                ready.complete(Unit)
                            }

                            content()
                        }
                    }

                    // Wait for the first successful composition.
                    ready.await()

                    view.measure(
                        MeasureSpec.makeMeasureSpec(
                            widthPx,
                            MeasureSpec.EXACTLY
                        ),
                        MeasureSpec.makeMeasureSpec(
                            0,
                            MeasureSpec.UNSPECIFIED
                        )
                    )

                    val heightPx = view.measuredHeight

                    require(heightPx > 0) {
                        "Composable has no measurable height"
                    }

                    view.layout(0, 0, widthPx, heightPx)

                    createBitmap(widthPx, heightPx).also { result ->
                        view.draw(Canvas(result))
                    }
                } finally {
                    parent.removeView(view)
                    view.disposeComposition()
                }
            }

            try {
                withContext(Dispatchers.IO) {
                    val reportsCacheDir = File(context.cacheDir, "shareable").apply {
                        mkdirs()
                    }
                    val file = File.createTempFile(
                        "shared_image_",
                        ".png",
                        reportsCacheDir
                    )

                    try {
                        FileOutputStream(file).use { output ->
                            check(
                                bitmap.compress(
                                    Bitmap.CompressFormat.PNG,
                                    100,
                                    output
                                )
                            ) {
                                "PNG encoding failed"
                            }
                        }

                        file
                    } catch (e: Exception) {
                        file.delete()
                        throw e
                    }
                }
            } finally {
                bitmap.recycle()
            }
        }
    }
}

internal fun shareText(
    context: Context,
    text: String,
    title: String
) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    val chooser = Intent.createChooser(intent, title)
    context.startActivity(chooser)
}

internal fun sharePng(context: Context, file: File, title: String) {
    val uri: Uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        file
    )
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "application/octet-stream"
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(intent, title))
}