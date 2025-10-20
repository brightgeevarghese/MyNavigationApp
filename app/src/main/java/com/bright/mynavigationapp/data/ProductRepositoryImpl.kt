package com.bright.mynavigationapp.data

class ProductRepositoryImpl: ProductRepository {

    private val products: List<Product> = listOf(
        Product("1", "Samsung Tab", "13 inch Tablet", 200.0, Category.ELECTRONICS),
        Product("2", "MacBook Pro", "13 inch Laptop", 2000.0, Category.ELECTRONICS),
        Product("3", "MacBook Air", "13 inch Laptop", 1500.0, Category.ELECTRONICS),
        Product("4", "T-Shirt", "Polo T-Shirt", 30.0, Category.CLOTHING),
        Product("5", "Jeans", "Denim Jeans", 50.0, Category.CLOTHING),
        Product("6", "Shoes", "Running Shoes", 70.0, Category.CLOTHING),
        Product("8", "Living Water", "Reading Material", 10.0, Category.BOOKS),
        Product("9", "Live your Life", "Motivation Reading", 20.0, Category.BOOKS)

    )

    /***
     * Returns a list of all the product categories for the Home Screen
     */
    override fun getProductCategories(): List<Category> = Category.entries.toList()

    /***
     * Returns product detail by id for the ProductDetail Screen
     */
    override fun getProductById(id: String): Product? {
        return products.find { it.id == id }
    }

    /***
     * Returns a list of products based on category for the ProductList Screen
     */
    override fun getProductsByCategory(category: Category): List<Product> {
        return products.filter { it.category == category }
    }
}