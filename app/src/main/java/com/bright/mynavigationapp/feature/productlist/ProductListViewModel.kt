package com.bright.mynavigationapp.feature.productdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bright.mynavigationapp.data.Category
import com.bright.mynavigationapp.data.Product
import com.bright.mynavigationapp.data.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val productRepository: ProductRepository,
    private val category: Category
): ViewModel() {
    private val _uiState = MutableStateFlow(ProductListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadProductsByCategory()
    }

    fun loadProductsByCategory() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }
        }
        //fetch products by category from repository
        runCatching {
            productRepository.getProductsByCategory(category)
        }.onSuccess { products: List<Product> ->
            _uiState.update {
                it.copy(
                    products = products,//do not put it.products
                    isLoading = false,
                    errorMessage = null
                )
            }
        }.onFailure { error: Throwable ->
            _uiState.update {
                it.copy(
                    isLoading = false,
                    errorMessage = error.message
                )
            }
        }
    }
}