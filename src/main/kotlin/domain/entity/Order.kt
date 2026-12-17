package domain.entity

import kotlin.collections.isNotEmpty

data class Order(
  val id: String? = null,
  val customerId: Int = 0,
  val items: List<CartItem>,
  val total: Double,
  val status: OrderStatus = OrderStatus.PENDING
)