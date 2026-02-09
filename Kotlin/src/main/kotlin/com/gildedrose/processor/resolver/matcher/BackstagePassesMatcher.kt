package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for Backstage Passes items.
 */
internal class BackstagePassesMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = BACKSTAGE_PASSES == item.name

    private companion object {
        private const val BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert"
    }
}