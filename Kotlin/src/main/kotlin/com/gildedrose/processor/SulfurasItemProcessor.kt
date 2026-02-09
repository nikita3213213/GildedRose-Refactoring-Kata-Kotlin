package com.gildedrose.processor

import com.gildedrose.Item

/**
 * Processor for "Sulfuras, Hand of Ragnaros" items.
 */
internal class SulfurasItemProcessor : AbstractItemProcessor() {

    override fun updateQuantity(item: Item) {
        // Sulfuras, being a legendary item, never has to be sold or decreases in Quality
    }

    override fun updateSellsIn(item: Item) {
        // Sulfuras, being a legendary item, never has to be sold or decreases in Quality
    }

    override fun getQualityMax(): Int = QUALITY_MAX

    private companion object {
        private const val QUALITY_MAX = 80
    }
}