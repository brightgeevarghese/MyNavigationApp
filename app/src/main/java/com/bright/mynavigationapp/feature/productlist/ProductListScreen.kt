package com.bright.mynavigationapp.feature.productlist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bright.mynavigationapp.data.Category
import com.bright.mynavigationapp.data.ProductRepositoryImpl
import com.bright.mynavigationapp.feature.productdetail.ProductListViewModel

@Composable
fun ProductListScreen(
    category: Category,
    modifier: Modifier = Modifier,
    navigateToProductDetail: (String) -> Unit
) {
    val viewModel: ProductListViewModel = viewModel {
        ProductListViewModel(ProductRepositoryImpl(), category)
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn {
        items(uiState.products) {
            ListItem(
                headlineContent = {
                    Text(text = it.name)
                },
                modifier = Modifier
                    .clickable{
                        //backstack.add(ProductDetail(it.id))
                        navigateToProductDetail(it.id)
                    }
            )
        }
    }
}