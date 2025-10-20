package com.bright.mynavigationapp.feature.productdetail

import com.bright.mynavigationapp.data.Product

data class ProductDetailUiState(
    val product: Product? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)