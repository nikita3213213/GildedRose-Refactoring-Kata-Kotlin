package com.gildedrose

import org.junit.jupiter.api.Assertions.assertEquals
import kotlin.test.Test

internal class NormalItemTest {

    @Test
    fun degradesBy1_beforeSellDate() {
        val items = listOf(Item("foo", 5, 10))
        val app = GildedRose(items)

        app.updateQuality()

        assertItem(items[0], "foo", 4, 9)
    }

    @Test
    fun degradesBy2_afterSellDate() {
        val items = listOf(Item("foo", 0, 10))
        val app = GildedRose(items)

        app.updateQuality()

        assertItem(items[0], "foo", -1, 8)
    }

    @Test
    fun qualityNeverNegative() {
        val items = listOf(Item("foo", 0, 0))
        val app = GildedRose(items)

        app.updateQuality()

        assertItem(items[0], "foo", -1, 0)
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertEquals(name, item.name)
        assertEquals(sellIn, item.sellIn)
        assertEquals(quality, item.quality)
    }
}