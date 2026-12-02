@file:Suppress("UnstableApiUsage")

package dev.slne.surf.enchantment.paper.enchantments.telekinesis

import com.google.auto.service.AutoService
import dev.slne.surf.api.core.messages.adventure.key
import dev.slne.surf.enchantment.paper.i18n.enchantmentName
import dev.slne.surf.enchantment.paper.i18n.loreLines
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.core.util.objectSetOf
import dev.slne.surf.enchantment.api.enchantment.AbstractCustomEnchantment
import dev.slne.surf.enchantment.api.enchantments.telekinesis.TelekinesisEnchantment
import dev.slne.surf.enchantment.api.utils.CustomItemTypeTags
import dev.slne.surf.enchantment.paper.enchantments.telekinesis.listeners.TelekinesisListener
import io.papermc.paper.registry.data.EnchantmentRegistryEntry
import io.papermc.paper.registry.keys.tags.EnchantmentTagKeys

@AutoService(TelekinesisEnchantment::class)
class TelekinesisEnchantmentImpl : AbstractCustomEnchantment(
    key = key("surf", "telekinesis"),
    displayName = enchantmentName("telekinesis", "Telekinesis"),
    rarity = Rarity.EPIC,
    description = {
        loreLines("telekinesis")
    },
    supportedItems = CustomItemTypeTags.TELEKINESIS_KEY.tagKey,
    weight = 2,
    minimumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        15,
        9
    ),
    maximumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        65,
        9
    ),
    tags = objectSetOf(
        EnchantmentTagKeys.IN_ENCHANTING_TABLE,
        EnchantmentTagKeys.ON_RANDOM_LOOT
    ),
    maxLevel = 1,
    listeners = objectSetOf(TelekinesisListener)
), TelekinesisEnchantment