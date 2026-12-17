package domain.usecases

import data.BasketRepositoryImpl
import data.ProductRepositoryImpl
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class ScanItemUseCaseTest {

    private val basketRepository = BasketRepositoryImpl()
    private val productRepository = ProductRepositoryImpl()
    private val useCase = ScanItemUseCase(basketRepository, productRepository)

    private val customerId = 1

    @Test
    fun `should scan single item and return basket`() {
        val basket = useCase.execute(customerId, "A0001")

        assertEquals(12.99, basket.total)
        assertEquals(1, basket.items.size)
    }

    @Test
    fun `should scan multiple items and calculate total`() {
        useCase.execute(customerId, "A0001")
        val basket = useCase.execute(customerId, "A0002")

        assertEquals(16.98, basket.total)
        assertEquals(2, basket.items.size)
    }

    @Test
    fun `should apply Buy1Get1Free promotion when scanning same item twice`() {
        useCase.execute(customerId, "A0002")
        val basket = useCase.execute(customerId, "A0002")

        assertEquals(3.99, basket.total)
        assertEquals(1, basket.items.size)
        assertEquals(2, basket.items[0].quantity)
    }

    @Test
    fun `should apply PercentageOff promotion`() {
        useCase.execute(customerId, "A0003")
        val basket = useCase.execute(customerId, "A0003")

        assertEquals(9.00, basket.total)
        assertEquals(1, basket.items.size)
        assertEquals(2, basket.items[0].quantity)
    }

    @Test
    fun `should handle complex scenario with multiple items and promotions`() {
        useCase.execute(customerId, "A0001")
        useCase.execute(customerId, "A0002")
        useCase.execute(customerId, "A0002")
        val basket = useCase.execute(customerId, "A0003")

        assertEquals(21.48, basket.total)
        assertEquals(3, basket.items.size)
    }
}
