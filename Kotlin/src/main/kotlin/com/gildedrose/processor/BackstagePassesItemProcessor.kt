package com.gildedrose.processor

import com.gildedrose.Item

/**
 * Processor for Backstage items.
 */
internal class BackstagePassesItemProcessor : AbstractItemProcessor() {

    override fun updateQuantity(item: Item) {
        when {
            item.sellIn < 0 -> item.quality = 0
            item.sellIn < 5 -> item.quality += 3
            item.sellIn < 10 -> item.quality += 2
            else -> item.quality += 1
        }
    }
}