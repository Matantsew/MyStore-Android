package com.matan.mystore.data.repository

import com.matan.mystore.data.remote.RetrofitProvider
import com.matan.mystore.data.remote.StoreApi
import com.matan.mystore.domain.model.Category
import com.matan.mystore.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException

class CategoryRepositoryImpl(
    private val storeApi: StoreApi = RetrofitProvider.storeApi
) : CategoryRepository {
    override fun getCategories(): Flow<List<Category>> = flow {
        emit(storeApi.getCategories())
    }

    override suspend fun getCategoryById(categoryId: Long): Category? {
        val response = storeApi.getCategoryById(categoryId)
        return when {
            response.isSuccessful -> response.body()
            response.code() == 404 -> null
            else -> throw HttpException(response)
        }
    }
}