package com.matan.mystore.domain.repository

import com.matan.mystore.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getCategories(): Flow<List<Category>>
    suspend fun getCategoryById(categoryId: Long): Category?
}
