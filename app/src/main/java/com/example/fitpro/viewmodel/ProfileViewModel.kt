    package com.example.fitpro.viewmodel

    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import com.example.fitpro.data.network.NetworkResult
    import com.example.fitpro.data.network.dto.profileDto.ProfileUpdateRequest
    import com.example.fitpro.data.repository.ProfileRepository
    import com.example.fitpro.ui.profile.ProfileUiEvent
    import com.example.fitpro.ui.profile.ProfileUiState
    import com.example.fitpro.ui.profile.UpdateProfileUiEvent
    import com.example.fitpro.ui.profile.UpdateProfileUiState
    import dagger.hilt.android.lifecycle.HiltViewModel
    import kotlinx.coroutines.flow.MutableSharedFlow
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.asSharedFlow
    import kotlinx.coroutines.flow.asStateFlow
    import kotlinx.coroutines.launch
    import javax.inject.Inject

    @HiltViewModel
    class ProfileViewModel @Inject constructor(
        private val profileRepository: ProfileRepository
    ) : ViewModel() {

        private val _profileUiState = MutableStateFlow(ProfileUiState())
        val profileUiState = _profileUiState.asStateFlow()

        private val _profileUiEvent = MutableSharedFlow<ProfileUiEvent>()
        val profileUiEvent = _profileUiEvent.asSharedFlow()


        private val _updateProfileUiState =
            MutableStateFlow(UpdateProfileUiState())
        val updateProfileUiState = _updateProfileUiState.asStateFlow()

        private val _updateProfileEvent =
            MutableSharedFlow<UpdateProfileUiEvent>()
        val updateProfileEvent = _updateProfileEvent.asSharedFlow()



        fun loadProfile() {
            viewModelScope.launch {
                profileRepository.getProfile().collect { result ->
                    when (result) {

                        is NetworkResult.Loading -> {
                            _profileUiState.value =
                                ProfileUiState(isLoading = true)
                        }

                        is NetworkResult.Success -> {
                            _profileUiState.value =
                                ProfileUiState(profile = result.data)
                        }

                        is NetworkResult.Error -> {
                            _profileUiState.value =
                                ProfileUiState(errorMessage = result.message)
                        }
                    }
                }
            }
        }

        fun onProfileItemClick(event: ProfileUiEvent) {
            viewModelScope.launch {
                _profileUiEvent.emit(event)
            }
        }

        fun updateProfile(request: ProfileUpdateRequest) {
            viewModelScope.launch {
                profileRepository.updateProfile(request).collect { result ->
                    when (result) {

                        is NetworkResult.Loading -> {
//                            _updateProfileUiState.value =
//                                UpdateProfileUiState(isLoading = true)
                        }

                        is NetworkResult.Success -> {
//                            _updateProfileUiState.value =
//                                UpdateProfileUiState()
//
//                            _updateProfileEvent.emit(
//                                UpdateProfileUiEvent.ShowSuccessDialog
//                            )
                        }

                        is NetworkResult.Error -> {
//                            _updateProfileUiState.value =
//                                UpdateProfileUiState(
//                                    errorMessage = result.message
//                                )
                        }
                    }
                }
            }
        }
    }

