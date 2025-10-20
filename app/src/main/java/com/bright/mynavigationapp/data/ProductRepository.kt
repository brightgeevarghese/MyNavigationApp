package com.bright.mynavigationapp.data

interface ProductRepository {
    fun getProductCategories(): List<Category>
    fun getProductById(id: String): Product?
    fun getProductsByCategory(category: Category): List<Product>
}