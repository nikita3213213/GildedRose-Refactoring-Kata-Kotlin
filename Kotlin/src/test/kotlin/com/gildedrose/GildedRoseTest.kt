package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver
import com.gildedrose.processor.resolver.ItemProcessorResolverFactory
import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class GildedRoseTest {

    @BeforeAll
    fun setup() {
        itemProcessorResolver = ItemProcessorResolverFactory.create()
    }

    @Test
    fun afterOneDay() {
        val items = textFixtureItems()
        val app = GildedRose(items, itemProcessorResolver)

        updateDays(app, 1)

        assertAll(
            { assertItem(items[0], "+5 Dexterity Vest", 9, 19) },
            { assertItem(items[1], "Aged Brie", 1, 1) },
            { assertItem(items[2], "Elixir of the Mongoose", 4, 6) },
            { assertItem(items[3], "Sulfuras, Hand of Ragnaros", 0, 80) },
            { assertItem(items[4], "Sulfuras, Hand of Ragnaros", -1, 80) },
            { assertItem(items[5], "Backstage passes to a TAFKAL80ETC concert", 14, 21) },
            { assertItem(items[6], "Backstage passes to a TAFKAL80ETC concert", 9, 50) },
            { assertItem(items[7], "Backstage passes to a TAFKAL80ETC concert", 4, 50) },
            { assertItem(items[8], "Conjured Mana Cake", 2, 4) }
        )
    }

    @Test
    fun afterTwoDays() {
        val items = textFixtureItems()
        val app = GildedRose(items, itemProcessorResolver)

        updateDays(app, 2)

        assertAll(
            { assertItem(items[0], "+5 Dexterity Vest", 8, 18) },
            { assertItem(items[1], "Aged Brie", 0, 2) },
            { assertItem(items[2], "Elixir of the Mongoose", 3, 5) },
            { assertItem(items[3], "Sulfuras, Hand of Ragnaros", 0, 80) },
            { assertItem(items[4], "Sulfuras, Hand of Ragnaros", -1, 80) },
            { assertItem(items[5], "Backstage passes to a TAFKAL80ETC concert", 13, 22) },
            { assertItem(items[6], "Backstage passes to a TAFKAL80ETC concert", 8, 50) },
            { assertItem(items[7], "Backstage passes to a TAFKAL80ETC concert", 3, 50) },
            { assertItem(items[8], "Conjured Mana Cake", 1, 2) }
        )
    }

    private fun updateDays(app: GildedRose, days: Int) {
        repeat(days) {
            app.updateQuality()
        }
    }

    private fun assertItem(item: Item, name: String, sellIn: Int, quality: Int) {
        assertAll(
            { assertEquals(name, item.name) },
            { assertEquals(sellIn, item.sellIn) },
            { assertEquals(quality, item.quality) }
        )
    }

    private fun textFixtureItems(): List<Item> =
        listOf(
            Item("+5 Dexterity Vest", 10, 20),
            Item("Aged Brie", 2, 0),
            Item("Elixir of the Mongoose", 5, 7),
            Item("Sulfuras, Hand of Ragnaros", 0, 80),
            Item("Sulfuras, Hand of Ragnaros", -1, 80),
            Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            Item("Backstage passes to a TAFKAL80ETC concert", 10, 49),
            Item("Backstage passes to a TAFKAL80ETC concert", 5, 49),
            Item("Conjured Mana Cake", 3, 6)
        )

    private companion object {
        private lateinit var itemProcessorResolver: ItemProcessorResolver
    }
}


