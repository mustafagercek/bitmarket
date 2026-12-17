package domain.repository

import domain.entity.Product

interface ProductRepository {
    fun getProducts(): List<Product>
    fun getProductByName(name: String): Product?
    fun save(product: Product)
}