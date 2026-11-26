package com.matan.mystore.ui.product

import com.matan.mystore.domain.model.Product
import com.matan.mystore.domain.repository.ProductRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProductListViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val sampleProductsList = listOf(
        Product(id = "p1", categoryId = "cat1", name = "Prod 1", description = "Desc 1", price = 10.0),
        Product(id = "p2", categoryId = "cat2", name = "Prod 2", description = "Desc 2", price = 20.0),
        Product(id = "p3", categoryId = "cat1", name = "Prod 3", description = "Desc 3", price = 30.0)
    )

    private val fakeRepo = object : ProductRepository {
        override fun getProducts(): Flow<List<Product>> = flowOf(sampleProductsList)

        override fun getProductsByCategory(categoryId: String): Flow<List<Product>> {
            return flowOf(sampleProductsList.filter { it.categoryId == categoryId })
        }

        override suspend fun getProductById(productId: String): Product? {
            return sampleProductsList.find { it.id == productId }
        }

        override fun searchProducts(query: String): Flow<List<Product>> = flowOf(emptyList())

        override fun getFeaturedProducts(): Flow<List<Product>> = flowOf(emptyList())
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun init_withoutCategoryId_loadsAllProducts() = runTest {
        val viewModel = ProductListViewModel(fakeRepo, initialCategoryId = null)

        assertNull(viewModel.selectedCategoryId.value)
        val state = viewModel.uiState.value
        assertTrue(state is ProductUiState.Success)
        assertEquals(3, (state as ProductUiState.Success).products.size)
    }

    @Test
    fun init_withCategoryId_loadsProductsForCategory() = runTest {
        val viewModel = ProductListViewModel(fakeRepo, initialCategoryId = "cat1")

        assertEquals("cat1", viewModel.selectedCategoryId.value)
        val state = viewModel.uiState.value
        assertTrue(state is ProductUiState.Success)
        val products = (state as ProductUiState.Success).products
        assertEquals(2, products.size)
        assertTrue(products.all { it.categoryId == "cat1" })
    }

    @Test
    fun loadProducts_switchesCategory() = runTest {
        val viewModel = ProductListViewModel(fakeRepo, initialCategoryId = "cat1")

        viewModel.loadProducts("cat2")

        assertEquals("cat2", viewModel.selectedCategoryId.value)
        val state = viewModel.uiState.value
        assertTrue(state is ProductUiState.Success)
        val products = (state as ProductUiState.Success).products
        assertEquals(1, products.size)
        assertEquals("p2", products.first().id)
    }

    @Test
    fun loadProducts_error_emitsErrorState() = runTest {
        val failingRepo = object : ProductRepository {
            override fun getProducts(): Flow<List<Product>> = flow { throw RuntimeException("Network failure") }
            override fun getProductsByCategory(categoryId: String): Flow<List<Product>> = flow { throw RuntimeException("Network failure") }
            override suspend fun getProductById(productId: String): Product? = null
            override fun searchProducts(query: String): Flow<List<Product>> = flowOf(emptyList())
            override fun getFeaturedProducts(): Flow<List<Product>> = flowOf(emptyList())
        }

        val viewModel = ProductListViewModel(failingRepo, initialCategoryId = "cat1")

        val state = viewModel.uiState.value
        assertTrue(state is ProductUiState.Error)
        assertEquals("Network failure", (state as ProductUiState.Error).message)
    }
}
