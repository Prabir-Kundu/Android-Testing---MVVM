package com.prabirkundu.androidtesting_mvvm.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import com.prabirkundu.androidtesting_mvvm.repository.ProductRepository
import com.prabirkundu.androidtesting_mvvm.utils.NetworkResult
import kotlinx.coroutines.launch

class MainViewModels(private val repository: ProductRepository): ViewModel() {
    private val _products = MutableLiveData<NetworkResult<List<ProductsListItems>>>()
    val products: LiveData<NetworkResult<List<ProductsListItems>>>
        get() = _products

    fun getProducts(){
        viewModelScope.launch {
            val result = repository.getProducts()
            _products.postValue(result)
        }
    }
}