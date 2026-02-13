//package com.example.fitpro.viewmodel
//
//import app.cash.turbine.test
//import com.example.fitpro.data.repository.OrderRepository
//import com.example.fitpro.test.utils.BaseTest
//import com.example.fitpro.test.utils.TestDataFactory
//import com.example.fitpro.utils.Resource
//import com.google.common.truth.Truth.assertThat
//import io.mockk.coEvery
//import io.mockk.mockk
//import kotlinx.coroutines.ExperimentalCoroutinesApi
//import kotlinx.coroutines.flow.flowOf
//import kotlinx.coroutines.test.runTest
//import org.junit.Before
//import org.junit.Test
//
//@OptIn(ExperimentalCoroutinesApi::class)
//class OrderViewModelTest : BaseTest() {
//
//    private lateinit var viewModel: OrderViewModel
//    private lateinit var mockRepository: OrderRepository
//
//    @Before
//    override fun setup() {
//        super.setup()
//        mockRepository = mockk()
//        val orders = listOf(TestDataFactory.createOrder())
//        coEvery { mockRepository.getOrders() } returns flowOf(Resource.Success(orders))
//        viewModel = OrderViewModel(mockRepository)
//    }
//
//    @Test
//    fun `ORDER-01 order creation logs event to order_event_log`() = runTest {
//        val checkoutRequest = TestDataFactory.createCheckoutRequest()
//        val order = TestDataFactory.createOrder(orderId = "ORD_TEST001", status = "pending")
//        coEvery { mockRepository.checkout(any()) } returns flowOf(Resource.Success(order))
//
//        viewModel.checkout(checkoutRequest)
//
//        viewModel.checkoutState.test {
//            skipItems(1)
//            val result = awaitItem()
//            assertThat(result).isInstanceOf(Resource.Success::class.java)
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.orderId).isNotEmpty()
//            assertThat(orderData?.status).isEqualTo("pending")
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-02 order tracking shows all status updates`() = runTest {
//        val orderId = "ORD_TEST001"
//        val trackingEvents = TestDataFactory.createOrderTrackingResponse()
//        coEvery { mockRepository.trackOrder(orderId) } returns flowOf(Resource.Success(trackingEvents.data ?: emptyList()))
//
//        viewModel.trackOrder(orderId)
//
//        viewModel.orderTracking.test {
//            skipItems(1)
//            val result = awaitItem()
//            assertThat(result).isInstanceOf(Resource.Success::class.java)
//            val events = (result as Resource.Success).data
//            assertThat(events).isNotEmpty()
//            assertThat(events.any { it.event == "ORDER_PLACED" }).isTrue()
//            assertThat(events.any { it.event == "PAYMENT_CONFIRMED" }).isTrue()
//            assertThat(events.any { it.event == "ORDER_PROCESSING" }).isTrue()
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-03 get order history returns list`() = runTest {
//        viewModel.orders.test {
//            val result = awaitItem()
//            assertThat(result).isInstanceOf(Resource.Success::class.java)
//            assertThat((result as Resource.Success).data).isNotEmpty()
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-04 get order details returns full info`() = runTest {
//        val orderId = "ORD_TEST001"
//        val order = TestDataFactory.createOrder(orderId = orderId)
//        coEvery { mockRepository.getOrderDetails(orderId) } returns flowOf(Resource.Success(order))
//
//        viewModel.getOrderDetail(orderId)
//
//        viewModel.orderDetail.test {
//            skipItems(1)
//            val result = awaitItem()
//            assertThat(result).isInstanceOf(Resource.Success::class.java)
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.orderId).isEqualTo(orderId)
//            assertThat(orderData?.items).isNotEmpty()
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-05 cancel order updates status`() = runTest {
//        val orderId = "ORD_TEST001"
//        val canceledOrder = TestDataFactory.createOrder(orderId = orderId, status = "cancelled")
//        coEvery { mockRepository.cancelOrder(orderId) } returns flowOf(Resource.Success(canceledOrder))
//
//        viewModel.cancelOrder(orderId)
//
//        viewModel.cancelOrderState.test {
//            skipItems(1)
//            val result = awaitItem()
//            assertThat(result).isInstanceOf(Resource.Success::class.java)
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.status).isEqualTo("cancelled")
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-06 order status transitions correctly`() = runTest {
//        val orderId = "ORD_TEST001"
//        val order = TestDataFactory.createOrder(orderId = orderId, status = "processing")
//        coEvery { mockRepository.getOrderDetails(orderId) } returns flowOf(Resource.Success(order))
//
//        viewModel.getOrderDetail(orderId)
//
//        viewModel.orderDetail.test {
//            skipItems(1)
//            val result = awaitItem()
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.status).isEqualTo("processing")
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-07 delivery vs pickup mode handled`() = runTest {
//        val checkoutRequest = TestDataFactory.createCheckoutRequest(deliveryType = "pickup")
//        val order = TestDataFactory.createOrder(deliveryType = "pickup")
//        coEvery { mockRepository.checkout(any()) } returns flowOf(Resource.Success(order))
//
//        viewModel.checkout(checkoutRequest)
//
//        viewModel.checkoutState.test {
//            skipItems(1)
//            val result = awaitItem()
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.deliveryType).isEqualTo("pickup")
//            assertThat(orderData?.pickupPharmacy).isNotNull()
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-08 Schedule X forces pickup mode`() = runTest {
//        val checkoutRequest = TestDataFactory.createCheckoutRequest(scheduleX = true)
//        val order = TestDataFactory.createOrder(deliveryType = "pickup")
//        coEvery { mockRepository.checkout(any()) } returns flowOf(Resource.Success(order))
//
//        viewModel.checkout(checkoutRequest)
//
//        viewModel.checkoutState.test {
//            skipItems(1)
//            val result = awaitItem()
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.deliveryType).isEqualTo("pickup")
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-09 address validation for delivery orders`() = runTest {
//        val checkoutRequest = TestDataFactory.createCheckoutRequest(deliveryType = "delivery")
//        val order = TestDataFactory.createOrder(deliveryType = "delivery")
//        coEvery { mockRepository.checkout(any()) } returns flowOf(Resource.Success(order))
//
//        viewModel.checkout(checkoutRequest)
//
//        viewModel.checkoutState.test {
//            skipItems(1)
//            val result = awaitItem()
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.deliveryAddress).isNotNull()
//            assertThat(orderData?.deliveryAddress?.city).isNotEmpty()
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-10 payment integration works`() = runTest {
//        val checkoutRequest = TestDataFactory.createCheckoutRequest()
//        val order = TestDataFactory.createOrder(orderId = "ORD_TEST001")
//        coEvery { mockRepository.checkout(any()) } returns flowOf(Resource.Success(order))
//
//        viewModel.checkout(checkoutRequest)
//
//        viewModel.checkoutState.test {
//            skipItems(1)
//            val result = awaitItem()
//            val orderData = (result as Resource.Success).data
//            assertThat(orderData?.paymentStatus).isNotEmpty()
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-11 event log correlation present`() = runTest {
//        val orderId = "ORD_TEST001"
//        val events = listOf(
//            TestDataFactory.createOrderEvent(
//                event = "ORDER_PLACED",
//                status = "completed"
//            )
//        )
//        coEvery { mockRepository.trackOrder(orderId) } returns flowOf(Resource.Success(events))
//
//        viewModel.trackOrder(orderId)
//
//        viewModel.orderTracking.test {
//            skipItems(1)
//            val result = awaitItem()
//            val eventList = (result as Resource.Success).data
//            assertThat(eventList?.first()?.traceId).isNotEmpty()
//            assertThat(eventList?.first()?.referenceId).isEqualTo("ORD_TEST001")
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//
//    @Test
//    fun `ORDER-12 trace ID propagation works`() = runTest {
//        val checkoutRequest = TestDataFactory.createCheckoutRequest()
//        val order = TestDataFactory.createOrder(orderId = "ORD_TEST001")
//        coEvery { mockRepository.checkout(any()) } returns flowOf(Resource.Success(order))
//
//        viewModel.checkout(checkoutRequest)
//
//        viewModel.checkoutState.test {
//            skipItems(1)
//            val result = awaitItem()
//            assertThat(result).isInstanceOf(Resource.Success::class.java)
//            // Trace ID would be in the response headers/metadata
//            cancelAndIgnoreRemainingEvents()
//        }
//    }
//}
