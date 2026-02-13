package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import com.example.fitpro.data.repository.OnBoardingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class OnBoardingViewModel @Inject constructor(
    private val onboardingRepository: OnBoardingRepository
) : ViewModel() {


}
