package com.matan.mystore.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"]
        )
    ],
    indices = [Index(value = ["categoryId"])]
)
@Serializable
data class Product(
    @PrimaryKey
    val id: Int,
    val categoryId: Int,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double? = null,
    val rating: Double = 0.0,
    val reviewCount: Int = 0,
    val imageUrl: String? = null,
    val isAvailable: Boolean = true,
    val tags: List<String> = emptyList()
)
