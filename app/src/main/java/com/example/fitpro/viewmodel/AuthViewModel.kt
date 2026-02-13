package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.dto.authenticationDto.LoginRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpRequestDto
import com.example.fitpro.data.repository.AuthRepository
import com.example.fitpro.ui.auth.LoginUiEvent
import com.example.fitpro.ui.auth.LoginUiState
import com.example.fitpro.ui.auth.OtpUiEvent
import com.example.fitpro.ui.auth.OtpUiState
import com.example.fitpro.ui.auth.SignupUiEvent
import com.example.fitpro.ui.auth.SignupUiState
import com.example.fitpro.ui.onboarding.OnBoardingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$"

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {



    init {
        viewModelScope.launch {
            authRepository.onBoardingCompleted().collect { completed ->
                _onBoardingState.value =
                    if (completed) OnBoardingState.Completed
                    else OnBoardingState.NotCompleted
            }
        }
    }

    private val _otpState = MutableStateFlow(OtpUiState())
    val otpState: StateFlow<OtpUiState> = _otpState.asStateFlow()

    val isLoggedIn: StateFlow<Boolean> =
        authRepository.isLoggedIn()
            .stateIn(
                scope = viewModelScope,
                started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5_000),
                initialValue = false
            )

    private val _onBoardingState = MutableStateFlow<OnBoardingState>(OnBoardingState.Loading)
    val onBoardingState = _onBoardingState.asStateFlow()


    private val _loginUiState = MutableStateFlow(LoginUiState())
    val loginUiState = _loginUiState.asStateFlow()

    private val _loginEvent = MutableSharedFlow<LoginUiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val loginEvent = _loginEvent.asSharedFlow()


    private val _signupUiState = MutableStateFlow(SignupUiState())
    val signupUiState = _signupUiState.asStateFlow()

    private val _signupEvent = MutableSharedFlow<SignupUiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val signupEvent = _signupEvent.asSharedFlow()

    private val _otpEvent = MutableSharedFlow<OtpUiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val otpEvent = _otpEvent.asSharedFlow()


    fun login(email: String, password: String) {
        val emailError = when {
            email.isBlank() -> "Email required"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Invalid email format"
            else -> null
        }

        val passwordError = when {
            password.isBlank() -> "Password is required"
            password.length < 8 -> "Password must be at least 8 characters"
            !password.matches(Regex(PASSWORD_REGEX)) ->
                "Password must contain letters and numbers"
            else -> null
        }

        if (emailError != null || passwordError != null) {
            _loginUiState.value = LoginUiState(
                emailError = emailError,
                passwordError = passwordError
            )
            return
        }

        _loginUiState.value = LoginUiState(isLoading = true)

        viewModelScope.launch {
            authRepository.login(
                LoginRequestDto(email, password)
            ).collect { result ->
                when (result) {

                    is NetworkResult.Loading -> {
                        _loginUiState.value = LoginUiState(isLoading = true)
                    }

                    is NetworkResult.Success -> {
                        _loginUiState.value = LoginUiState()
                        _loginEvent.emit(LoginUiEvent.Success)
                    }

                    is NetworkResult.Error -> {
                        _loginUiState.value = LoginUiState()
                        _loginEvent.emit(
                            LoginUiEvent.ShowError(
                                result.message ?: "Login failed"
                            )
                        )
                    }
                }
            }
        }
    }


    fun signup(
        name: String,
        email: String,
        phone: String,
        password: String
    ) {
        val nameError = when {
            name.isBlank() -> "Name is required"
            name.length < 3 -> "Name must be at least 3 characters"
            else -> null
        }

        val emailError = when {
            email.isBlank() -> "Email is required"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Invalid email format"
            else -> null
        }

        val phoneError = when {
            phone.isBlank() -> "Phone number required"
            phone.length < 10 -> "Invalid phone number"
            else -> null
        }

        val passwordError = when {
            password.isBlank() -> "Password required"
            password.length < 8 -> "Password must be at least 8 characters"
            !password.matches(Regex(PASSWORD_REGEX)) ->
                "Password must contain at least one uppercase letter, one lowercase letter"
            else -> null
        }

        if (
            nameError != null ||
            emailError != null ||
            phoneError != null ||
            passwordError != null ) {
            _signupUiState.value = SignupUiState(
                nameError = nameError,
                emailError = emailError,
                phoneError = phoneError,
                passwordError = passwordError
            )
            return
        }

        _signupUiState.value = SignupUiState(isLoading = true)

        viewModelScope.launch {
            authRepository.signup(
                RegisterRequestDto(name, email, password, phone)
            ).collect { result ->
                when (result) {
                    is NetworkResult.Success -> {
                        _signupUiState.value = SignupUiState()
                        _signupEvent.emit(SignupUiEvent.Success)
                    }

                    is NetworkResult.Error -> {
                        _signupUiState.value = SignupUiState()
                        _signupEvent.emit(
                            SignupUiEvent.ShowError(
                                result.message ?: "Signup failed"
                            )
                        )
                    }

                    is NetworkResult.Loading -> {
                        _signupUiState.value = SignupUiState(isLoading = true)
                    }
                }
            }
        }
    }

    fun clearLoginState() {
        _loginUiState.value = LoginUiState()
    }

    fun clearSignupState() {
        _signupUiState.value = SignupUiState()
    }

    fun clearLoginErrors() {
        val current = _loginUiState.value
        if (current.emailError != null || current.passwordError != null) {
            _loginUiState.value = current.copy(
                emailError = null,
                passwordError = null
            )
        }
    }

    fun clearSignupErrors() {
        val current = _signupUiState.value
        if (
            current.nameError != null ||
            current.emailError != null ||
            current.phoneError != null ||
            current.passwordError != null ) {
            _signupUiState.value = current.copy(
                nameError = null,
                emailError = null,
                phoneError = null,
                passwordError = null,
            )
        }
    }

    fun verifyOtp(
        phoneNumber: String,
        otp: String,
        purpose: String = "REGISTRATION"
    ) {

        val otpError = when {
            otp.isBlank() -> "OTP is required"
            otp.length < 4 -> "Invalid OTP"
            else -> null
        }

        if (otpError != null) {
            _otpState.value = OtpUiState(otpError = otpError)
            return
        }

        _otpState.value = OtpUiState(isLoading = true)

        viewModelScope.launch {
            authRepository.verifyOtp(
                VerifyOtpRequestDto(
                    phoneNumber = phoneNumber,
                    otpCode = otp,
                    purpose = purpose
                )
            ).collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _otpState.value = OtpUiState(isLoading = true)
                    }

                    is NetworkResult.Success -> {
                        _otpState.value = OtpUiState()
                        _otpEvent.emit(OtpUiEvent.Success)
                    }

                    is NetworkResult.Error -> {
                        _otpState.value = OtpUiState()
                        _otpEvent.emit(
                            OtpUiEvent.ShowError(
                                result.message ?: "OTP verification failed"
                            )
                        )
                    }
                }
            }
        }
    }

    fun setOnBoardingCompleted(completed: Boolean) {
        viewModelScope.launch {
            authRepository.setOnBoardingCompleted(completed)
        }
    }


    fun clearOtpState() {
        _otpState.value = OtpUiState()
    }


    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }
}
