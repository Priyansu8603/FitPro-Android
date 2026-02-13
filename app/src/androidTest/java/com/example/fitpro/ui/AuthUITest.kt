//package com.example.fitpro.ui
//
//import androidx.compose.ui.test.*
//import androidx.compose.ui.test.junit4.createAndroidComposeRule
//import androidx.test.ext.junit.runners.AndroidJUnit4
//import com.example.fitpro.MainActivity
//import dagger.hilt.android.testing.HiltAndroidRule
//import dagger.hilt.android.testing.HiltAndroidTest
//import org.junit.Before
//import org.junit.Rule
//import org.junit.Test
//import org.junit.runner.RunWith
//
///**
// * UI Tests for Authentication Flow
// * Tests the login, signup, and OTP screens
// */
//@HiltAndroidTest
//@RunWith(AndroidJUnit4::class)
//class AuthUITest {
//
//    @get:Rule(order = 0)
//    val hiltRule = HiltAndroidRule(this)
//
//    @get:Rule(order = 1)
//    val composeTestRule = createAndroidComposeRule<MainActivity>()
//
//    @Before
//    fun setup() {
//        hiltRule.inject()
//    }
//
//    @Test
//    fun loginScreen_displaysAllElements() {
//        // Verify email field exists
//        composeTestRule.onNodeWithText("Email").assertExists()
//
//        // Verify password field exists
//        composeTestRule.onNodeWithText("Password").assertExists()
//
//        // Verify login button exists
//        composeTestRule.onNodeWithText("Login").assertExists()
//
//        // Verify signup link exists
//        composeTestRule.onNodeWithText("Don't have an account? Sign up").assertExists()
//    }
//
//    @Test
//    fun loginScreen_validInput_enablesLoginButton() {
//        // Input email
//        composeTestRule.onNodeWithText("Email")
//            .performTextInput("test@example.com")
//
//        // Input password
//        composeTestRule.onNodeWithText("Password")
//            .performTextInput("password123")
//
//        // Verify login button is enabled
//        composeTestRule.onNodeWithText("Login")
//            .assertIsEnabled()
//    }
//
//    @Test
//    fun loginScreen_clickSignup_navigatesToSignupScreen() {
//        // Click signup link
//        composeTestRule.onNodeWithText("Don't have an account? Sign up")
//            .performClick()
//
//        // Wait for navigation
//        composeTestRule.waitForIdle()
//
//        // Verify we're on signup screen
//        composeTestRule.onNodeWithText("Create Account").assertExists()
//    }
//
//    @Test
//    fun signupScreen_displaysAllFields() {
//        // Navigate to signup
//        composeTestRule.onNodeWithText("Don't have an account? Sign up")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify all fields exist
//        composeTestRule.onNodeWithText("Full Name").assertExists()
//        composeTestRule.onNodeWithText("Email").assertExists()
//        composeTestRule.onNodeWithText("Mobile Number").assertExists()
//        composeTestRule.onNodeWithText("Password").assertExists()
//        composeTestRule.onNodeWithText("Sign Up").assertExists()
//    }
//
//    @Test
//    fun loginScreen_invalidEmail_showsError() {
//        // Input invalid email
//        composeTestRule.onNodeWithText("Email")
//            .performTextInput("invalid-email")
//
//        // Input password
//        composeTestRule.onNodeWithText("Password")
//            .performTextInput("password123")
//
//        // Click login
//        composeTestRule.onNodeWithText("Login")
//            .performClick()
//
//        // Wait for response
//        composeTestRule.waitForIdle()
//
//        // Error handling would show a snackbar or error message
//        // Verify error is displayed (implementation specific)
//    }
//}
//
