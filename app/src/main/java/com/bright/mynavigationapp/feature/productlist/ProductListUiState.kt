package com.bright.mynavigationapp.feature.productdetail

import com.bright.mynavigationapp.data.Product

data class ProductListUiState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
