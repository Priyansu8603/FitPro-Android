package com.example.fitpro.data.repository

import com.example.fitpro.data.mock.Banner
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.SupplementsApiService
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject


class BannerRepositoryImpl @Inject constructor(
    private val apiService: SupplementsApiService
) : BannerRepository {

    override suspend fun getBanners(): Flow<NetworkResult<List<Banner>>> = flow {

        emit(NetworkResult.Loading)

        // Simulate network delay
        delay(6000)

        val dummyBanners = listOf(
            Banner(
                id = "B001",
                imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768900249/ChatGPT_Image_Jan_20_2026_02_39_18_PM_vsgbtz.png",
                title = "Flat 20% Off on Whey Protein",
                deepLink = "",
                subtitle = "Limited Time Offer"
            ),
            Banner(
                id = "B002",
                imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768899915/Screenshot_2026-01-20_143101_k1r8af.png",
                title = "Buy 1 Get 1 Free Supplements",
                deepLink = "",
                subtitle = "Stock Up Now"
            ),
            Banner(
                id = "B003",
                imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768899916/Screenshot_2026-01-20_143228_vcodu1.png",
                title = "New Arrival – Plant Protein",
                deepLink = "",
                subtitle = "Try It Today"
            ),
            Banner(
                id = "B004",
                imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768899915/Screenshot_2026-01-20_143119_up8dqp.png",
                title = "Mass Gainers Sale",
                deepLink = "",
                subtitle = "Bulk Up Now"
            ),
            Banner(
                id = "B005",
                imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768899882/ChatGPT_Image_Jan_20_2026_02_29_29_PM_nkbhdm.png",
                title = "Up To 30% Off On Vitamins",
                deepLink = "",
                subtitle = "Stay Healthy"
            )
        )

        emit(NetworkResult.Success(200,dummyBanners))
    }
}