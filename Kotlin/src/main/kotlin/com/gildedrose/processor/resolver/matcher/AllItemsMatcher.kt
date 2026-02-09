package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher that matches all items.
 */
internal class AllItemsMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = true
}