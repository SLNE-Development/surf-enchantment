package dev.slne.surf.enchantment.paper.i18n

import dev.slne.surf.api.core.messages.adventure.plain
import dev.slne.surf.api.paper.builder.LoreBuilder
import dev.slne.surf.core.i18n.Languages
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.ComponentIteratorType
import net.kyori.adventure.text.TranslatableComponent
import net.kyori.adventure.text.format.NamedTextColor
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ItemTextRenderingTest {
    private val name = enchantmentName("rocket-ride", "Rocket Ride").color(NamedTextColor.LIGHT_PURPLE)

    private val lore = LoreBuilder().apply {
        line { append(name) }
        loreLines(
            "vanilla.blast-protection",
            "damage" to 32,
            "knockback" to 7.5,
            lines = 2
        )
    }.build()

    @Test
    fun `item texts are rendered in the given language`() {
        assertEquals(
            listOf(
                "Rocket Ride",
                "Reduziert eingehenden Explosionsschaden um 32%",
                "und eingehenden Explosionsrückstoß um 7,5%",
            ),
            lore.renderItemTexts("de").map { it.plain() }
        )
        assertEquals(
            listOf(
                "Rocket Ride",
                "Reduces incoming explosion damage by 32%",
                "and incoming explosion knockback by 7.5%",
            ),
            lore.renderItemTexts("en").map { it.plain() }
        )
    }

    @Test
    fun `no key of this plugin is left for the client`() {
        for (language in Languages.SUPPORTED) {
            val keys = lore.renderItemTexts(language)
                .flatMap { it.iterable(ComponentIteratorType.DEPTH_FIRST) }
                .filterIsInstance<TranslatableComponent>()
                .map { it.key() }

            assertEquals(emptyList<String>(), keys)
        }
    }

    @Test
    fun `minecraft's own keys are left to the client`() {
        val vanillaName = Component.translatable("enchantment.minecraft.blast_protection")

        assertEquals(listOf(vanillaName), listOf(vanillaName).renderItemTexts("de"))
    }

    @Test
    fun `names keep their colour`() {
        assertEquals(NamedTextColor.LIGHT_PURPLE, listOf(name).renderItemTexts("de").single().color())
    }
}
