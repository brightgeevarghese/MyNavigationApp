package com.bright.mynavigationapp.nav

import androidx.navigation3.runtime.NavKey
import com.bright.mynavigationapp.data.Category
import kotlinx.serialization.Serializable

interface AppNavKey: NavKey
@Serializable
object Home: AppNavKey
@Serializable
data class ProductList(val category: Category): AppNavKey
@Serializable
data class ProductDetail(val productId: String): AppNavKey
@Serializable
object Settings: AppNavKey

//@Serializable
//sealed interface AppNavKey{
//    object Home: AppNavKey
//    data class ProductList(val categoryId: Int): AppNavKey
//    data class ProductDetail(val productId: Int): AppNavKey
//    object Settings: AppNavKey
//}