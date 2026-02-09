package com.gildedrose

import com.gildedrose.processor.resolver.ItemProcessorResolver

class GildedRose(
    private val items: List<Item>,
    private val itemProcessorResolver: ItemProcessorResolver
) {

    fun updateQuality() {
        for (item in items) {

            val itemProcessor = itemProcessorResolver.resolve(item)
            itemProcessor.process(item)
        }
    }

}

