package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for "Sulfuras" items.
 */
internal class SulfurasMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = SULFURAS == item.name

    private companion object {
        private const val SULFURAS = "Sulfuras, Hand of Ragnaros"
    }
}