package domain.usecases

import domain.entity.Basket
import domain.entity.CartItem
import domain.repository.BasketRepository
import domain.repository.ProductRepository

class ScanItemUseCase(
    private val basketRepository: BasketRepository,
    private val productRepository: ProductRepository
) {

    fun execute(customerId: Int, productName: String): Basket {
        val product = productRepository.getProductByName(productName)!!

        var basket = basketRepository.getBasketByCustomerId(customerId)
            ?: basketRepository.createBasket(customerId)

        val existingItem = basket.items.find { it.product.name == productName }

        val updatedItems = if (existingItem != null) {
            basket.items.map { item ->
                if (item.product.name == productName) {
                    item.copy(quantity = item.quantity + 1)
                } else {
                    item
                }
            }
        } else {
            basket.items + CartItem(product, 1)
        }

        basket = basket.copy(items = updatedItems)
        basketRepository.updateBasket(basket)
        return basket
    }
}