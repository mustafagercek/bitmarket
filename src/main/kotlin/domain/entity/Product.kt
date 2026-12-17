package domain.entity

data class Product(
  val name: String,
  val price: Double,
  val promotion: ProductPromotion? = null
)
