package com.matan.mystore.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.math.BigDecimal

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
    val id: Long,
    val categoryId: Long,
    val name: String,
    val description: String,
    @Contextual
    val price: BigDecimal? = null,
    @Contextual
    val originalPrice: BigDecimal? = null,
    val rating: Double = 0.0,
    val reviewCount: Int = 0,
    val imageUrl: String? = null,
    val isAvailable: Boolean = true,
    val tags: List<String>? = emptyList()
)
