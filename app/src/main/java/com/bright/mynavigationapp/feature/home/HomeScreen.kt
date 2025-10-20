package com.bright.mynavigationapp.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bright.mynavigationapp.data.Category
import com.bright.mynavigationapp.data.ProductRepositoryImpl

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    navigateToProductList: (Category) -> Unit,
    navigateToSettings: () -> Boolean
) {
    val viewModel: HomeViewModel = viewModel {
        HomeViewModel(ProductRepositoryImpl())
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn {
        items(uiState.categories) {category->
            ListItem(
                headlineContent = {
                    Text(text = category.name)
                },
                modifier = Modifier
                    .clickable{
                        //add ProductList(category) key to the backstack
//                        backStack.add(ProductList(category))
                        navigateToProductList(category)
                    }
            )
            HorizontalDivider()
        }
        item {
            ListItem(
                headlineContent = {
                    Text(text = "Settings")
                },
                modifier = Modifier
                    .clickable{
                        //add Settings key to the backstack
//                        backStack.add(Settings)
                        navigateToSettings()
                    }
            )
        }

    }

}