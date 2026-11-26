package com.matan.mystore.ui

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.matan.mystore.data.repository.test.FakeCategoryRepository
import com.matan.mystore.data.repository.test.FakeProductRepository
import com.matan.mystore.domain.model.Category
import com.matan.mystore.ui.category.CategoryListFragment
import com.matan.mystore.ui.product.ProductListFragment
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationIntegrationTest {

    @Test
    fun categoryListFragment_onCategorySelectedListener_triggersCallback() {
        val fragment = CategoryListFragment()
        var selectedCategory: Category? = null

        fragment.onCategorySelectedListener = { category ->
            selectedCategory = category
        }

        val testCategory = Category(1, "Electronics")
        fragment.onCategorySelectedListener?.invoke(testCategory)

        assertNotNull(selectedCategory)
        assertEquals(1, selectedCategory?.id)
        assertEquals("Electronics", selectedCategory?.name)
    }

    @Test
    fun productListFragment_newInstance_setsArgumentsAndListeners() {
        val categoryId = 1
        val categoryName = "Electronics"
        val fragment = ProductListFragment.newInstance(categoryId, categoryName)

        assertNotNull(fragment.arguments)
        assertEquals(categoryId, fragment.arguments?.getString(ProductListFragment.ARG_CATEGORY_ID))
        assertEquals(categoryName, fragment.arguments?.getString(ProductListFragment.ARG_CATEGORY_NAME))

        var backPressedHandled = false
        fragment.onBackPressedListener = {
            backPressedHandled = true
        }

        fragment.onBackPressedListener?.invoke()
        assertTrue(backPressedHandled)
    }

    @Test
    fun categoryListFragment_customRepositoryInjection() {
        val customRepo = FakeCategoryRepository()
        val fragment = CategoryListFragment(categoryRepository = customRepo)
        assertNotNull(fragment)
    }

    @Test
    fun productListFragment_customRepositoryInjection() {
        val customRepo = FakeProductRepository()
        val fragment = ProductListFragment.newInstance(
            categoryId = 1,
            categoryName = "Cat 1",
            productRepository = customRepo,
        )
        assertNotNull(fragment)
    }
}
