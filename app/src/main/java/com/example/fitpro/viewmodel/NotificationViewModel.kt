package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.dto.Notification
import com.example.fitpro.data.repository.NotificationRepository
import com.example.fitpro.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NotificationViewModel(
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    private val _notifications = MutableStateFlow<Resource<List<Notification>>?>(null)
    val notifications: StateFlow<Resource<List<Notification>>?> = _notifications.asStateFlow()

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            notificationRepository.getNotifications().collect {
                _notifications.value = it
            }
        }
    }

    fun markAsRead(notificationId: String) {
        viewModelScope.launch {
            notificationRepository.markAsRead(notificationId).collect {
                loadNotifications()
            }
        }
    }
}

