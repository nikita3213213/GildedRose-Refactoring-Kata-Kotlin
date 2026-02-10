package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver
import com.gildedrose.processor.resolver.ItemProcessorResolverFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.TestInstance
import kotlin.test.Test

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class NormalItemTest {

    @BeforeAll
    fun setup() {
        itemProcessorResolver = ItemProcessorResolverFactory.create()
    }

    @Test
    fun degradesBy1_beforeSellDate() {
        val items = listOf(Item("foo", 5, 10))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], "foo", 4, 9)
    }

    @Test
    fun degradesBy2_afterSellDate() {
        val items = listOf(Item("foo", 0, 10))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], "foo", -1, 8)
    }

    @Test
    fun qualityNeverNegative() {
        val items = listOf(Item("foo", 0, 0))
        val app = GildedRose(items, itemProcessorResolver)

        app.updateQuality()

        assertItem(items[0], "foo", -1, 0)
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