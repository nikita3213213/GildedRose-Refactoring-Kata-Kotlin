package com.gildedrose

import org.junit.jupiter.api.Assertions.assertEquals
import kotlin.test.Test

internal class SulfurasTest {

    @Test
    fun neverChanges_sellInAndQualityStaySame() {
        val items = listOf(Item(NAME, 0, 80))
        val app = GildedRose(items)

        updateDays(app, 5)

        assertItem(items[0], NAME, 0, 80)
    }

    @Test
    fun neverChanges_evenWithNegativeSellIn() {
        val items = listOf(Item(NAME, -1, 80))
        val app = GildedRose(items)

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
    }
}