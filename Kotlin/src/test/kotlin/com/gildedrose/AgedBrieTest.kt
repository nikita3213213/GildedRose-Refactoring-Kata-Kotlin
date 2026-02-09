package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver
import com.gildedrose.processor.resolver.ItemProcessorResolverFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.TestInstance
import kotlin.test.Test

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class AgedBrieTest {

    @BeforeAll
    fun setup() {
        itemProcessorResolver = ItemProcessorResolverFactory.create()
    }

    @Test
    fun increasesBy1_beforeSellDate() {
        val items = listOf(Item("Aged Brie", 2, 0))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], "Aged Brie", 1, 1)
    }

    @Test
    fun increasesBy2_afterSellDate() {
        val items = listOf(Item("Aged Brie", 0, 10))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], "Aged Brie", -1, 12)
    }

    @Test
    fun qualityNeverMoreThan50() {
        val items = listOf(Item("Aged Brie", 5, 50))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], "Aged Brie", 4, 50)
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertEquals(name, item.name)
        assertEquals(sellIn, item.sellIn)
        assertEquals(quality, item.quality)
    }

    private companion object {
        private lateinit var itemProcessorResolver: ItemProcessorResolver
    }
}