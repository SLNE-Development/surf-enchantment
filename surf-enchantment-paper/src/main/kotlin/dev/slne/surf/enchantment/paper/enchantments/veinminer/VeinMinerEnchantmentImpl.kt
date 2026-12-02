@file:Suppress("UnstableApiUsage")

package dev.slne.surf.enchantment.paper.enchantments.veinminer

import dev.slne.surf.api.core.messages.adventure.key
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.enchantment.api.enchantment.AbstractCustomEnchantment
import dev.slne.surf.enchantment.api.enchantments.VeinMinerEnchantment
import dev.slne.surf.enchantment.api.utils.CustomItemTypeTags
import dev.slne.surf.enchantment.paper.enchantments.veinminer.listeners.VeinMinerListener
import io.papermc.paper.registry.data.EnchantmentRegistryEntry
import io.papermc.paper.registry.keys.tags.EnchantmentTagKeys
import dev.slne.surf.enchantment.paper.i18n.enchantmentName
import dev.slne.surf.enchantment.paper.i18n.loreLines
import org.bukkit.enchantments.Enchantment

//@AutoService(VeinMinerEnchantment::class)
class VeinMinerEnchantmentImpl : AbstractCustomEnchantment(
    key = key("surf", "vein_miner"),
    displayName = enchantmentName("vein-miner", "Vein Miner"),
    rarity = Rarity.EPIC,
    description = {
        loreLines(
            "vein-miner",
            "ores" to MAX_ORES_TO_MINE,
            "seconds" to COOLDOWN_SECONDS_PER_BLOCK,
            lines = 2
        )
    },
    supportedItems = CustomItemTypeTags.VEIN_MINER_KEY.tagKey,
    weight = 2,
    minimumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        15,
        9
    ),
    maximumCost = EnchantmentRegistryEntry.EnchantmentCost.of(
        65,
        9
    ),
    exclusiveWith = setOf(Enchantment.FORTUNE.key()),
    tags = setOf(
        EnchantmentTagKeys.ON_RANDOM_LOOT,
        EnchantmentTagKeys.IN_ENCHANTING_TABLE,
    ),
    listeners = setOf(VeinMinerListener),
    jobs = setOf(VeinMinerListener.cooldownHandler)
), VeinMinerEnchantment {
    companion object {
        const val MAX_ORES_TO_MINE = 10
        const val COOLDOWN_SECONDS_PER_BLOCK = 2L
    }
}
