package com.prabirkundu.androidtesting_mvvm.repository

import com.prabirkundu.androidtesting_mvvm.api.ProductAPI
import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import com.prabirkundu.androidtesting_mvvm.utils.NetworkResult

class ProductRepository(private val productAPI: ProductAPI) {

    suspend fun getProducts(): NetworkResult<List<ProductsListItems>>{
        val response = productAPI.getProducts()
        return if(response.isSuccessful){
            val responseBody = response.body()
            if(responseBody != null){
                NetworkResult.Success(responseBody)
            } else {
                NetworkResult.Error("Something went wrong")
            }
        } else {
            NetworkResult.Error("Something went wrong")
        }
    }
}