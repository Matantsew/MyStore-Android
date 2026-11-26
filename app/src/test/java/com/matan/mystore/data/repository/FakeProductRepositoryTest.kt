package com.matan.mystore.data.repository

import com.matan.mystore.data.repository.test.FakeProductRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class FakeProductRepositoryTest {

    private lateinit var repository: FakeProductRepository

    @Before
    fun setUp() {
        repository = FakeProductRepository()
    }

    @Test
    fun getProducts_returnsAllProducts() = runTest {
        val products = repository.getProducts().first()
        assertEquals(10, products.size)
    }

    @Test
    fun getProductsByCategory_returnsFilteredProducts() = runTest {
        val electronicsProducts = repository.getProductsByCategory(1).first()
        assertEquals(3, electronicsProducts.size)
        assertTrue(electronicsProducts.all { it.categoryId == 1 })
    }

    @Test
    fun getProductById_existingId_returnsProduct() = runTest {
        val product = repository.getProductById(1)
        assertNotNull(product)
        assertEquals("Wireless Noise-Canceling Headphones", product?.name)
    }

    @Test
    fun getProductById_nonExistingId_returnsNull() = runTest {
        val product = repository.getProductById(0)
        assertNull(product)
    }

    @Test
    fun searchProducts_matchingQuery_returnsFilteredProducts() = runTest {
        val searchResults = repository.searchProducts("Headphones").first()
        assertEquals(1, searchResults.size)
        assertEquals("prod_1", searchResults.first().id)
    }

    @Test
    fun searchProducts_emptyQuery_returnsAllProducts() = runTest {
        val searchResults = repository.searchProducts("").first()
        assertEquals(10, searchResults.size)
    }

    @Test
    fun getFeaturedProducts_returnsHighRatedAvailableProducts() = runTest {
        val featured = repository.getFeaturedProducts().first()
        assertTrue(featured.all { it.rating >= 4.5 && it.isAvailable })
    }
}
