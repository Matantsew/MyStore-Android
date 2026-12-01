package com.matan.mystore.data.repository.test

import com.matan.mystore.domain.model.Category
import com.matan.mystore.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeCategoryRepository : CategoryRepository {
    private val categories = MutableStateFlow(sampleCategories)

    override fun getCategories(): Flow<List<Category>> = categories

    override suspend fun getCategoryById(categoryId: Long): Category? {
        return categories.value.find { it.id == categoryId }
    }

    companion object {
        val sampleCategories = listOf(
            Category(
                id = 1L,
                name = "Electronics",
                description = "Gadgets, audio gear, and smart devices",
                iconName = "devices",
                itemCount = 24
            ),
            Category(
                id = 2L,
                name = "Fashion & Apparel",
                description = "Stylish clothing, footwear, and accessories",
                iconName = "checkroom",
                itemCount = 42
            ),
            Category(
                id = 3L,
                name = "Home & Kitchen",
                description = "Furniture, cookware, and home appliances",
                iconName = "home",
                itemCount = 18
            ),
            Category(
                id = 4L,
                name = "Beauty & Personal Care",
                description = "Skincare, cosmetics, and wellness items",
                iconName = "face",
                itemCount = 30
            ),
            Category(
                id = 5L,
                name = "Sports & Outdoors",
                description = "Fitness equipment, sportswear, and outdoor gear",
                iconName = "fitness_center",
                itemCount = 15
            ),
            Category(
                id = 6L,
                name = "Books & Stationery",
                description = "Bestsellers, notebooks, and office supplies",
                iconName = "menu_book",
                itemCount = 20
            )
        )
    }
}
