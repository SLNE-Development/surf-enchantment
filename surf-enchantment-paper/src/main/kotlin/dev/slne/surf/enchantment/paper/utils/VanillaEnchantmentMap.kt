package dev.slne.surf.enchantment.paper.utils

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.paper.builder.LoreBuilder
import dev.slne.surf.enchantment.api.utils.Enchantable
import dev.slne.surf.enchantment.paper.i18n.loreLines
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import io.papermc.paper.registry.TypedKey
import io.papermc.paper.registry.keys.EnchantmentKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import org.bukkit.enchantments.Enchantment
import org.jetbrains.annotations.Range
import kotlin.math.ceil
import kotlin.math.min
import kotlin.math.roundToLong

/**
 * Lore of the vanilla enchantments. The names are Minecraft's own translation keys
 * (`enchantment.minecraft.<name>`), which the client translates itself; the descriptions are the
 * keys `enchantment.lore.vanilla.<id>`.
 */
enum class VanillaEnchantmentMap(
    enchantmentKey: TypedKey<Enchantment>,
    override val description: LoreBuilder.(Int) -> Unit,
    override val rarity: Rarity,
) : Enchantable {
    UNBREAKING(
        EnchantmentKeys.UNBREAKING,
        lore("unbreaking") { level -> arrayOf("factor" to 1 + level) },
        Rarity.UNCOMMON,
    ),
    SMITE(
        EnchantmentKeys.SMITE,
        lore("smite") { level -> arrayOf("damage" to 2.5 * level) },
        Rarity.UNCOMMON,
    ),
    BANE_OF_ARTHROPODS(
        EnchantmentKeys.BANE_OF_ARTHROPODS,
        lore("bane-of-arthropods", lines = 2) { level ->
            arrayOf("damage" to 2.5 * level, "seconds" to 0.5 * level)
        },
        Rarity.UNCOMMON,
    ),
    EFFICIENCY(
        EnchantmentKeys.EFFICIENCY,
        lore("efficiency") { level -> arrayOf("percent" to 20 + 5 * level) },
        Rarity.COMMON,
    ),
    IMPALING(
        EnchantmentKeys.IMPALING,
        lore("impaling") { level -> arrayOf("damage" to level * 2.5) },
        Rarity.RARE,
    ),
    THORNS(
        EnchantmentKeys.THORNS,
        lore("thorns", lines = 2) { level -> arrayOf("chance" to level * 15) },
        Rarity.RARE,
    ),
    FEATHER_FALLING(
        EnchantmentKeys.FEATHER_FALLING,
        lore("feather-falling") { level -> arrayOf("percent" to level * 12) },
        Rarity.UNCOMMON,
    ),
    RESPIRATION(
        EnchantmentKeys.RESPIRATION,
        lore("respiration", lines = 2) { level ->
            arrayOf(
                "seconds" to 15 * level,
                "chance" to (level.toDouble() / (level + 1) * 100).toInt()
            )
        },
        Rarity.RARE,
    ),
    PROJECTILE_PROTECTION(
        EnchantmentKeys.PROJECTILE_PROTECTION,
        lore("projectile-protection") { level -> arrayOf("percent" to level * 8) },
        Rarity.UNCOMMON,
    ),
    KNOCKBACK(
        EnchantmentKeys.KNOCKBACK,
        lore("knockback") { level -> arrayOf("percent" to level * 85 + 20) },
        Rarity.UNCOMMON,
    ),
    FIRE_ASPECT(
        EnchantmentKeys.FIRE_ASPECT,
        lore("fire-aspect", lines = 2) { level -> arrayOf("damage" to (level * 4) - 1) },
        Rarity.RARE,
    ),
    LUCK_OF_THE_SEA(
        EnchantmentKeys.LUCK_OF_THE_SEA,
        lore("luck-of-the-sea") { level -> arrayOf("percent" to 2 * level) },
        Rarity.RARE,
    ),
    CHANNELING(
        EnchantmentKeys.CHANNELING,
        lore("channeling"),
        Rarity.EPIC,
    ),
    SHARPNESS(
        EnchantmentKeys.SHARPNESS,
        lore("sharpness") { level -> arrayOf("damage" to 0.5 * level + 1) },
        Rarity.COMMON,
    ),
    SOUL_SPEED(
        EnchantmentKeys.SOUL_SPEED,
        lore("soul-speed") { level -> arrayOf("percent" to (level * 0.105) + 1.3) },
        Rarity.EPIC,
    ),
    LOYALTY(
        EnchantmentKeys.LOYALTY,
        lore("loyalty"),
        Rarity.UNCOMMON,
    ),
    SILK_TOUCH(
        EnchantmentKeys.SILK_TOUCH,
        lore("silk-touch"),
        Rarity.EPIC,
    ),
    QUICK_CHARGE(
        EnchantmentKeys.QUICK_CHARGE,
        lore("quick-charge") { level -> arrayOf("seconds" to level * 0.25) },
        Rarity.UNCOMMON,
    ),
    AQUA_AFFINITY(
        EnchantmentKeys.AQUA_AFFINITY,
        lore("aqua-affinity"),
        Rarity.RARE,
    ),
    MULTISHOT(
        EnchantmentKeys.MULTISHOT,
        lore("multishot"),
        Rarity.RARE,
    ),
    WIND_BURST(
        EnchantmentKeys.WIND_BURST,
        lore("wind-burst") { level -> arrayOf("knockback" to roundTo2(1.15 + 0.35 * level)) },
        Rarity.LEGENDARY,
    ),
    BLAST_PROTECTION(
        EnchantmentKeys.BLAST_PROTECTION,
        lore("blast-protection", lines = 2) { level ->
            arrayOf("damage" to level * 8, "knockback" to level * 15)
        },
        Rarity.RARE,
    ),
    SWEEPING(
        EnchantmentKeys.SWEEPING_EDGE,
        lore("sweeping-edge") { level ->
            arrayOf("percent" to (level.toDouble() / (level + 1) * 100).toInt())
        },
        Rarity.RARE,
    ),
    PIERCING(
        EnchantmentKeys.PIERCING,
        lore("piercing") { level -> arrayOf("count" to level + 1) },
        Rarity.COMMON,
    ),
    FIRE_PROTECTION(
        EnchantmentKeys.FIRE_PROTECTION,
        lore("fire-protection", lines = 2) { level ->
            arrayOf("damage" to level * 8, "time" to level * 15)
        },
        Rarity.UNCOMMON,
    ),
    SWIFT_SNEAK(
        EnchantmentKeys.SWIFT_SNEAK,
        lore("swift-sneak") { level -> arrayOf("percent" to min(level * 15, 100)) },
        Rarity.EPIC,
    ),
    MENDING(
        EnchantmentKeys.MENDING,
        lore("mending"),
        Rarity.LEGENDARY,
    ),
    PROTECTION(
        EnchantmentKeys.PROTECTION,
        lore("protection") { level -> arrayOf("percent" to level * 4) },
        Rarity.COMMON,
    ),
    LURE(
        EnchantmentKeys.LURE,
        lore("lure") { level -> arrayOf("seconds" to level * 5) },
        Rarity.RARE,
    ),
    PUNCH(
        EnchantmentKeys.PUNCH,
        lore("punch") { level -> arrayOf("blocks" to 3 * level) },
        Rarity.RARE,
    ),
    FROST_WALKER(
        EnchantmentKeys.FROST_WALKER,
        lore("frost-walker", lines = 2) { level -> arrayOf("radius" to level + 2) },
        Rarity.RARE,
    ),
    POWER(
        EnchantmentKeys.POWER,
        lore("power") { level -> arrayOf("percent" to 25 * (level + 1)) },
        Rarity.COMMON,
    ),
    RIPTIDE(
        EnchantmentKeys.RIPTIDE,
        lore("riptide", lines = 2),
        Rarity.RARE,
    ),
    LUNGE(
        EnchantmentKeys.LUNGE,
        lore("lunge", lines = 2),
        Rarity.RARE,
    ),
    BREACH(
        EnchantmentKeys.BREACH,
        lore("breach") { level -> arrayOf("percent" to 15 * level) },
        Rarity.RARE,
    ),
    FORTUNE(
        EnchantmentKeys.FORTUNE,
        lore("fortune") { level ->
            val value = ceil(((1.0 / (level + 2)) + ((level + 1).toDouble() / 2)) * 100 - 100)
            arrayOf("percent" to value.toInt())
        },
        Rarity.RARE,
    ),
    DENSITY(
        EnchantmentKeys.DENSITY,
        lore("density") { level -> arrayOf("damage" to 0.5 * level) },
        Rarity.COMMON,
    ),
    LOOTING(
        EnchantmentKeys.LOOTING,
        lore("looting", lines = 2) { level -> arrayOf("common" to level, "rare" to level) },
        Rarity.EPIC,
    ),
    BINDING_CURSE(
        EnchantmentKeys.BINDING_CURSE,
        lore("binding-curse"),
        Rarity.EPIC,
    ),
    DEPTH_STRIDER(
        EnchantmentKeys.DEPTH_STRIDER,
        lore("depth-strider") { level -> arrayOf("percent" to roundTo2(level * 33.333333)) },
        Rarity.RARE,
    ),
    VANISHING_CURSE(
        EnchantmentKeys.VANISHING_CURSE,
        lore("vanishing-curse"),
        Rarity.EPIC,
    ),
    INFINITY(
        EnchantmentKeys.INFINITY,
        lore("infinity"),
        Rarity.EPIC,
    ),
    FLAME(
        EnchantmentKeys.FLAME,
        lore("flame"),
        Rarity.RARE,
    );

    // Since 26.4 a TypedKey is no longer a Key, so unwrap it.
    override val key: Key = enchantmentKey.key()

    /** Minecraft's own name of the enchantment, translated by the client. */
    override val displayName: Component =
        Component.translatable("enchantment.${key.namespace()}.${key.value()}")

    override val maxLevel: @Range(from = 1, to = 255) Int? by lazy {
        RegistryAccess.registryAccess().getRegistry(RegistryKey.ENCHANTMENT).getOrThrow(key).maxLevel
    }

    companion object {
        fun getByKey(key: Key) = entries.find { it.key.asString() == key.asString() }
    }
}

private fun lore(
    id: String,
    lines: Int = 1,
    placeholders: (Int) -> Array<Pair<String, Any>> = { emptyArray() }
): LoreBuilder.(Int) -> Unit = { level ->
    loreLines("vanilla.$id", *placeholders(level), lines = lines)
}

private fun roundTo2(value: Double) = (value * 100).roundToLong() / 100.0
