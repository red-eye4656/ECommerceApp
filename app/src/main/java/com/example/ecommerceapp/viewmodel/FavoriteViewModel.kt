package com.example.ecommerceapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.data.local.FavoriteDao
import com.example.ecommerceapp.data.local.FavoriteProduct
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val favoriteDao: FavoriteDao
) : ViewModel() {

    val favorites: StateFlow<List<FavoriteProduct>> =
        favoriteDao.getAllFavorites()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    fun addFavorite(product: FavoriteProduct) {
        viewModelScope.launch {
            favoriteDao.insertFavorite(product)
        }
    }

    fun removeFavorite(product: FavoriteProduct) {
        viewModelScope.launch {
            favoriteDao.deleteFavorite(product)
        }
    }

    suspend fun isFavorite(productId: String): Boolean {
        return favoriteDao.isFavorite(productId)
    }
}
