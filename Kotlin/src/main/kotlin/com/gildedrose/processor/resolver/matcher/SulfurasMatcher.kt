package com.gildedrose.processor.resolver.matcher

import com.gildedrose.Item

/**
 * Matcher for "Sulfuras" items.
 */
internal class SulfurasMatcher : ItemMatcher {

    override fun match(item: Item): Boolean = ItemNames.SULFURAS == item.name
}