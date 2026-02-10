package com.gildedrose.processor.resolver

import com.gildedrose.Item
import com.gildedrose.processor.ItemProcessor
import com.gildedrose.processor.resolver.matcher.ItemMatcher

/**
 * Resolver for determining the appropriate ItemProcessor for a given item based on a set of rules.
 */
class ItemProcessorResolver(
    private val processorMap: LinkedHashMap<ItemMatcher, ItemProcessor>
) {

    /**
     * Resolves the appropriate ItemProcessor for the given item based on the defined rules.
     *
     * @param item The item for which to resolve the processor
     * @return The resolved ItemProcessor
     * @throws RuntimeException if no processor is found for the given item
     */
    fun resolve(item: Item): ItemProcessor {
        for ((matcher, processor) in processorMap) {
            if (matcher.match(item)) {
                return processor
            }
        }
        throw RuntimeException("No processor found for item: ${item.name}")
    }
}