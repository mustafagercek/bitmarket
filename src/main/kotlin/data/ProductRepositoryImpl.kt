package data

import domain.entity.Product
import domain.entity.ProductPromotion
import domain.repository.ProductRepository

class ProductRepositoryImpl : ProductRepository {
    private val products = mutableMapOf<String, Product>()

    init {
        products["A0001"] = Product("A0001", 12.99)
        products["A0002"] = Product("A0002", 3.99, ProductPromotion.BuyOneGetOneFree)
        products["A0003"] = Product("A0003", 5.00, ProductPromotion.PercentageOff(10))
    }

    override fun getProducts(): List<Product> {
        return products.values.toList()
    }

    override fun getProductByName(name: String): Product? {
        return products[name]
    }

    override fun save(product: Product) {
        products[product.name] = product
    }
}
