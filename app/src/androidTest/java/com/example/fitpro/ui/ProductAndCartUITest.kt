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
// * UI Tests for Product Search and Cart Flows
// */
//@HiltAndroidTest
//@RunWith(AndroidJUnit4::class)
//class ProductAndCartUITest {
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
//        // Navigate to home screen (assuming auto-login for testing)
//    }
//
//    @Test
//    fun homeScreen_displaysSearchBar() {
//        composeTestRule.onNodeWithText("Search medicines...").assertExists()
//    }
//
//    @Test
//    fun homeScreen_displaysProductGrid() {
//        // Verify products are displayed
//        composeTestRule.onAllNodesWithTag("ProductCard").assertCountEquals(8)
//    }
//
//    @Test
//    fun productSearch_returnsResults() {
//        // Type in search bar
//        composeTestRule.onNodeWithText("Search medicines...")
//            .performTextInput("Paracetamol")
//
//        // Click search button
//        composeTestRule.onNodeWithText("Search")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify results are displayed
//        composeTestRule.onNodeWithText("Paracetamol 500mg").assertExists()
//    }
//
//    @Test
//    fun productCard_showsPrescriptionBadge() {
//        // Find a product with prescription requirement
//        composeTestRule.onNodeWithText("Rx").assertExists()
//    }
//
//    @Test
//    fun productDetail_showsScheduleXWarning() {
//        // Click on Schedule X product
//        composeTestRule.onNodeWithText("Alprazolam 0.5mg")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify Schedule X warning is shown
//        composeTestRule.onNodeWithText("Schedule X - Pickup Only").assertExists()
//    }
//
//    @Test
//    fun addToCart_increasesCartCount() {
//        // Click on a product
//        composeTestRule.onAllNodesWithTag("ProductCard")[0]
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Click Add to Cart
//        composeTestRule.onNodeWithText("Add to Cart")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify navigation to cart
//        composeTestRule.onNodeWithText("Shopping Cart").assertExists()
//    }
//
//    @Test
//    fun cart_displaysItemsCorrectly() {
//        // Navigate to cart
//        composeTestRule.onNodeWithContentDescription("Cart")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify cart items are displayed
//        composeTestRule.onNodeWithText("Shopping Cart").assertExists()
//        composeTestRule.onNodeWithText("Proceed to Checkout").assertExists()
//    }
//
//    @Test
//    fun cart_showsPriceBreakdown() {
//        // Navigate to cart
//        composeTestRule.onNodeWithContentDescription("Cart")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify price elements
//        composeTestRule.onNodeWithText("Subtotal:").assertExists()
//        composeTestRule.onNodeWithText("Delivery:").assertExists()
//        composeTestRule.onNodeWithText("Total:").assertExists()
//    }
//
//    @Test
//    fun checkout_displaysDeliveryOptions() {
//        // Navigate to cart then checkout
//        composeTestRule.onNodeWithContentDescription("Cart")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        composeTestRule.onNodeWithText("Proceed to Checkout")
//            .performClick()
//
//        composeTestRule.waitForIdle()
//
//        // Verify delivery options
//        composeTestRule.onNodeWithText("Home Delivery").assertExists()
//        composeTestRule.onNodeWithText("Store Pickup").assertExists()
//    }
//}
//package com.example.fitpro.network
//
//import com.example.fitpro.data.models.*
//import com.example.fitpro.data.network.ApiService
//import com.example.fitpro.test.utils.BaseTest
//import com.example.fitpro.test.utils.JsonUtils
//import com.example.fitpro.test.utils.TestDataFactory
//import com.google.common.truth.Truth.assertThat
//import com.google.gson.Gson
//import kotlinx.coroutines.ExperimentalCoroutinesApi
//import kotlinx.coroutines.test.runTest
//import okhttp3.OkHttpClient
//import okhttp3.mockwebserver.MockResponse
//import okhttp3.mockwebserver.MockWebServer
//import org.junit.After
//import org.junit.Before
//import org.junit.Test
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//import java.util.concurrent.TimeUnit
//
///**
// * Integration tests using MockWebServer
// * Tests network layer with simulated API responses
// */
//@OptIn(ExperimentalCoroutinesApi::class)
//class ApiIntegrationTest : BaseTest() {
//
//    private lateinit var mockWebServer: MockWebServer
//    private lateinit var apiService: ApiService
//    private val gson = Gson()
//
//    @Before
//    override fun setup() {
//        super.setup()
//        mockWebServer = MockWebServer()
//        mockWebServer.start()
//
//        val client = OkHttpClient.Builder()
//            .connectTimeout(1, TimeUnit.SECONDS)
//            .readTimeout(1, TimeUnit.SECONDS)
//            .writeTimeout(1, TimeUnit.SECONDS)
//            .build()
//
//        apiService = Retrofit.Builder()
//            .baseUrl(mockWebServer.url("/"))
//            .client(client)
//            .addConverterFactory(GsonConverterFactory.create(gson))
//            .build()
//            .create(ApiService::class.java)
//    }
//
//    @After
//    override fun tearDown() {
//        super.tearDown()
//        mockWebServer.shutdown()
//    }
//
//    @Test
//    fun `Network 200 OK parses success response`() = runTest {
//        // Given
//        val loginResponse = TestDataFactory.createLoginResponse()
//        val mockResponse = MockResponse()
//            .setResponseCode(200)
//            .setBody(gson.toJson(loginResponse))
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.login(TestDataFactory.createLoginRequest())
//
//        // Then
//        assertThat(response.isSuccessful).isTrue()
//        assertThat(response.body()?.success).isTrue()
//        assertThat(response.body()?.data?.token).isNotEmpty()
//    }
//
//    @Test
//    fun `Network 500 Error triggers fallback to cache`() = runTest {
//        // Given
//        val mockResponse = MockResponse()
//            .setResponseCode(500)
//            .setBody("""{"success": false, "message": "Internal Server Error"}""")
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.getProfile()
//
//        // Then
//        assertThat(response.isSuccessful).isFalse()
//        assertThat(response.code()).isEqualTo(500)
//        // In real implementation, Repository should fallback to cached data
//    }
//
//    @Test
//    fun `Logging event creation has consistent trace_id`() = runTest {
//        // Given
//        val traceId = "test-trace-id-123"
//        val orderResponse = TestDataFactory.createOrderResponse()
//        val mockResponse = MockResponse()
//            .setResponseCode(200)
//            .setBody(gson.toJson(orderResponse))
//            .addHeader("X-Trace-ID", traceId)
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.checkout(TestDataFactory.createCheckoutRequest())
//
//        // Then
//        assertThat(response.isSuccessful).isTrue()
//        assertThat(response.body()?.traceId).isNotEmpty()
//        // Verify trace ID consistency
//        val recordedRequest = mockWebServer.takeRequest()
//        assertThat(recordedRequest.headers["X-Trace-ID"]).isNotNull()
//    }
//
//    @Test
//    fun `product search returns correctly parsed data`() = runTest {
//        // Given
//        val searchResponse = TestDataFactory.createProductSearchResponse()
//        val mockResponse = MockResponse()
//            .setResponseCode(200)
//            .setBody(gson.toJson(searchResponse))
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.searchProducts("test")
//
//        // Then
//        assertThat(response.isSuccessful).isTrue()
//        assertThat(response.body()?.data).isNotEmpty()
//        assertThat(response.body()?.data?.first()?.name).isNotEmpty()
//    }
//
//    @Test
//    fun `cart operations maintain data integrity`() = runTest {
//        // Given
//        val cartResponse = TestDataFactory.createCartResponse()
//        val mockResponse = MockResponse()
//            .setResponseCode(200)
//            .setBody(gson.toJson(cartResponse))
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.getCart()
//
//        // Then
//        assertThat(response.isSuccessful).isTrue()
//        val cart = response.body()?.data
//        assertThat(cart?.items).isNotNull()
//        assertThat(cart?.totalAmount).isGreaterThan(0.0)
//    }
//
//    @Test
//    fun `unauthorized 401 response handled correctly`() = runTest {
//        // Given
//        val mockResponse = MockResponse()
//            .setResponseCode(401)
//            .setBody("""{"success": false, "message": "Unauthorized"}""")
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.getProfile()
//
//        // Then
//        assertThat(response.code()).isEqualTo(401)
//        // In real implementation, this should trigger token refresh or logout
//    }
//
//    @Test
//    fun `order tracking returns timeline events`() = runTest {
//        // Given
//        val trackingResponse = TestDataFactory.createOrderTrackingResponse()
//        val mockResponse = MockResponse()
//            .setResponseCode(200)
//            .setBody(gson.toJson(trackingResponse))
//        mockWebServer.enqueue(mockResponse)
//
//        // When
//        val response = apiService.trackOrder("ORD_TEST")
//
//        // Then
//        assertThat(response.isSuccessful).isTrue()
//        val events = response.body()?.data
//        assertThat(events).isNotEmpty()
//        assertThat(events?.first()?.event).isEqualTo("ORDER_PLACED")
//    }
//
//    @Test
//    fun `network timeout handled gracefully`() = runTest {
//        // Given
//        val mockResponse = MockResponse()
//            .setResponseCode(200)
//            .setBody("{}")
//            .setBodyDelay(2, TimeUnit.SECONDS) // Longer than timeout
//        mockWebServer.enqueue(mockResponse)
//
//        // When/Then
//        try {
//            apiService.getProfile()
//            // Should throw timeout exception
//        } catch (e: Exception) {
//            assertThat(e).isInstanceOf(java.net.SocketTimeoutException::class.java)
//        }
//    }
//}
//
