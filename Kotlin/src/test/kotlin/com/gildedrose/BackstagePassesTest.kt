package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver
import com.gildedrose.processor.resolver.ItemProcessorResolverFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.TestInstance
import kotlin.test.Test

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class BackstagePassesTest {

    @BeforeAll
    fun setup() {
        itemProcessorResolver = ItemProcessorResolverFactory.create()
    }

    @Test
    fun increasesBy1_whenSellInGreaterThan10() {
        val items = listOf(Item(NAME, 15, 20))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, 14, 21)
    }

    @Test
    fun increasesBy2_whenSellInIs10() {
        val items = listOf(Item(NAME, 10, 20))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, 9, 22)
    }

    @Test
    fun increasesBy3_whenSellInIs5() {
        val items = listOf(Item(NAME, 5, 20))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, 4, 23)
    }

    @Test
    fun dropsToZero_afterConcert() {
        val items = listOf(Item(NAME, 0, 20))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, -1, 0)
    }

    @Test
    fun qualityNeverMoreThan50() {
        val items = listOf(Item(NAME, 10, 50))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], NAME, 9, 50)
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertEquals(name, item.name)
        assertEquals(sellIn, item.sellIn)
        assertEquals(quality, item.quality)
    }

    private companion object {
        private const val NAME = "Backstage passes to a TAFKAL80ETC concert"
        private lateinit var itemProcessorResolver: ItemProcessorResolver
    }
}