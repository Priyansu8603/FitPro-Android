//package com.example.fitpro.viewmodel
//
//import app.cash.turbine.test
//import com.example.fitpro.test.repository.FakeAuthRepository
//import com.example.fitpro.test.utils.BaseTest
//import com.example.fitpro.utils.Resource
//import com.google.common.truth.Truth.assertThat
//import kotlinx.coroutines.ExperimentalCoroutinesApi
//import kotlinx.coroutines.test.runTest
//import org.junit.Before
//import org.junit.Test
//
///**
// * Unit tests for AuthViewModel
// * Tests: AUTH-01 to AUTH-05
// */
//@OptIn(ExperimentalCoroutinesApi::class)
//class AuthViewModelTest : BaseTest() {
//
//    private lateinit var viewModel: AuthViewModel
//    private lateinit var fakeRepository: FakeAuthRepository
//
//    @Before
//    override fun setup() {
//        super.setup()
//        fakeRepository = FakeAuthRepository()
//        viewModel = AuthViewModel(fakeRepository)
//    }
//
//    @Test
//    fun `AUTH-01 valid login redirects to home with token saved`() = runTest {
//        // Given
//        val email = "test@example.com"
//        val password = "password123"
//        fakeRepository.shouldReturnError = false
//
//        // When & Then
//        viewModel.loginState.test {
//            // Initial state should be null
//            assertThat(awaitItem()).isNull()
//
//            // Trigger login action
//            viewModel.login(email, password)
//
//            // Should emit Loading first
//            val loadingState = awaitItem()
//            assertThat(loadingState).isInstanceOf(Resource.Loading::class.java)
//
//            // Then Success
//            val successState = awaitItem()
//            assertThat(successState).isInstanceOf(Resource.Success::class.java)
//            assertThat((successState as Resource.Success<*>).data).isNotNull()
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `AUTH-02 invalid credentials display error and stay on login`() = runTest {
//        // Given
//        val email = "invalid@example.com"
//        val password = "wrongpassword"
//        fakeRepository.shouldReturnError = true
//        fakeRepository.errorMessage = "Invalid credentials"
//
//        // When & Then
//        viewModel.loginState.test {
//            // Initial state should be null
//            assertThat(awaitItem()).isNull()
//
//            // Trigger login action
//            viewModel.login(email, password)
//
//            // Should emit Loading first
//            assertThat(awaitItem()).isInstanceOf(Resource.Loading::class.java)
//
//            // Then Error
//            val errorState = awaitItem()
//            assertThat(errorState).isInstanceOf(Resource.Error::class.java)
//            assertThat((errorState as Resource.Error<*>).message).contains("Invalid credentials")
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `AUTH-03 OTP verification success auto-login user`() = runTest {
//        // Given
//        val mobile = "+919876543210"
//        val validOtp = "123456"
//        fakeRepository.shouldReturnError = false
//
//        // When & Then
//        viewModel.loginState.test {
//            // Initial state should be null
//            assertThat(awaitItem()).isNull()
//
//            // Trigger OTP verification
//            viewModel.verifyOtp(mobile, validOtp)
//
//            // Should emit Loading first
//            assertThat(awaitItem()).isInstanceOf(Resource.Loading::class.java)
//
//            // Then Success
//            val successState = awaitItem()
//            assertThat(successState).isInstanceOf(Resource.Success::class.java)
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `AUTH-03b invalid OTP shows error`() = runTest {
//        // Given
//        val mobile = "+919876543210"
//        val invalidOtp = "000000"
//
//        // When & Then
//        viewModel.loginState.test {
//            // Initial state should be null
//            assertThat(awaitItem()).isNull()
//
//            // Trigger OTP verification with invalid OTP
//            viewModel.verifyOtp(mobile, invalidOtp)
//
//            // Should emit Loading first
//            assertThat(awaitItem()).isInstanceOf(Resource.Loading::class.java)
//
//            // Then Error
//            val errorState = awaitItem()
//            assertThat(errorState).isInstanceOf(Resource.Error::class.java)
//            assertThat((errorState as Resource.Error<*>).message).contains("Invalid OTP")
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `AUTH-04 session persistence returns isLoggedIn true`() = runTest {
//        // Given
//        fakeRepository.isUserLoggedIn = true
//
//        // When
//        viewModel.isLoggedIn.test {
//            // Then
//            val isLoggedIn = awaitItem()
//            assertThat(isLoggedIn).isTrue()
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `AUTH-05 logout clears local storage`() = runTest {
//        // Given
//        fakeRepository.isUserLoggedIn = true
//
//        // When
//        viewModel.logout()
//
//        // Advance dispatcher to ensure logout completes
//        testScheduler.advanceUntilIdle()
//
//        // Then - verify repository state changed
//        assertThat(fakeRepository.isUserLoggedIn).isFalse()
//    }
//
//    @Test
//    fun `signup with valid data creates new user`() = runTest {
//        // Given
//        val name = "New User"
//        val email = "newuser@example.com"
//        val mobile = "+919999999999"
//        val password = "newpassword"
//        fakeRepository.shouldReturnError = false
//
//        // When & Then
//        viewModel.signupState.test {
//            // Initial state should be null
//            assertThat(awaitItem()).isNull()
//
//            // Trigger signup action
//            viewModel.signup(name, email, mobile, password)
//
//            // Should emit Loading first
//            assertThat(awaitItem()).isInstanceOf(Resource.Loading::class.java)
//
//            // Then Success
//            val successState = awaitItem()
//            assertThat(successState).isInstanceOf(Resource.Success::class.java)
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `resetState clears login and signup states`() = runTest {
//        // Given - trigger login first
//        viewModel.login("test@example.com", "password")
//
//        // When
//        viewModel.resetState()
//
//        // Then
//        viewModel.loginState.test {
//            val state = awaitItem()
//            assertThat(state).isNull()
//
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//}
