package com.matan.mystore.data.remote

import com.matan.mystore.data.API_URL
import com.squareup.moshi.Moshi
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.JsonReader
import com.squareup.moshi.JsonWriter
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import java.math.BigDecimal
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitProvider {
    val storeApi: StoreApi by lazy {
        val moshi = Moshi.Builder()
            .add(BigDecimal::class.java, BigDecimalJsonAdapter)
            .addLast(KotlinJsonAdapterFactory())
            .build()

        Retrofit.Builder()
            .baseUrl(API_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(StoreApi::class.java)
    }

    private object BigDecimalJsonAdapter : JsonAdapter<BigDecimal>() {
        override fun fromJson(reader: JsonReader): BigDecimal =
            reader.nextString().toBigDecimal()

        override fun toJson(writer: JsonWriter, value: BigDecimal?) {
            if (value == null) {
                writer.nullValue()
            } else {
                writer.value(value)
            }
        }
    }
}
