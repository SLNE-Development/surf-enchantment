@file:Suppress("UnstableApiUsage")

package dev.slne.surf.enchantment.paper.enchantments.silentnight

import com.google.auto.service.AutoService
import dev.slne.surf.api.core.messages.adventure.key
import dev.slne.surf.enchantment.paper.i18n.enchantmentName
import dev.slne.surf.enchantment.paper.i18n.loreLines
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.enchantment.api.enchantment.AbstractCustomEnchantment
import dev.slne.surf.enchantment.api.enchantments.SilentNightEnchantment
import dev.slne.surf.enchantment.api.utils.CustomItemTypeTags
import dev.slne.surf.enchantment.paper.enchantments.silentnight.listeners.SilentNightListener
import io.papermc.paper.registry.data.EnchantmentRegistryEntry
import io.papermc.paper.registry.keys.EnchantmentKeys
import io.papermc.paper.registry.keys.tags.EnchantmentTagKeys

@AutoService(SilentNightEnchantment::class)
class SilentNightEnchantmentImpl : AbstractCustomEnchantment(
    key = key("surf", "silent_night"),
    displayName = enchantmentName("silent-night", "Silent Night"),
    rarity = Rarity.EPIC,
    description = {
        loreLines("silent-night")
    },
    supportedItems = CustomItemTypeTags.SILENT_NIGHT_KEY.tagKey,
    weight = 2,
    minimumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        15,
        9
    ),
    maximumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        65,
        9
    ),
    tags = setOf(
        EnchantmentTagKeys.IN_ENCHANTING_TABLE,
        EnchantmentTagKeys.ON_RANDOM_LOOT,
        EnchantmentTagKeys.TREASURE
    ),
    exclusiveWith = setOf(EnchantmentKeys.LOOTING.key()),
    maxLevel = 1,
    listeners = setOf(SilentNightListener)
), SilentNightEnchantment