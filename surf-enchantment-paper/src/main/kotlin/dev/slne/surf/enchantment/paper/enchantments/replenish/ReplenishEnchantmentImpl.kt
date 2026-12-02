@file:Suppress("UnstableApiUsage")

package dev.slne.surf.enchantment.paper.enchantments.replenish

import com.google.auto.service.AutoService
import dev.slne.surf.api.core.messages.adventure.key
import dev.slne.surf.enchantment.paper.i18n.enchantmentName
import dev.slne.surf.enchantment.paper.i18n.loreLines
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.enchantment.api.enchantment.AbstractCustomEnchantment
import dev.slne.surf.enchantment.api.enchantments.replenish.ReplenishEnchantment
import dev.slne.surf.enchantment.api.utils.CustomItemTypeTags
import dev.slne.surf.enchantment.paper.enchantments.replenish.listeners.ReplenishListener
import io.papermc.paper.registry.data.EnchantmentRegistryEntry
import io.papermc.paper.registry.keys.tags.EnchantmentTagKeys
import org.bukkit.inventory.EquipmentSlotGroup

@AutoService(ReplenishEnchantment::class)
class ReplenishEnchantmentImpl : AbstractCustomEnchantment(
    key = key("surf", "replenish"),
    displayName = enchantmentName("replenish", "Replenish"),
    rarity = Rarity.RARE,
    description = {
        loreLines("replenish")
    },
    supportedItems = CustomItemTypeTags.REPLENISH_KEY.tagKey,
    weight = 2,
    minimumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        15,
        9
    ),
    maximumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        65,
        9
    ),
    activeSlots = setOf(EquipmentSlotGroup.MAINHAND),
    tags = setOf(
        EnchantmentTagKeys.IN_ENCHANTING_TABLE,
        EnchantmentTagKeys.ON_RANDOM_LOOT,
        EnchantmentTagKeys.TREASURE
    ),
    maxLevel = 1,
    listeners = setOf(ReplenishListener)
), ReplenishEnchantment