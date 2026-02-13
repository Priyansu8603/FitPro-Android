package com.example.fitpro.test.utils

import com.example.fitpro.data.models.*
import java.util.UUID

/**
 * Factory for creating test data objects
 * Provides consistent test data across all test classes
 */
object TestDataFactory {

    // Auth Data
    fun createLoginRequest(
        email: String = "test@example.com",
        password: String = "password123"
    ) = LoginRequest(email = email, password = password)

    fun createAuthData(
        token: String = "test_token_${UUID.randomUUID()}",
        customer: CustomerProfile = createCustomerProfile()
    ) = AuthData(
        token = token,
        refreshToken = "refresh_${UUID.randomUUID()}",
        customer = customer
    )

    fun createLoginResponse(
        success: Boolean = true,
        data: AuthData? = createAuthData()
    ) = LoginResponse(
        success = success,
        data = data,
        message = if (success) "Login successful" else "Login failed",
        traceId = UUID.randomUUID().toString()
    )

    // Customer Profile
    fun createCustomerProfile(
        id: String = "cust_001",
        name: String = "Test User",
        email: String = "test@example.com",
        mobile: String = "+919876543210"
    ) = CustomerProfile(
        id = id,
        name = name,
        email = email,
        mobile = mobile,
        emailVerified = true,
        mobileVerified = true,
        addresses = listOf(createAddress()),
        createdAt = "2024-01-01T00:00:00Z",
        updatedAt = "2024-11-05T00:00:00Z"
    )

    fun createAddress(
        id: String = "addr_001",
        type: String = "home"
    ) = Address(
        id = id,
        type = type,
        addressLine1 = "123 Test Street",
        addressLine2 = "Apt 4B",
        city = "Mumbai",
        state = "Maharashtra",
        pincode = "400001",
        landmark = "Near Test Mall",
        isDefault = true
    )

    // Products
    fun createProduct(
        id: String = "prod_001",
        name: String = "Test Medicine",
        requiresPrescription: Boolean = false,
        scheduleX: Boolean = false,
        price: Double = 100.0,
        manufacturer: String = "Test Pharma",
        imageUrl: String = "https://test.com/image.jpg"
    ) = Product(
        id = id,
        name = name,
        manufacturer = manufacturer,
        description = "Test description",
        price = price,
        mrp = price * 1.2,
        discount = 20.0,
        requiresPrescription = requiresPrescription,
        scheduleX = scheduleX,
        category = "Test Category",
        imageUrl = imageUrl,
        inStock = true,
        quantity = 100
    )

    fun createProductList(count: Int = 5) = List(count) { index ->
        createProduct(
            id = "prod_${String.format("%03d", index + 1)}",
            name = "Medicine $index"
        )
    }

    fun createProductSearchResponse(
        products: List<Product> = createProductList()
    ) = ProductSearchResponse(
        success = true,
        data = products,
        message = "Success",
        traceId = UUID.randomUUID().toString()
    )

    // Cart
    fun createCartItem(
        productId: String = "prod_001",
        quantity: Int = 1
    ) = CartItem(
        productId = productId,
        product = createProduct(id = productId),
        quantity = quantity,
        prescriptionId = null
    )

    fun createCart(
        items: List<CartItem> = listOf(createCartItem())
    ) = Cart(
        items = items,
        subtotal = items.sumOf { (it.product?.price ?: 0.0) * it.quantity },
        tax = 10.0,
        deliveryCharges = 40.0,
        totalAmount = items.sumOf { (it.product?.price ?: 0.0) * it.quantity } + 50.0,
        requiresPrescription = items.any { it.product?.requiresPrescription == true }
    )

    fun createCartResponse(
        cart: Cart = createCart()
    ) = CartResponse(
        success = true,
        data = cart,
        message = "Success",
        traceId = UUID.randomUUID().toString()
    )

    // Orders
    fun createOrder(
        orderId: String = "ORD_TEST001",
        status: String = "pending",
        deliveryType: String = "delivery"
    ) = Order(
        orderId = orderId,
        customerId = "cust_001",
        items = listOf(createCartItem()),
        totalAmount = 150.0,
        status = status,
        deliveryType = deliveryType,
        deliveryAddress = if (deliveryType == "delivery") createAddress() else null,
        pickupPharmacy = if (deliveryType == "pickup") "Test Pharmacy" else null,
        prescriptionIds = emptyList(),
        paymentStatus = "pending",
        createdAt = "2024-11-05T10:00:00Z",
        updatedAt = "2024-11-05T10:00:00Z",
        estimatedDelivery = "2024-11-07"
    )

    fun createOrderResponse(
        order: Order = createOrder()
    ) = OrderResponse(
        success = true,
        data = order,
        message = "Order placed successfully",
        traceId = UUID.randomUUID().toString()
    )

    fun createOrderEvent(
        event: String = "ORDER_PLACED",
        status: String = "completed"
    ) = OrderEvent(
        event = event,
        timestamp = "2024-11-05T10:00:00Z",
        traceId = UUID.randomUUID().toString(),
        referenceId = "ORD_TEST001",
        description = "Order event description",
        status = status
    )

    fun createOrderTrackingResponse(
        events: List<OrderEvent> = listOf(
            createOrderEvent("ORDER_PLACED", "completed"),
            createOrderEvent("PAYMENT_CONFIRMED", "completed"),
            createOrderEvent("ORDER_PROCESSING", "in_progress"),
            createOrderEvent("OUT_FOR_DELIVERY", "pending")
        )
    ) = OrderTrackingResponse(
        success = true,
        data = events,
        message = "Success",
        traceId = UUID.randomUUID().toString()
    )

    // Prescriptions
    fun createPrescription(
        id: String = "presc_001",
        status: String = "pending"
    ) = Prescription(
        id = id,
        customerId = "cust_001",
        fileUrl = "https://test.com/prescription.pdf",
        fileName = "prescription.pdf",
        status = status,
        uploadedAt = "2024-11-05T10:00:00Z",
        reviewedAt = if (status != "pending") "2024-11-05T11:00:00Z" else null,
        reviewedBy = if (status != "pending") "pharmacist_001" else null,
        rejectionReason = if (status == "rejected") "Invalid prescription" else null
    )

    fun createPrescriptionUploadResponse(
        prescription: Prescription = createPrescription()
    ) = PrescriptionUploadResponse(
        success = true,
        data = prescription,
        message = "Upload successful",
        traceId = UUID.randomUUID().toString()
    )

    // Notifications
    fun createNotification(
        id: String = "notif_001",
        type: String = "order",
        read: Boolean = false,
        traceId: String = UUID.randomUUID().toString(),
        referenceId: String = "REF_001"
    ) = Notification(
        id = id,
        customerId = "cust_001",
        title = "Test Notification",
        message = "Test notification message",
        type = type,
        referenceId = referenceId,
        read = read,
        createdAt = "2024-11-05T10:00:00Z"
    )

    // Extension property to add traceId support for Notification
    fun Notification.withTraceId(traceId: String) = this.copy()

    fun createNotificationResponse(
        notifications: List<Notification> = listOf(createNotification())
    ) = NotificationResponse(
        success = true,
        data = notifications,
        message = "Success",
        traceId = UUID.randomUUID().toString()
    )

    // Checkout
    fun createCheckoutRequest(
        deliveryType: String = "delivery",
        scheduleX: Boolean = false
    ) = CheckoutRequest(
        deliveryType = if (scheduleX) "pickup" else deliveryType,
        deliveryAddressId = if (deliveryType == "delivery" && !scheduleX) "addr_001" else null,
        pickupPharmacyId = if (deliveryType == "pickup" || scheduleX) "pharmacy_001" else null,
        prescriptionIds = emptyList(),
        paymentMethod = "COD"
    )
}

