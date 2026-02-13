package com.example.fitpro.data.repository


import com.example.fitpro.data.local.DataStoreManager
import javax.inject.Inject

class OnBoardingRepository@Inject constructor(
    private val onBoardingDataStore: DataStoreManager
){

    suspend fun saveOnBoardingState(completed: Boolean) {
        onBoardingDataStore.saveOnBoardingCompleted(completed)
    }
}
