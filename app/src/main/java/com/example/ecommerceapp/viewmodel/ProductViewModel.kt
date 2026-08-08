package com.example.ecommerceapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.data.model.Product
import com.example.ecommerceapp.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _products =
        MutableStateFlow<List<Product>>(emptyList())

    val products: StateFlow<List<Product>> =
        _products

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            try {
                _products.value =
                    repository.getProducts()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun uploadProduct(
        title: String,
        description: String,
        price: String,
        imageUrls: List<String>,
        onComplete: () -> Unit,
        onError: (String) -> Unit
    ) {

        if (imageUrls.size < 3) {
            onError("Please provide at least 3 images")
            return
        }

        viewModelScope.launch {

            try {

                val product = Product(
                    id = UUID.randomUUID().toString(),
                    title = title,
                    description = description,
                    price = price,
                    imageUrls = imageUrls.take(3)
                )

                repository.addProduct(product)

                loadProducts()

                onComplete()

            } catch (e: Exception) {

                e.printStackTrace()

                onError(
                    e.message ?: "Product upload failed"
                )
            }
        }
    }

    fun getProductById(
        id: String,
        onResult: (Product?) -> Unit
    ) {

        viewModelScope.launch {

            try {

                val product =
                    repository.getProductById(id)

                onResult(product)

            } catch (e: Exception) {

                e.printStackTrace()

                onResult(null)
            }
        }
    }
}