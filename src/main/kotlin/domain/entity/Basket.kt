package domain.entity

data class Basket(
    val customerId: Int = 0,
    val items: List<CartItem> = emptyList(),
) {
    val total = items.sumOf { it.calculateTotal() }
}