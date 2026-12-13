package com.prabirkundu.androidtesting_mvvm.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Product")
data class ProductsListItems(
    @PrimaryKey
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating ?= null
)

data class Rating(
    val rate: Double,
    val count: Int
)