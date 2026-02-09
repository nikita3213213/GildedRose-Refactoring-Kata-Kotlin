package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for Conjured items.
 */
internal class ConjuredMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = CONJURED == item.name

    private companion object {
        private const val CONJURED = "Conjured Mana Cake"
    }
}