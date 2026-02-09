package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver
import com.gildedrose.processor.resolver.ItemProcessorResolverFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.TestInstance
import kotlin.test.Test

@Disabled("Disabled since Conjured items are not yet implemented")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class ConjuredTest {

    @BeforeAll
    fun setup() {
        itemProcessorResolver = ItemProcessorResolverFactory.create()
    }

    @Test
    fun degradesBy2_beforeSellDate() {
        val items = listOf(Item(NAME, 3, 6))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, 2, 4)
    }

    @Test
    fun degradesBy2_afterSellDate() {
        val items = listOf(Item(NAME, 0, 6))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, -1, 4)
    }

    @Test
    fun qualityNeverNegative() {
        val items = listOf(Item(NAME, 3, 1))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, 2, 0)
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertEquals(name, item.name)
        assertEquals(sellIn, item.sellIn)
        assertEquals(quality, item.quality)
    }

    private companion object {
        private const val NAME = "Conjured Mana Cake"
        private lateinit var itemProcessorResolver: ItemProcessorResolver
    }
}