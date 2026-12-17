package domain.entity

sealed class ProductPromotion {
  object BuyOneGetOneFree : ProductPromotion()
  data class PercentageOff(val percentage: Int) : ProductPromotion()
}

