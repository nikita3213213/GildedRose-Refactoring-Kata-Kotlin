package com.gildedrose

import org.junit.jupiter.api.Assertions.assertEquals
import kotlin.test.Test

internal class AgedBrieTest {

    @Test
    fun increasesBy1_beforeSellDate() {
        val items = listOf(Item("Aged Brie", 2, 0))
        val app = GildedRose(items)

        app.updateQuality()

        assertItem(items[0], "Aged Brie", 1, 1)
    }

    @Test
    fun increasesBy2_afterSellDate() {
        val items = listOf(Item("Aged Brie", 0, 10))
        val app = GildedRose(items)

        app.updateQuality()

        assertItem(items[0], "Aged Brie", -1, 12)
    }

    @Test
    fun qualityNeverMoreThan50() {
        val items = listOf(Item("Aged Brie", 5, 50))
        val app = GildedRose(items)

        app.updateQuality()

        assertItem(items[0], "Aged Brie", 4, 50)
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertEquals(name, item.name)
        assertEquals(sellIn, item.sellIn)
        assertEquals(quality, item.quality)
    }
}