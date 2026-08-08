package com.example.ecommerceapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_products")
data class FavoriteProduct(

    @PrimaryKey
    val id: String,

    val title: String,

    val description: String,

    val price: String,

    val imageUrl: String

)