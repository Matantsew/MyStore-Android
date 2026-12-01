package com.matan.mystore.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity
@Serializable
data class Category(
    @PrimaryKey
    val id: Long,
    val name: String,
    val description: String = "",
    val imageUrl: String? = null,
    val iconName: String? = null,
    val itemCount: Int = 0
)
