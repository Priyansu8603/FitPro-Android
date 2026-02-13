package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.dto.*
import com.example.fitpro.data.repository.OrderRepository
import com.example.fitpro.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class OrderViewModel(
    private val orderRepository: OrderRepository
) : ViewModel() {

    private val _orders = MutableStateFlow<Resource<List<Order>>?>(null)
    val orders: StateFlow<Resource<List<Order>>?> = _orders.asStateFlow()

    private val _orderDetail = MutableStateFlow<Resource<Order>?>(null)
    val orderDetail: StateFlow<Resource<Order>?> = _orderDetail.asStateFlow()

    private val _orderTracking = MutableStateFlow<Resource<List<OrderEvent>>?>(null)
    val orderTracking: StateFlow<Resource<List<OrderEvent>>?> = _orderTracking.asStateFlow()

    private val _checkoutState = MutableStateFlow<Resource<Order>?>(null)
    val checkoutState: StateFlow<Resource<Order>?> = _checkoutState.asStateFlow()

    private val _cancelOrderState = MutableStateFlow<Resource<Order>?>(null)
    val cancelOrderState: StateFlow<Resource<Order>?> = _cancelOrderState.asStateFlow()

    init {
        loadOrders()
    }

    fun loadOrders() {
        viewModelScope.launch {
            orderRepository.getOrders().collect {
                _orders.value = it
            }
        }
    }

    fun getOrderDetail(orderId: String) {
        viewModelScope.launch {
            orderRepository.getOrderDetails(orderId).collect {
                _orderDetail.value = it
            }
        }
    }

    fun trackOrder(orderId: String) {
        viewModelScope.launch {
            orderRepository.trackOrder(orderId).collect {
                _orderTracking.value = it
            }
        }
    }

    fun checkout(request: CheckoutRequest) {
        viewModelScope.launch {
            orderRepository.checkout(request).collect {
                _checkoutState.value = it
            }
        }
    }

    fun cancelOrder(orderId: String) {
        viewModelScope.launch {
            orderRepository.cancelOrder(orderId).collect {
                _cancelOrderState.value = it
                loadOrders() // Refresh orders list
            }
        }
    }
}

