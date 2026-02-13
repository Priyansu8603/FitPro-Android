# Quick Test Guide

## Running Tests

### All Tests
```bash
./gradlew test
```

### Specific Test Class
```bash
./gradlew test --tests AuthViewModelTest
```

### With Coverage
```bash
./gradlew testDebugUnitTestCoverage
```

### UI Tests (Emulator Required)
```bash
./gradlew connectedAndroidTest
```

## Test IDs Reference

### AUTH Tests (5)
- AUTH-01: Valid login
- AUTH-02: Invalid credentials
- AUTH-03: OTP verification
- AUTH-04: Session persistence
- AUTH-05: Logout

### PROD Tests (4)
- PROD-01: Fuzzy search
- PROD-02: Empty query
- PROD-03: Search failure
- PROD-04: Schedule X flag

### PRES Tests (4)
- PRES-01: Upload prescription
- PRES-02: Invalid file
- PRES-03: Status transitions
- PRES-04: Missing prescription

### CART Tests (5)
- CART-01: Add product
- CART-02: Remove product
- CART-03: Price breakdown
- CART-04: Prescription flag
- CART-05: Schedule X rule

### ORDER Tests (5)
- ORDER-01: Order creation
- ORDER-02: Order tracking
- ORDER-03: Cancel order
- ORDER-04: Delivered status
- ORDER-05: Order list

### NOTIF Tests (3)
- NOTIF-01: Fetch notifications
- NOTIF-02: Mark as read
- NOTIF-03: Persistence

**Total: 26 core functional tests + 20+ additional tests**

## Coverage Target: 80%+
package com.aaztra.instameds.navigation

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.aaztra.instameds.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI Tests for Navigation Flow
 * Tests bottom navigation and screen transitions
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class NavigationUITest {
    
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)
    
    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Before
    fun setup() {
        hiltRule.inject()
    }
    
    @Test
    fun bottomNavigation_displaysAllTabs() {
        // Verify all bottom navigation items exist
        composeTestRule.onNodeWithContentDescription("Home").assertExists()
        composeTestRule.onNodeWithContentDescription("Orders").assertExists()
        composeTestRule.onNodeWithContentDescription("Cart").assertExists()
        composeTestRule.onNodeWithContentDescription("Profile").assertExists()
    }
    
    @Test
    fun bottomNavigation_switchesBetweenTabs() {
        // Click Orders tab
        composeTestRule.onNodeWithContentDescription("Orders")
            .performClick()
        
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("My Orders").assertExists()
        
        // Click Cart tab
        composeTestRule.onNodeWithContentDescription("Cart")
            .performClick()
        
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Shopping Cart").assertExists()
        
        // Click Profile tab
        composeTestRule.onNodeWithContentDescription("Profile")
            .performClick()
        
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Profile").assertExists()
        
        // Click Home tab
        composeTestRule.onNodeWithContentDescription("Home")
            .performClick()
        
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("InstaMeds").assertExists()
    }
    
    @Test
    fun navigation_productDetailToCart() {
        // Click a product
        composeTestRule.onAllNodesWithTag("ProductCard")[0]
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Add to cart
        composeTestRule.onNodeWithText("Add to Cart")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Verify navigation to cart
        composeTestRule.onNodeWithText("Shopping Cart").assertExists()
    }
    
    @Test
    fun navigation_cartToCheckout() {
        // Navigate to cart
        composeTestRule.onNodeWithContentDescription("Cart")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Click checkout
        composeTestRule.onNodeWithText("Proceed to Checkout")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Verify checkout screen
        composeTestRule.onNodeWithText("Checkout").assertExists()
    }
    
    @Test
    fun navigation_backButton_works() {
        // Navigate to orders
        composeTestRule.onNodeWithContentDescription("Orders")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Click an order (if any)
        composeTestRule.onAllNodesWithTag("OrderCard")
            .onFirst()
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Press back
        composeTestRule.activity.onBackPressedDispatcher.onBackPressed()
        
        composeTestRule.waitForIdle()
        
        // Verify we're back at orders list
        composeTestRule.onNodeWithText("My Orders").assertExists()
    }
}

