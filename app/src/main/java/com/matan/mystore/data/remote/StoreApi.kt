package com.matan.mystore.data.remote

import com.matan.mystore.domain.model.Category
import com.matan.mystore.domain.model.Product
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StoreApi {
    @GET("getAllCategories")
    suspend fun getCategories(): List<Category>

    @GET("categories/{categoryId}")
    suspend fun getCategoryById(@Path("categoryId") categoryId: Long): Response<Category>

    @GET("getAllProducts")
    suspend fun getProducts(): List<Product>

    @GET("getProductsByCategory/{categoryId}")
    suspend fun getProductsByCategory(
        @Path("categoryId") categoryId: Long
    ): List<Product>

    @GET("products/{productId}")
    suspend fun getProductById(@Path("productId") productId: Long): Response<Product>

    @GET("products/search")
    suspend fun searchProducts(@Query("query") query: String): List<Product>

    @GET("products/featured")
    suspend fun getFeaturedProducts(): List<Product>
}
