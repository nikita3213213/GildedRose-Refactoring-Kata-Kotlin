package com.gildedrose.processor

/**
 * Processor for "Conjured" items.
 */
internal class ConjuredItemProcessor : AbstractItemProcessor() {

    override fun updateQuantity(item: com.gildedrose.Item) {
        item.quality -= 2
    }
}