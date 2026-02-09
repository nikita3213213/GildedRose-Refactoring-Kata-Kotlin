package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for Aged Brie items.
 */
internal class AgedBrieMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = AGED_BRIE == item.name

    private companion object {
        private const val AGED_BRIE = "Aged Brie";
    }
}