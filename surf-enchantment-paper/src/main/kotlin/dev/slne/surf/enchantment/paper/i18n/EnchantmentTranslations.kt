package dev.slne.surf.enchantment.paper.i18n

import dev.slne.surf.api.paper.builder.LoreBuilder
import dev.slne.surf.core.api.i18n.SurfTranslationsApi
import dev.slne.surf.core.api.i18n.TranslationRegistration
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TranslatableComponent
import net.kyori.adventure.text.TranslationArgument
import net.kyori.adventure.text.renderer.TranslatableComponentRenderer
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import net.kyori.adventure.translation.GlobalTranslator
import net.kyori.adventure.translation.Translator
import org.slf4j.Logger
import java.text.MessageFormat
import java.util.*

const val TRANSLATION_NAMESPACE = "enchantment"

/**
 * Keys of item texts: enchantment names and lore, which are defined without knowing who reads them.
 *
 * Minecraft's own keys start with `enchantment.` too (`enchantment.minecraft.sharpness`,
 * `enchantment.level.1`), so only these prefixes are claimed by [ItemTextTranslator].
 */
private val ITEM_TEXT_PREFIXES = listOf(
    "$TRANSLATION_NAMESPACE.name.",
    "$TRANSLATION_NAMESPACE.lore.",
)

private fun isItemText(key: String) = ITEM_TEXT_PREFIXES.any(key::startsWith)

/**
 * A translatable component for an item text, to be rendered for each viewer.
 *
 * Item lore must be rendered with [renderItemTexts] before it is sent: Paper does not render
 * translatable components inside item stacks, and the client does not know these keys.
 * [placeholders] travel as pairs of arguments (name, value).
 */
fun itemText(
    key: String,
    vararg placeholders: Pair<String, Any>,
    fallback: String? = null,
): Component {
    require(isItemText(key)) { "Key $key is not an item text" }

    val arguments = placeholders.flatMap { (name, value) ->
        listOf(TranslationArgument.component(Component.text(name)), translationArgument(value))
    }

    return Component.translatable()
        .key(key)
        .fallback(fallback)
        .arguments(arguments)
        .build()
}

/** The name of a custom enchantment, `enchantment.name.<id>`; [fallback] is shown where it is not rendered. */
fun enchantmentName(id: String, fallback: String) = itemText("$TRANSLATION_NAMESPACE.name.$id", fallback = fallback)

/**
 * Adds the lore of `enchantment.lore.<id>`: one line with that key, or for [lines] > 1 one line per
 * key `enchantment.lore.<id>.line-<n>`. Every line gets all [placeholders].
 */
fun LoreBuilder.loreLines(id: String, vararg placeholders: Pair<String, Any>, lines: Int = 1) {
    val key = "$TRANSLATION_NAMESPACE.lore.$id"
    if (lines == 1) {
        line { append(itemText(key, *placeholders)) }
        return
    }

    for (index in 1..lines) {
        line { append(itemText("$key.line-$index", *placeholders)) }
    }
}

private val itemTextRenderer = TranslatableComponentRenderer.usingTranslationSource(ItemTextTranslator)

/**
 * Renders the item texts in these lines in [language] (`de`, `en`). Other translatable components,
 * such as Minecraft's own enchantment names, are left to the client.
 */
fun List<Component>.renderItemTexts(language: String): List<Component> {
    val locale = Locale.forLanguageTag(language)
    return map { itemTextRenderer.render(it, locale) }
}

private fun translationArgument(value: Any): TranslationArgument = when (value) {
    is Number -> TranslationArgument.numeric(value)
    is Boolean -> TranslationArgument.bool(value)
    is Component -> TranslationArgument.component(value)
    else -> TranslationArgument.component(Component.text(value.toString()))
}

/**
 * Renders item texts with surf-core's texts in the language of the given locale, English if surf-core
 * does not have that language.
 *
 * [renderItemTexts] passes the viewer's language. Paper, for example in chat, passes the client's
 * locale, which does not include the override in `/settings`.
 */
object ItemTextTranslator : Translator {
    private val name = Key.key("surf-enchantment", "translations")
    private val plain = PlainTextComponentSerializer.plainText()

    override fun name(): Key = name

    override fun canTranslate(key: String, locale: Locale): Boolean = isItemText(key)

    override fun translate(key: String, locale: Locale): MessageFormat? = null

    override fun translate(component: TranslatableComponent, locale: Locale): Component? {
        val key = component.key()
        if (!isItemText(key)) return null

        val language = locale.language.takeIf { it in SurfTranslationsApi.languages } ?: "en"
        val placeholders = component.arguments()
            .chunked(2)
            .filter { it.size == 2 }
            .map { (name, value) -> plain.serialize(name.asComponent()) to placeholderValue(value) }
            .toTypedArray()

        val rendered = SurfTranslationsApi.translate(language, key, *placeholders)

        return Component.text()
            .style(component.style())
            .append(rendered)
            .append(component.children())
            .build()
    }

    private fun placeholderValue(argument: TranslationArgument): Any? = when (val value = argument.value()) {
        is Component -> if (value.children().isEmpty() && value.style().isEmpty) plain.serialize(value) else value
        else -> value
    }
}

fun registerEnchantmentTranslations(classLoader: ClassLoader, logger: Logger) {
    when (val result = SurfTranslationsApi.registerTranslations(TRANSLATION_NAMESPACE, classLoader)) {
        is TranslationRegistration.Registered ->
            result.warnings.forEach { logger.warn("Translation problem: {}", it) }

        else -> logger.error("Translations of {} not registered: {}", TRANSLATION_NAMESPACE, result)
    }

    GlobalTranslator.translator().addSource(ItemTextTranslator)
}

fun unregisterEnchantmentTranslations() {
    GlobalTranslator.translator().removeSource(ItemTextTranslator)
}
