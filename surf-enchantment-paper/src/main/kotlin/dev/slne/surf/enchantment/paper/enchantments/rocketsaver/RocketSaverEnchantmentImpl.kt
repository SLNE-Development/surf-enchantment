@file:Suppress("UnstableApiUsage")

package dev.slne.surf.enchantment.paper.enchantments.rocketsaver

import com.google.auto.service.AutoService
import dev.slne.surf.api.core.messages.adventure.key
import dev.slne.surf.enchantment.paper.i18n.enchantmentName
import dev.slne.surf.enchantment.paper.i18n.loreLines
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.enchantment.api.enchantment.AbstractCustomEnchantment
import dev.slne.surf.enchantment.api.enchantments.RocketSaverEnchantment
import dev.slne.surf.enchantment.api.utils.CustomItemTypeTags
import dev.slne.surf.enchantment.paper.enchantments.rocketsaver.listeners.RocketSaverListener
import io.papermc.paper.registry.data.EnchantmentRegistryEntry
import org.bukkit.inventory.EquipmentSlotGroup

@AutoService(RocketSaverEnchantment::class)
class RocketSaverEnchantmentImpl : AbstractCustomEnchantment(
    key = key("surf", "rocket_saver_v3"),
    displayName = enchantmentName("rocket-saver", "Rocket Saver"),
    rarity = Rarity.MYTHIC,
    description = { level ->
        loreLines("rocket-saver", "chance" to level * CHANCE_PER_LEVEL, lines = 2)
    },
    supportedItems = CustomItemTypeTags.ROCKET_SAVER_KEY.tagKey,
    weight = 2,
    minimumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        15,
        9
    ),
    maximumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        65,
        9
    ),
    activeSlots = setOf(EquipmentSlotGroup.CHEST),
    maxLevel = 3,
    obtainableFromGameplay = false,
    listeners = setOf(RocketSaverListener)
), RocketSaverEnchantment {
    companion object {
        const val CHANCE_PER_LEVEL = 15
    }
}