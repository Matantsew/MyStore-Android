package com.matan.mystore.domain.repository

import com.matan.mystore.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>>
    fun getProductsByCategory(categoryId: Long): Flow<List<Product>>
    suspend fun getProductById(productId: Long): Product?
    fun searchProducts(query: String): Flow<List<Product>>
    fun getFeaturedProducts(): Flow<List<Product>>
}
