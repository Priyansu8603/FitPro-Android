//package com.example.fitpro.repository
//
//import com.example.fitpro.data.repository.PrescriptionRepository
//import com.example.fitpro.data.repository.PrescriptionRepositoryImpl
//import com.example.fitpro.data.network.ApiService
//import com.example.fitpro.test.utils.BaseTest
//import com.example.fitpro.test.utils.TestDataFactory
//import com.example.fitpro.utils.Resource
//import com.google.common.truth.Truth.assertThat
//import io.mockk.coEvery
//import io.mockk.mockk
//import kotlinx.coroutines.ExperimentalCoroutinesApi
//import kotlinx.coroutines.flow.first
//import kotlinx.coroutines.test.runTest
//import okhttp3.MediaType.Companion.toMediaTypeOrNull
//import okhttp3.MultipartBody
//import okhttp3.ResponseBody.Companion.toResponseBody
//import org.junit.Before
//import org.junit.Test
//import retrofit2.Response
//
///**
// * Unit tests for Prescription functionality
// * Tests: PRES-01 to PRES-04
// */
//@OptIn(ExperimentalCoroutinesApi::class)
//class PrescriptionRepositoryTest : BaseTest() {
//
//    private lateinit var repository: PrescriptionRepository
//    private lateinit var mockApiService: ApiService
//
//    @Before
//    override fun setup() {
//        super.setup()
//        mockApiService = mockk()
//        repository = PrescriptionRepositoryImpl(mockApiService)
//    }
//
//    @Test
//    fun `PRES-01 upload valid prescription sets status to pending`() = runTest {
//        // Given
//        val mockFile = mockk<MultipartBody.Part>()
//        val prescription = TestDataFactory.createPrescription(status = "pending")
//        val response = TestDataFactory.createPrescriptionUploadResponse(prescription)
//        coEvery { mockApiService.uploadPrescription(any()) } returns Response.success(response)
//
//        // When
//        val result = repository.uploadPrescription(mockFile).first()
//
//        // Then
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success<*>).data as com.example.fitpro.data.models.Prescription?
//        assertThat(data?.status).isEqualTo("pending")
//        assertThat(data?.id).isNotEmpty()
//        assertThat(data?.reviewedAt).isNull()
//    }
//
//    @Test
//    fun `PRES-02 invalid file type returns error`() = runTest {
//        // Given
//        val mockFile = mockk<MultipartBody.Part>()
//        coEvery { mockApiService.uploadPrescription(any()) } throws Exception("Invalid file type")
//
//        // When
//        val result = repository.uploadPrescription(mockFile).first()
//
//        // Then
//        assertThat(result).isInstanceOf(Resource.Error::class.java)
//        assertThat((result as Resource.Error).message).contains("Invalid file type")
//    }
//
//    @Test
//    fun `PRES-03 status transitions are reflected in event log`() = runTest {
//        // Given
//        val prescriptionId = "presc_001"
//
//        // Test pending status
//        val pendingPrescription = TestDataFactory.createPrescription(id = prescriptionId, status = "pending")
//        coEvery { mockApiService.getPrescriptionStatus(prescriptionId) } returns
//            Response.success(com.example.fitpro.data.network.ApiResponse(true, pendingPrescription, "Success", "trace"))
//
//        val pendingResult = repository.getPrescriptionStatus(prescriptionId).first()
//        assertThat((pendingResult as Resource.Success<*>).data as com.example.fitpro.data.models.Prescription?).isNotNull()
//        assertThat(((pendingResult as Resource.Success<*>).data as com.example.fitpro.data.models.Prescription).status).isEqualTo("pending")
//
//        // Test approved status
//        val approvedPrescription = TestDataFactory.createPrescription(id = prescriptionId, status = "approved")
//        coEvery { mockApiService.getPrescriptionStatus(prescriptionId) } returns
//            Response.success(com.example.fitpro.data.network.ApiResponse(true, approvedPrescription, "Success", "trace"))
//
//        val approvedResult = repository.getPrescriptionStatus(prescriptionId).first()
//        val approvedData = (approvedResult as Resource.Success<*>).data as com.example.fitpro.data.models.Prescription
//        assertThat(approvedData.status).isEqualTo("approved")
//        assertThat(approvedData.reviewedAt).isNotNull()
//    }
//
//    @Test
//    fun `PRES-04 missing prescription blocks checkout`() = runTest {
//        // Given - a product that requires prescription
//        val prescriptionId = "presc_missing"
//        coEvery { mockApiService.getPrescriptionStatus(prescriptionId) } returns
//            Response.error(404, "Not found".toResponseBody("text/plain".toMediaTypeOrNull()))
//
//        // When
//        val result = repository.getPrescriptionStatus(prescriptionId).first()
//
//        // Then
//        assertThat(result).isInstanceOf(Resource.Error::class.java)
//        // This error should prevent checkout in the UI/ViewModel layer
//    }
//}
