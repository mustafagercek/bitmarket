package domain.entity

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class BasketTest {

    private val productA0001 = Product("A0001", 12.99)
    private val productA0002 = Product("A0002", 3.99, ProductPromotion.BuyOneGetOneFree)
    private val productA0003 = Product("A0003", 5.00, ProductPromotion.PercentageOff(10))

    @Test
    fun `should calculate total with no promotions`() {
        val basket = Basket(
            customerId = 1,
            items = listOf(CartItem(productA0001, 1))
        )

        assertEquals(12.99, basket.total)
    }

    @Test
    fun `should apply Buy1Get1Free promotion`() {
        val basket = Basket(
            customerId = 1,
            items = listOf(CartItem(productA0002, 2))
        )

        assertEquals(3.99, basket.total)
    }

    @Test
    fun `should apply PercentageOff promotion`() {
        val basket = Basket(
            customerId = 1,
            items = listOf(CartItem(productA0003, 1))
        )

        assertEquals(4.50, basket.total)
    }

    @Test
    fun `should calculate mixed basket with multiple promotions`() {
        val basket = Basket(
            customerId = 1,
            items = listOf(
                CartItem(productA0001, 1),
                CartItem(productA0002, 2),
                CartItem(productA0003, 1)
            )
        )

        assertEquals(21.48, basket.total)
    }

    @Test
    fun `should return zero total for empty basket`() {
        val basket = Basket(customerId = 1)

        assertEquals(0.0, basket.total)
    }
}
