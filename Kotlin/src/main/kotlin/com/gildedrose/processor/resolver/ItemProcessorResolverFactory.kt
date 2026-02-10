package com.gildedrose.processor.resolver

import com.gildedrose.processor.AgedBrieItemProcessor
import com.gildedrose.processor.BackstagePassesItemProcessor
import com.gildedrose.processor.ConjuredItemProcessor
import com.gildedrose.processor.DefaultItemProcessor
import com.gildedrose.processor.ItemProcessor
import com.gildedrose.processor.SulfurasItemProcessor
import com.gildedrose.processor.resolver.matcher.AgedBrieMatcher
import com.gildedrose.processor.resolver.matcher.AllItemsMatcher
import com.gildedrose.processor.resolver.matcher.BackstagePassesMatcher
import com.gildedrose.processor.resolver.matcher.ConjuredMatcher
import com.gildedrose.processor.resolver.matcher.ItemMatcher
import com.gildedrose.processor.resolver.matcher.SulfurasMatcher

/**
 * Factory class for creating an ItemProcessorResolver with the appropriate rules for processing items.
 */
internal object ItemProcessorResolverFactory {

    /**
     * Creates an ItemProcessorResolver with the appropriate rules for processing items.
     *
     * @return An instance of ItemProcessorResolver
     */
    fun create(): ItemProcessorResolver {

        val rules = LinkedHashMap<ItemMatcher, ItemProcessor>()
        rules[SulfurasMatcher()] = SulfurasItemProcessor()
        rules[AgedBrieMatcher()] = AgedBrieItemProcessor()
        rules[ConjuredMatcher()] = ConjuredItemProcessor()
        rules[BackstagePassesMatcher()] = BackstagePassesItemProcessor()
        rules[AllItemsMatcher()] = DefaultItemProcessor()

        return ItemProcessorResolver(rules)
    }
}