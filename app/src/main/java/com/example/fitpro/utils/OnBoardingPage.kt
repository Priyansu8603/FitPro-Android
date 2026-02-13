package com.example.fitpro.utils

import androidx.annotation.DrawableRes
import com.example.fitpro.R
sealed class OnBoardingPage(
    @DrawableRes val image: Int,
    val title: String,
    val description: String
) {

    object First : OnBoardingPage(
        image = R.drawable.first,
        title = "Fuel Your Fitness Journey",
        description = "Shop premium proteins, vitamins, and wellness supplements curated to help you achieve your fitness goals."
    )

    object Second : OnBoardingPage(
        image = R.drawable.second,
        title = "Supplements Tailored to Your Goals",
        description = "Whether it’s muscle gain, weight loss, or overall wellness — find products made just for you."
    )

    object Third : OnBoardingPage(
        image = R.drawable.third,
        title = "Seamless Shopping & Fast Delivery",
        description = "Add to cart, checkout securely, and track your orders in real time — all in one place."
    )

    companion object {
        val pages = listOf(First, Second, Third)
    }
}
