package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver
import com.gildedrose.processor.resolver.ItemProcessorResolverFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.TestInstance
import kotlin.test.Test

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class SulfurasTest {

    @BeforeAll
    fun setup() {
        itemProcessorResolver = ItemProcessorResolverFactory.create()
    }

    @Test
    fun neverChanges_sellInAndQualityStaySame() {
        val items = listOf(Item(NAME, 0, 80))
        val app = GildedRose(items, itemProcessorResolver)

        updateDays(app, 5)

        assertItem(items[0], NAME, 0, 80)
    }

    @Test
    fun neverChanges_evenWithNegativeSellIn() {
        val items = listOf(Item(NAME, -1, 80))
        val app = GildedRose(items, itemProcessorResolver)

        updateDays(app, 5)

        assertItem(items[0], NAME, -1, 80)
    }

    private fun updateDays(app: GildedRose, days: Int) {
        repeat(days) {
            app.updateQuality()
        }
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertEquals(name, item.name)
        assertEquals(sellIn, item.sellIn)
        assertEquals(quality, item.quality)
    }

    private companion object {
        private const val NAME = "Sulfuras, Hand of Ragnaros"
        private lateinit var itemProcessorResolver: ItemProcessorResolver
    }
}