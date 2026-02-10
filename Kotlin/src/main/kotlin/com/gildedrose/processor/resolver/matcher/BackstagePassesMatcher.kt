package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for Backstage Passes items.
 */
internal class BackstagePassesMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = ItemNames.BACKSTAGE_PASSES == item.name
}