import data.ProductRepositoryImpl

fun main() {
    val productRepository = ProductRepositoryImpl()

    productRepository.getProducts().forEach { product ->
        println("${product.name} promotion: ${product.promotion} price: ${product.price}")
    }
}
