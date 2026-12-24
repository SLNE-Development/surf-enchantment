package dev.slne.surf.enchantment.paper.i18n

import dev.slne.surf.api.paper.builder.LoreBuilder
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TranslatableComponent
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ItemTextRenderingTest {
    private val plain = PlainTextComponentSerializer.plainText()

    private val lore = LoreBuilder().apply {
        line { append(enchantmentName("rocket-ride", "Rocket Ride").color(NamedTextColor.LIGHT_PURPLE)) }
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
            lore.renderItemTexts("de").map(plain::serialize)
        )
        assertEquals("Rocket Ride", plain.serialize(lore.renderItemTexts("en").first()))
        assertTrue(plain.serialize(lore.renderItemTexts("en").last()).contains("7.5%"))
    }

    /** Paper does not render translatable components inside item stacks, the client would show the key. */
    @Test
    fun `no key of this plugin is left for the client`() {
        for (language in listOf("de", "en")) {
            assertEquals(emptyList<String>(), lore.renderItemTexts(language).flatMap(::translationKeys))
        }
    }

    @Test
    fun `minecraft's own keys are left to the client`() {
        val name = Component.translatable("enchantment.minecraft.blast_protection")

        assertEquals(listOf(name), listOf(name).renderItemTexts("de"))
    }

    @Test
    fun `names keep their colour`() {
        val name = enchantmentName("rocket-ride", "Rocket Ride").color(NamedTextColor.LIGHT_PURPLE)

        assertEquals(NamedTextColor.LIGHT_PURPLE, listOf(name).renderItemTexts("de").single().color())
    }

    private fun translationKeys(component: Component): List<String> =
        listOfNotNull((component as? TranslatableComponent)?.key()) + component.children().flatMap(::translationKeys)
}
