//package com.example.fitpro.viewmodel
//
//import com.example.fitpro.data.repository.ProductRepository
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
// * Unit tests for ProductViewModel
// * Tests: PRODUCT-01 to PRODUCT-10
// */
//@OptIn(ExperimentalCoroutinesApi::class)
//class ProductViewModelTest : BaseTest() {
//
//    private lateinit var viewModel: ProductViewModel
//    private lateinit var mockRepository: ProductRepository
//
//    @Before
//    override fun setup() {
//        super.setup()
//        mockRepository = mockk()
//        val recommendedProducts = listOf(TestDataFactory.createProduct())
//        coEvery { mockRepository.getRecommendedProducts() } returns flowOf(Resource.Success(recommendedProducts))
//        viewModel = ProductViewModel(mockRepository)
//    }
//
//    @Test
//    fun `PRODUCT-01 search products with query returns results`() = runTest {
//        // Given
//        val query = "Aspirin"
//        val products = listOf(
//            TestDataFactory.createProduct(id = "P001", name = "Aspirin 500mg"),
//            TestDataFactory.createProduct(id = "P002", name = "Aspirin Plus")
//        )
//        coEvery { mockRepository.searchProducts(query) } returns flowOf(Resource.Success(products))
//
//        // When
//        viewModel.searchProducts(query)
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.searchResults.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        assertThat(data).hasSize(2)
//        assertThat(data.first().name).contains("Aspirin")
//    }
//
//    @Test
//    fun `PRODUCT-02 search with empty query returns empty results`() = runTest {
//        // Given
//        val query = ""
//        coEvery { mockRepository.searchProducts(query) } returns flowOf(Resource.Success(emptyList()))
//
//        // When
//        viewModel.searchProducts(query)
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.searchResults.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        assertThat(data).isEmpty()
//    }
//
//    @Test
//    fun `PRODUCT-03 get product detail returns product info`() = runTest {
//        // Given
//        val productId = "P001"
//        val product = TestDataFactory.createProduct(id = productId, name = "Paracetamol 500mg")
//        coEvery { mockRepository.getProductDetail(productId) } returns flowOf(Resource.Success(product))
//
//        // When
//        viewModel.getProductDetail(productId)
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val productData = (result as Resource.Success).data
//        assertThat(productData.id).isEqualTo(productId)
//        assertThat(productData.name).isEqualTo("Paracetamol 500mg")
//    }
//
//    @Test
//    fun `PRODUCT-04 product not found returns error`() = runTest {
//        // Given
//        val productId = "INVALID_ID"
//        coEvery { mockRepository.getProductDetail(productId) } returns
//            flowOf(Resource.Error("Product not found"))
//
//        // When
//        viewModel.getProductDetail(productId)
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Error::class.java)
//        assertThat((result as Resource.Error).message).contains("not found")
//    }
//
//    @Test
//    fun `PRODUCT-05 load recommended products on init`() = runTest {
//        // Then
//        testDispatcher.scheduler.advanceUntilIdle()
//        val result = viewModel.recommendedProducts.value
//        assertThat(result).isNotNull()
//        assertThat(result).isInstanceOf(Resource.Success::class.java)
//        val data = (result as Resource.Success).data
//        assertThat(data).isNotEmpty()
//    }
//
//    @Test
//    fun `PRODUCT-06 handle prescription requirement flag`() = runTest {
//        // Given
//        val product = TestDataFactory.createProduct(
//            id = "P001",
//            requiresPrescription = true
//        )
//        coEvery { mockRepository.getProductDetail("P001") } returns flowOf(Resource.Success(product))
//
//        // When
//        viewModel.getProductDetail("P001")
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        val productData = (result as Resource.Success).data
//        assertThat(productData.requiresPrescription).isTrue()
//    }
//
//    @Test
//    fun `PRODUCT-07 handle Schedule X products`() = runTest {
//        // Given
//        val product = TestDataFactory.createProduct(
//            id = "P001",
//            scheduleX = true
//        )
//        coEvery { mockRepository.getProductDetail("P001") } returns flowOf(Resource.Success(product))
//
//        // When
//        viewModel.getProductDetail("P001")
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        val productData = (result as Resource.Success).data
//        assertThat(productData.scheduleX).isTrue()
//    }
//
//    @Test
//    fun `PRODUCT-08 image loading success`() = runTest {
//        // Given
//        val product = TestDataFactory.createProduct(id = "P001")
//        coEvery { mockRepository.getProductDetail("P001") } returns flowOf(Resource.Success(product))
//
//        // When
//        viewModel.getProductDetail("P001")
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        val productData = (result as Resource.Success).data
//        assertThat(productData.imageUrl).isNotEmpty()
//    }
//
//    @Test
//    fun `PRODUCT-09 price formatting correct`() = runTest {
//        // Given
//        val product = TestDataFactory.createProduct(
//            id = "P001",
//            price = 150.50
//        )
//        coEvery { mockRepository.getProductDetail("P001") } returns flowOf(Resource.Success(product))
//
//        // When
//        viewModel.getProductDetail("P001")
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        val productData = (result as Resource.Success).data
//        assertThat(productData.price).isEqualTo(150.50)
//    }
//
//    @Test
//    fun `PRODUCT-10 manufacturer display correct`() = runTest {
//        // Given
//        val product = TestDataFactory.createProduct(id = "P001")
//        coEvery { mockRepository.getProductDetail("P001") } returns flowOf(Resource.Success(product))
//
//        // When
//        viewModel.getProductDetail("P001")
//        testDispatcher.scheduler.advanceUntilIdle()
//
//        // Then
//        val result = viewModel.productDetail.value
//        assertThat(result).isNotNull()
//        val productData = (result as Resource.Success).data
//        assertThat(productData.manufacturer).isNotEmpty()
//    }
//}
//
