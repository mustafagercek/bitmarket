package data

import domain.entity.Basket
import domain.repository.BasketRepository

class BasketRepositoryImpl : BasketRepository {
    private val customerBaskets = mutableMapOf<Int, Basket>()

    override fun createBasket(customerId: Int): Basket {
        val newBasket = Basket(customerId = customerId)
        customerBaskets[customerId] = newBasket
        return newBasket
    }

    override fun getBasketByCustomerId(customerId: Int): Basket? {
        return customerBaskets[customerId]
    }

    override fun updateBasket(basket: Basket): Basket {
        customerBaskets[basket.customerId] = basket
        return basket
    }

    override fun deleteBasketByCustomerId(customerId: Int) {
        customerBaskets.remove(customerId)
    }
}
