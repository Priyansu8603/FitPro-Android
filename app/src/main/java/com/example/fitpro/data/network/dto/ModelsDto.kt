package com.example.fitpro.data.network.dto

// Authentication
data class LoginRequest(val email: String? = null, val password: String? = null, val mobile: String? = null, val otp: String? = null)
data class AuthData(val token: String, val refreshToken: String, val customer: CustomerProfile)
data class LoginResponse(val success: Boolean, val data: AuthData?, val message: String, val traceId: String)

// Customer
data class CustomerProfile(val id: String, val name: String, val email: String, val mobile: String, val emailVerified: Boolean, val mobileVerified: Boolean, val addresses: List<Address>, val createdAt: String, val updatedAt: String)
data class Address(val id: String, val type: String, val addressLine1: String, val addressLine2: String?, val city: String, val state: String, val pincode: String, val landmark: String?, val isDefault: Boolean)

// Product
data class Product(val id: String, val name: String, val manufacturer: String, val description: String?, val price: Double, val mrp: Double?, val discount: Double?, val requiresPrescription: Boolean, val scheduleX: Boolean, val category: String, val imageUrl: String?, val inStock: Boolean, val quantity: Int)
data class ProductSearchResponse(val success: Boolean, val data: List<Product>?, val message: String, val traceId: String)

// Cart
data class CartItem(val productId: String, val product: Product?, val quantity: Int, val prescriptionId: String?)
data class Cart(val items: List<CartItem>, val subtotal: Double, val tax: Double, val deliveryCharges: Double, val totalAmount: Double, val requiresPrescription: Boolean)
data class CartResponse(val success: Boolean, val data: Cart?, val message: String, val traceId: String)

// Order
data class Order(val orderId: String, val customerId: String, val items: List<CartItem>, val totalAmount: Double, val status: String, val deliveryType: String, val deliveryAddress: Address?, val pickupPharmacy: String?, val prescriptionIds: List<String>, val paymentStatus: String, val createdAt: String, val updatedAt: String, val estimatedDelivery: String?)
data class OrderResponse(val success: Boolean, val data: Order?, val message: String, val traceId: String)
data class OrderEvent(val event: String, val timestamp: String, val traceId: String, val referenceId: String, val description: String? = null, val status: String? = null)
data class OrderTrackingResponse(val success: Boolean, val data: List<OrderEvent>?, val message: String, val traceId: String)

// Checkout
data class CheckoutRequest(val deliveryType: String, val deliveryAddressId: String?, val pickupPharmacyId: String?, val prescriptionIds: List<String>, val paymentMethod: String)

// Prescription
data class Prescription(val id: String, val customerId: String, val fileUrl: String, val fileName: String, val status: String, val uploadedAt: String, val reviewedAt: String?, val reviewedBy: String?, val rejectionReason: String?)
data class PrescriptionUploadResponse(val success: Boolean, val data: Prescription?, val message: String, val traceId: String)

// Notification
data class Notification(val id: String, val customerId: String, val title: String, val message: String, val type: String, val referenceId: String?, val read: Boolean, val createdAt: String)
data class NotificationResponse(val success: Boolean, val data: List<Notification>?, val message: String, val traceId: String)

