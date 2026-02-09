package com.gildedrose.processor

import com.gildedrose.Item

/**
 * Abstract base class for item processors that provides common functionality
 * for updating the sellIn and quality values of items.
 */
internal abstract class AbstractItemProcessor : ItemProcessor {

    override fun process(item: Item) {
        updateSellsIn(item)
        updateQuantity(item)
        ensureQualityBounds(item)
    }

    /**
     * Updates the quality of the item.
     *
     * @param item The item to update
     */
    protected abstract fun updateQuantity(item: Item)

    /**
     * Ensures that the quality of the item is within the defined bounds and adjusts it if necessary.
     *
     * @param item The item to check and adjust if necessary
     */
    protected open fun ensureQualityBounds(item: Item) {
        if (item.quality < getQualityMin()) {
            item.quality = getQualityMin()
        }
        if (item.quality > getQualityMax()) {
            item.quality = getQualityMax()
        }
    }

    /**
     * Updates the sellIn value of the item.
     *
     * @param item The item to update
     */
    protected open fun updateSellsIn(item: Item) {
        item.sellIn -= 1
    }

    /**
     * Default maximum quality value for items.
     *
     * @return The maximum quality value for items
     */
    protected open fun getQualityMax(): Int = QUALITY_MAX

    /**
     * Default minimum quality value for items.
     *
     * @return The minimum quality value for items
     */
    protected open fun getQualityMin(): Int = QUALITY_MIN

    private companion object {
        private const val QUALITY_MIN = 0
        private const val QUALITY_MAX = 50
    }
}