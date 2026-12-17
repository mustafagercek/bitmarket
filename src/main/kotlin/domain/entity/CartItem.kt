package domain.entity

data class CartItem(
    val product: Product,
    val quantity: Int
) {

    fun calculateTotal(): Double = product.promotion?.let { promotion ->
        when (promotion) {
            is ProductPromotion.BuyOneGetOneFree -> {
                val itemsToPayFor = (quantity + 1) / 2
                product.price * itemsToPayFor
            }
            is ProductPromotion.PercentageOff -> {
                val itemTotal = product.price * quantity
                itemTotal * (1 - promotion.percentage / 100.0)
            }
        }
    } ?: run {
        product.price * quantity
    }
}

