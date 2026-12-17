package domain.repository

import domain.entity.Basket

interface BasketRepository {
    fun createBasket(customerId: Int): Basket
    fun getBasketByCustomerId(customerId: Int): Basket?
    fun updateBasket(basket: Basket): Basket
    fun deleteBasketByCustomerId(customerId: Int)
}
