package com.bright.mynavigationapp.feature.home

import com.bright.mynavigationapp.data.Category
import com.bright.mynavigationapp.data.Product

data class HomeUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
