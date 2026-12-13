package com.prabirkundu.androidtesting_mvvm

import android.app.Application
import com.google.gson.Gson
import com.prabirkundu.androidtesting_mvvm.api.ProductAPI
import com.prabirkundu.androidtesting_mvvm.repository.ProductRepository
import dagger.hilt.android.HiltAndroidApp
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@HiltAndroidApp
class StoreApplication : Application() {
    lateinit var productAPI: ProductAPI
    lateinit var productRepository: ProductRepository
    override fun onCreate() {
        super.onCreate()
        val retrofit = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl("https://fakestoreapi.com/")
            .build()

        productAPI = retrofit.create(ProductAPI::class.java)
        productRepository = ProductRepository(productAPI)
    }
}