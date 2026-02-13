package com.example.fitpro.data.network

//
//class MockApiService(private val context: Context) : ApiService {
//
//    private val gson = Gson()
//
//    private fun generateTraceId(): String = UUID.randomUUID().toString()
//
//    private fun loadJsonFromAssets(fileName: String): String {
//        return try {
//            context.assets.open("mock/$fileName").bufferedReader().use { it.readText() }
//        } catch (e: Exception) {
//            "{}"
//        }
//    }
//
//    override suspend fun login(request: LoginRequest): Response<LoginResponse> {
//        val json = loadJsonFromAssets("login_response.json")
//        val response = gson.fromJson(json, LoginResponse::class.java)
//        return Response.success(response)
//    }
//
//    override suspend fun signup(request: Map<String, String>): Response<LoginResponse> {
//        val json = loadJsonFromAssets("signup_response.json")
//        val response = gson.fromJson(json, LoginResponse::class.java)
//        return Response.success(response)
//    }
//
//    override suspend fun verifyOtp(request: Map<String, String>): Response<LoginResponse> {
//        val json = loadJsonFromAssets("login_response.json")
//        val response = gson.fromJson(json, LoginResponse::class.java)
//        return Response.success(response)
//    }
//
//    override suspend fun getProfile(): Response<ApiResponse<CustomerProfile>> {
//        val json = loadJsonFromAssets("profile.json")
//        val profile = gson.fromJson(json, CustomerProfile::class.java)
//        return Response.success(ApiResponse(true, profile, "Success", generateTraceId()))
//    }
//
//    override suspend fun updateProfile(profile: CustomerProfile): Response<ApiResponse<CustomerProfile>> {
//        return Response.success(ApiResponse(true, profile, "Profile updated", generateTraceId()))
//    }
//
//    override suspend fun searchProducts(query: String): Response<ProductSearchResponse> {
//        val json = loadJsonFromAssets("products.json")
//        val products = gson.fromJson(json, Array<Product>::class.java).toList()
//        val filtered = products.filter { it.name.contains(query, ignoreCase = true) }
//        return Response.success(ProductSearchResponse(true, filtered, "Success", generateTraceId()))
//    }
//
//    override suspend fun getProductDetail(productId: String): Response<ApiResponse<Product>> {
//        val json = loadJsonFromAssets("product_detail.json")
//        val product = gson.fromJson(json, Product::class.java)
//        return Response.success(ApiResponse(true, product, "Success", generateTraceId()))
//    }
//
//    override suspend fun getRecommendedProducts(): Response<ProductSearchResponse> {
//        val json = loadJsonFromAssets("products.json")
//        val products = gson.fromJson(json, Array<Product>::class.java).toList()
//        return Response.success(ProductSearchResponse(true, products.take(8), "Success", generateTraceId()))
//    }
//
//    override suspend fun getCart(): Response<CartResponse> {
//        val json = loadJsonFromAssets("cart.json")
//        val cart = gson.fromJson(json, Cart::class.java)
//        return Response.success(CartResponse(true, cart, "Success", generateTraceId()))
//    }
//
//    override suspend fun addToCart(request: Map<String, Any>): Response<CartResponse> {
//        val json = loadJsonFromAssets("cart.json")
//        val cart = gson.fromJson(json, Cart::class.java)
//        return Response.success(CartResponse(true, cart, "Item added", generateTraceId()))
//    }
//
//    override suspend fun removeFromCart(productId: String): Response<CartResponse> {
//        val json = loadJsonFromAssets("cart.json")
//        val cart = gson.fromJson(json, Cart::class.java)
//        val updatedCart = cart.copy(items = cart.items.filter { it.productId != productId })
//        return Response.success(CartResponse(true, updatedCart, "Item removed", generateTraceId()))
//    }
//
//    override suspend fun getOrders(): Response<ApiResponse<List<Order>>> {
//        val json = loadJsonFromAssets("order_list.json")
//        val orders = gson.fromJson(json, Array<Order>::class.java).toList()
//        return Response.success(ApiResponse(true, orders, "Success", generateTraceId()))
//    }
//
//    override suspend fun getOrderDetails(orderId: String): Response<OrderResponse> {
//        val json = loadJsonFromAssets("order_list.json")
//        val orders = gson.fromJson(json, Array<Order>::class.java).toList()
//        val order = orders.firstOrNull { it.orderId == orderId } ?: orders.first()
//        return Response.success(OrderResponse(true, order, "Success", generateTraceId()))
//    }
//
//    override suspend fun trackOrder(orderId: String): Response<OrderTrackingResponse> {
//        val json = loadJsonFromAssets("order_track.json")
//        val events = gson.fromJson(json, Array<OrderEvent>::class.java).toList()
//        return Response.success(OrderTrackingResponse(true, events, "Success", generateTraceId()))
//    }
//
//    override suspend fun checkout(request: CheckoutRequest): Response<OrderResponse> {
//        val order = Order(
//            orderId = "ORD_${System.currentTimeMillis()}",
//            customerId = "cust_001",
//            items = emptyList(),
//            totalAmount = 150.0,
//            status = "pending",
//            deliveryType = request.deliveryType,
//            deliveryAddress = null,
//            pickupPharmacy = if (request.deliveryType == "pickup") "Test Pharmacy" else null,
//            prescriptionIds = request.prescriptionIds,
//            paymentStatus = "pending",
//            createdAt = Date().toString(),
//            updatedAt = Date().toString(),
//            estimatedDelivery = "2024-11-07"
//        )
//        return Response.success(OrderResponse(true, order, "Order placed", generateTraceId()))
//    }
//
//    override suspend fun cancelOrder(orderId: String): Response<OrderResponse> {
//        val json = loadJsonFromAssets("order_list.json")
//        val orders = gson.fromJson(json, Array<Order>::class.java).toList()
//        val order = orders.firstOrNull { it.orderId == orderId }?.copy(status = "cancelled")
//            ?: orders.first().copy(status = "cancelled")
//        return Response.success(OrderResponse(true, order, "Order cancelled", generateTraceId()))
//    }
//
//    override suspend fun uploadPrescription(file: MultipartBody.Part): Response<PrescriptionUploadResponse> {
//        val prescription = Prescription(
//            id = "presc_${System.currentTimeMillis()}",
//            customerId = "cust_001",
//            fileUrl = "https://example.com/prescription.pdf",
//            fileName = "prescription.pdf",
//            status = "pending",
//            uploadedAt = Date().toString(),
//            reviewedAt = null,
//            reviewedBy = null,
//            rejectionReason = null
//        )
//        return Response.success(PrescriptionUploadResponse(true, prescription, "Upload successful", generateTraceId()))
//    }
//
//    override suspend fun getPrescriptionStatus(prescriptionId: String): Response<ApiResponse<Prescription>> {
//        val json = loadJsonFromAssets("prescriptions.json")
//        val prescriptions = try {
//            gson.fromJson(json, Array<Prescription>::class.java).toList()
//        } catch (e: Exception) {
//            listOf(
//                Prescription(
//                    id = prescriptionId,
//                    customerId = "cust_001",
//                    fileUrl = "https://example.com/prescription.pdf",
//                    fileName = "prescription.pdf",
//                    status = "pending",
//                    uploadedAt = Date().toString(),
//                    reviewedAt = null,
//                    reviewedBy = null,
//                    rejectionReason = null
//                )
//            )
//        }
//        val prescription = prescriptions.firstOrNull { it.id == prescriptionId } ?: prescriptions.first()
//        return Response.success(ApiResponse(true, prescription, "Success", generateTraceId()))
//    }
//
//    override suspend fun getNotifications(): Response<NotificationResponse> {
//        val json = loadJsonFromAssets("notifications.json")
//        val notifications = gson.fromJson(json, Array<Notification>::class.java).toList()
//        return Response.success(NotificationResponse(true, notifications, "Success", generateTraceId()))
//    }
//
//    override suspend fun markNotificationAsRead(notificationId: String): Response<ApiResponse<Notification>> {
//        val notification = Notification(
//            id = notificationId,
//            customerId = "cust_001",
//            title = "Notification",
//            message = "Marked as read",
//            type = "order",
//            referenceId = "ref_001",
//            read = true,
//            createdAt = Date().toString()
//        )
//        return Response.success(ApiResponse(true, notification, "Marked as read", generateTraceId()))
//    }
//}
//
