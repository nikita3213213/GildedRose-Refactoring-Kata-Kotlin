package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for Conjured items.
 */
internal class ConjuredMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = ItemNames.CONJURED == item.name
}