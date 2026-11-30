package com.matan.mystore

import com.matan.mystore.data.remote.RetrofitProvider
import com.matan.mystore.data.remote.StoreApi
import kotlinx.coroutines.runBlocking
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {

    val storeApi: StoreApi = RetrofitProvider.storeApi

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun test_GetCategories() {
        runBlocking {
            val list = storeApi.getCategories()
            assertNotNull(list)
        }
    }
}