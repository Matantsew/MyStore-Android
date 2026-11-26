package com.matan.mystore.data.repository

import com.matan.mystore.data.repository.test.FakeCategoryRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class FakeCategoryRepositoryTest {

    private lateinit var repository: FakeCategoryRepository

    @Before
    fun setUp() {
        repository = FakeCategoryRepository()
    }

    @Test
    fun getCategories_returnsSampleCategories() = runTest {
        val categories = repository.getCategories().first()
        assertEquals(6, categories.size)
        assertEquals("Electronics", categories.first().name)
    }

    @Test
    fun getCategoryById_existingId_returnsCategory() = runTest {
        val category = repository.getCategoryById("cat_electronics")
        assertNotNull(category)
        assertEquals("Electronics", category?.name)
    }

    @Test
    fun getCategoryById_nonExistingId_returnsNull() = runTest {
        val category = repository.getCategoryById("non_existent_id")
        assertNull(category)
    }
}
