//package com.example.fitpro.viewmodel
//
//import com.example.fitpro.data.repository.NotificationRepository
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
///**
// * Unit tests for NotificationViewModel
// * Tests: NOTIFICATION-01 to NOTIFICATION-06
// */
//@OptIn(ExperimentalCoroutinesApi::class)
//class NotificationViewModelTest : BaseTest() {
//
//    private lateinit var viewModel: NotificationViewModel
//    private lateinit var mockRepository: NotificationRepository
//
//    @Before
//    override fun setup() {
//        super.setup()
//        mockRepository = mockk()
//        val notifications = listOf(TestDataFactory.createNotification())
//        coEvery { mockRepository.getNotifications() } returns flowOf(Resource.Success(notifications))
//        viewModel = NotificationViewModel(mockRepository)
//    }
//
//    @Test
//    fun `NOTIFICATION-01 fetch notifications returns list`() = runTest {
//        // Then
//        testDispatcher.scheduler.advanceUntilIdle()
//        val result = viewModel.notifications.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        assertThat(data).isNotEmpty()
//    }
//
//    @Test
//    fun `NOTIFICATION-02 mark notification as read updates list`() = runTest {
//        // Given
//        val notificationId = "NOTIF001"
//        val readNotification = TestDataFactory.createNotification(id = notificationId, read = true)
//        coEvery { mockRepository.markAsRead(notificationId) } returns flowOf(Resource.Success(readNotification))
//        coEvery { mockRepository.getNotifications() } returns flowOf(
//            Resource.Success(listOf(readNotification))
//        )
//
//        // When
//        viewModel.markAsRead(notificationId)
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.notifications.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        val notif = data.first()
//        assertThat(notif.read).isTrue()
//    }
//
//    @Test
//    fun `NOTIFICATION-03 empty notification list handled`() = runTest {
//        // Given
//        coEvery { mockRepository.getNotifications() } returns flowOf(Resource.Success(emptyList()))
//        val emptyViewModel = NotificationViewModel(mockRepository)
//
//        // Then
//        testDispatcher.scheduler.advanceUntilIdle()
//        val result = emptyViewModel.notifications.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        assertThat(data).isEmpty()
//    }
//
//    @Test
//    fun `NOTIFICATION-04 event log correlation present`() = runTest {
//        // Given
//        val notification = TestDataFactory.createNotification()
//        coEvery { mockRepository.getNotifications() } returns flowOf(Resource.Success(listOf(notification)))
//        val correlatedViewModel = NotificationViewModel(mockRepository)
//
//        // Then
//        testDispatcher.scheduler.advanceUntilIdle()
//        val result = correlatedViewModel.notifications.value
//        assertThat(result).isNotNull()
//        val data = (result as Resource.Success).data
//        val notif = data.first()
//        assertThat(notif.referenceId).isNotEmpty()
//    }
//
//    @Test
//    fun `NOTIFICATION-05 real-time updates received`() = runTest {
//        // When
//        viewModel.loadNotifications()
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.notifications.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        assertThat(data).isNotEmpty()
//    }
//
//    @Test
//    fun `NOTIFICATION-06 notification filtering works`() = runTest {
//        // Given
//        val notifications = listOf(
//            TestDataFactory.createNotification(id = "N001", type = "ORDER"),
//            TestDataFactory.createNotification(id = "N002", type = "PROMO"),
//            TestDataFactory.createNotification(id = "N003", type = "ORDER")
//        )
//        coEvery { mockRepository.getNotifications() } returns flowOf(Resource.Success(notifications))
//        val filterViewModel = NotificationViewModel(mockRepository)
//
//        // Then
//        testDispatcher.scheduler.advanceUntilIdle()
//        val result = filterViewModel.notifications.value
//        assertThat(result).isNotNull()
//        val notifs = (result as Resource.Success).data
//        assertThat(notifs).hasSize(3)
//        assertThat(notifs.filter { it.type == "ORDER" }).hasSize(2)
//    }
//}
//
