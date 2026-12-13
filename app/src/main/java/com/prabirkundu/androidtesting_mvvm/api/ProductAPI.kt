package com.prabirkundu.androidtesting_mvvm.api

import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import retrofit2.Response

import retrofit2.http.GET

interface ProductAPI {

    @GET("/products")
    suspend fun getProducts(): Response<List<ProductsListItems>>
}