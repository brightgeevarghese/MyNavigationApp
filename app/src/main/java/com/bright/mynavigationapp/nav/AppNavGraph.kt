package com.bright.mynavigationapp.nav

import android.R.attr.contentDescription
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.bright.mynavigationapp.data.Category
import com.bright.mynavigationapp.feature.home.HomeScreen
import com.bright.mynavigationapp.feature.productdetail.ProductDetailScreen
import com.bright.mynavigationapp.feature.productlist.ProductListScreen
import com.bright.mynavigationapp.feature.setting.SettingScreen

@Composable
fun AppNavGraph(modifier: Modifier = Modifier) {
    //create a back stack object, initialized with Home key
    val backStack = rememberNavBackStack<AppNavKey>(Home)
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    label = { Text("Home") },
                    selected = backStack.lastOrNull() == Home,
                    onClick = {
                        //remove all keys from the backstack
                        backStack.clear()
                        //add Home key to the backstack
                        backStack.add(Home)
                    },
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    }
                )
                NavigationBarItem(
                    label = { Text("Settings") },
                    selected = backStack.lastOrNull() == Settings,
                    onClick = {
                        //remove all keys from the backstack
                        backStack.clear()
                        backStack.add(Home)
                        //add Settings key to the backstack
                        backStack.add(Settings)
                    },
                    icon = {
                        BadgedBox(
                            badge = {
                                //this condition is only for demo purpose of badge
                                if (backStack.lastOrNull() == ProductList(Category.ELECTRONICS)) {
                                    Badge {
                                        val badgeNumber = "999+"
                                        Text(
                                            badgeNumber,
                                        )
                                    }
                                }
                            }
                        ) {
                            Icon(Icons.Default.Settings, contentDescription = "Settings")
                        }
                    }
                )
            }
        }
    ) { innerPadding->


        //Setup Navigation Display
        NavDisplay(
            backStack = backStack,
            onBack = {backStack.removeLastOrNull()},
            entryDecorators = listOf(
                rememberSavedStateNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Home>{
                    //content for home goes here//HomeScreen()
                    HomeScreen(
                        navigateToProductList = {category: Category->
                            backStack.add(ProductList(category))
                        },
                        navigateToSettings = {
                            backStack.add(Settings)
                        },
                        modifier = modifier
                    )
                }
                entry<ProductList>{productList: ProductList ->
                    //content for product list goes here//ProductListScreen(key.category)
                    val category: Category = productList.category
                    ProductListScreen(
                        category = category,
                        navigateToProductDetail = {productId: String->
                            backStack.add(ProductDetail(productId))
                        },
                        modifier = modifier
                    )
                }
                entry<ProductDetail>{productDetail: ProductDetail ->
                    //content for product detail goes here//ProductDetailScreen(key.productId)
                    val id: String = productDetail.productId
                    ProductDetailScreen(modifier, id)
                }
                entry<Settings>{
                    //content for settings goes here//SettingScreen()
                    SettingScreen(modifier)
                }
            },
//        entryProvider = {key->
//            when(key){
//                is Home -> NavEntry(Home){
//                    //content for home goes here//HomeScreen()
//                }
//                is ProductList -> NavEntry(ProductList(key.category)){
//                    //content for product list goes here//ProductListScreen(key.category)
//                }
//                is ProductDetail -> NavEntry(ProductDetail(key.productId)){
//                    //content for product detail goes here//ProductDetailScreen(key.productId)
//                }
//                is Settings -> NavEntry(Settings){
//                    //content for settings goes here//SettingsScreen()
//                }
//                else -> error("Unknown key: $key")
//            }
//        },
            modifier = modifier
                .padding(innerPadding)
        )
    }

}