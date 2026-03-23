package com.example.assignment3.data

import androidx.annotation.DrawableRes

data class DayTip(
    val day: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)