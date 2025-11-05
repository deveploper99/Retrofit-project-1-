package com.example.rasselhassan

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val product = MutableLiveData<List<ProductModel>>()
    val producR: LiveData<List<ProductModel>> get() = product

    init {
        viewModelScope.launch {
            fetchProducts()
        }
    }

    private suspend fun fetchProducts() {
        try {
            val response = ApiClient.apiService.getProducts()
            product.postValue(response)
        } catch (e: Exception) {
            e.printStackTrace() // অথবা error LiveData পাঠাও
        }
    }
}
