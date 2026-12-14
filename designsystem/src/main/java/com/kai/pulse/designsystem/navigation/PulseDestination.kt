package com.kai.pulse.designsystem.navigation

import com.kai.pulse.designsystem.R

enum class PulseDestination(val title: String) {
    FRIENDS("Friends"),
    LAB("Lab"),
    PROFILE("Profile")
}

fun PulseDestination.getIcon(isSelected: Boolean) : Int{
    return when(this){
        PulseDestination.FRIENDS -> R.drawable.ic_friends
        PulseDestination.LAB -> if (isSelected) R.drawable.ic_lab_full else R.drawable.ic_lab_half
        PulseDestination.PROFILE -> R.drawable.ic_profile
    }
}
