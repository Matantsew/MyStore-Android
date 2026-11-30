package com.matan.mystore.data.repository

import com.matan.mystore.data.remote.RetrofitProvider
import com.matan.mystore.data.remote.StoreApi
import com.matan.mystore.domain.model.Product
import com.matan.mystore.domain.repository.ProductRepository
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException

class ProductRepositoryImpl(
    private val storeApi: StoreApi = RetrofitProvider.storeApi
) : ProductRepository {
    override fun getProducts(): Flow<List<Product>> = flow {
        emit(storeApi.getProducts())
    }

    override fun getProductsByCategory(categoryId: Long): Flow<List<Product>> = flow {
        emit(storeApi.getProductsByCategory(categoryId))
    }

    override suspend fun getProductById(productId: Long): Product? {
        val response = storeApi.getProductById(productId)
        return when {
            response.isSuccessful -> response.body()
            response.code() == 404 -> null
            else -> throw HttpException(response)
        }
    }

    override fun searchProducts(query: String): Flow<List<Product>> = flow {
        emit(storeApi.searchProducts(query))
    }

    override fun getFeaturedProducts(): Flow<List<Product>> = flow {
        emit(storeApi.getFeaturedProducts())
    }
}