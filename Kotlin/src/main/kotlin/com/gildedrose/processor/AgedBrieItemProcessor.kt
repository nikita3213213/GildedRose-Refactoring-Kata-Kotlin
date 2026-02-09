package com.gildedrose.processor

import com.gildedrose.Item

/**
 * Processor for "Aged Brie" items.
 */
internal class AgedBrieItemProcessor : AbstractItemProcessor() {

    override fun updateQuantity(item: Item) {
        val qualityIncrement = if (item.sellIn < 0) 2 else 1
        item.quality += qualityIncrement
    }
}