package com.example.fitpro.utils

import com.google.common.truth.Truth.assertThat
import org.junit.Test

/**
 * Unit tests for utility classes
 */
class UtilsTest {

    @Test
    fun `constants contain correct values`() {
        assertThat(Constants.BASE_URL).isNotEmpty()
        assertThat(Constants.TIMEOUT_SECONDS).isEqualTo(30L)
    }

    @Test
    fun `event type constants are defined`() {
        assertThat(Constants.EventType.LOGIN).isEqualTo("LOGIN")
        assertThat(Constants.EventType.ORDER_PLACED).isEqualTo("ORDER_PLACED")
        assertThat(Constants.EventType.ADD_TO_CART).isEqualTo("ADD_TO_CART")
    }

    @Test
    fun `order status constants are defined`() {
        assertThat(Constants.OrderStatus.PENDING).isEqualTo("pending")
        assertThat(Constants.OrderStatus.CONFIRMED).isEqualTo("confirmed")
        assertThat(Constants.OrderStatus.DELIVERED).isEqualTo("delivered")
        assertThat(Constants.OrderStatus.CANCELLED).isEqualTo("cancelled")
    }

    @Test
    fun `delivery type constants are defined`() {
        assertThat(Constants.DeliveryType.DELIVERY).isEqualTo("delivery")
        assertThat(Constants.DeliveryType.PICKUP).isEqualTo("pickup")
    }

    @Test
    fun `prescription status constants are defined`() {
        assertThat(Constants.PrescriptionStatus.PENDING).isEqualTo("pending")
        assertThat(Constants.PrescriptionStatus.APPROVED).isEqualTo("approved")
        assertThat(Constants.PrescriptionStatus.REJECTED).isEqualTo("rejected")
    }
}

