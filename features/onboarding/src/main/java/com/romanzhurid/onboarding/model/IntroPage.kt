package com.romanzhurid.onboarding.model

import com.romanzhurid.brandbook.R

data class IntroPage(
    val title: Int,
    val description: Int,
) {
    companion object {
        fun getPages() = listOf(
            IntroPage(
                title = R.string.onboarding__bus_schedules_title,
                description = R.string.onboarding__bus_schedules_description
            ),
        )
    }
}