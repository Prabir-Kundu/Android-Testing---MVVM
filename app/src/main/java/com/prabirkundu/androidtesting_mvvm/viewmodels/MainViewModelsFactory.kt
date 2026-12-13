package com.prabirkundu.androidtesting_mvvm.viewmodels

import com.prabirkundu.androidtesting_mvvm.repository.ProductRepository
import androidx.lifecycle.*

class MainViewModelsFactory(private val productRepository: ProductRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModels(productRepository) as T
    }
}