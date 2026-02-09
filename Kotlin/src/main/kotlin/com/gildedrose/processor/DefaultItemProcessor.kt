package com.gildedrose.processor

import com.gildedrose.Item

/**
 * Default processor for items.
 */
internal class DefaultItemProcessor : AbstractItemProcessor() {

    override fun updateQuantity(item: Item) {
        val qualityDecrement = if (item.sellIn < 0) 2 else 1
        item.quality -= qualityDecrement
    }
}