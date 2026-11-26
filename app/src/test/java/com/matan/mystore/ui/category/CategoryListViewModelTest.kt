package com.matan.mystore.ui.category

import com.matan.mystore.domain.model.Category
import com.matan.mystore.domain.repository.CategoryRepository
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CategoryListViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadCategories_success_emitsSuccessState() = runTest {
        val testCategories = listOf(
            Category(id = "cat1", name = "Category 1"),
            Category(id = "cat2", name = "Category 2")
        )
        val fakeRepo = object : CategoryRepository {
            override fun getCategories(): Flow<List<Category>> = flowOf(testCategories)
            override suspend fun getCategoryById(categoryId: String): Category? = testCategories.find { it.id == categoryId }
        }

        val viewModel = CategoryListViewModel(fakeRepo)

        val state = viewModel.uiState.value
        assertTrue(state is CategoryUiState.Success)
        assertEquals(testCategories, (state as CategoryUiState.Success).categories)
    }

    @Test
    fun loadCategories_error_emitsErrorState() = runTest {
        val fakeRepo = object : CategoryRepository {
            override fun getCategories(): Flow<List<Category>> = flow {
                throw RuntimeException("Database error")
            }
            override suspend fun getCategoryById(categoryId: String): Category? = null
        }

        val viewModel = CategoryListViewModel(fakeRepo)

        val state = viewModel.uiState.value
        assertTrue(state is CategoryUiState.Error)
        assertEquals("Database error", (state as CategoryUiState.Error).message)
    }
}
