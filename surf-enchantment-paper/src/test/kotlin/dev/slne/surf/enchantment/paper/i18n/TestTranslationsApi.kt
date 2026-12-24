package dev.slne.surf.enchantment.paper.i18n

import dev.slne.surf.core.api.i18n.SurfTranslationsApi
import dev.slne.surf.core.api.i18n.TranslationRegistration
import dev.slne.surf.core.i18n.DefaultTranslations
import dev.slne.surf.core.i18n.Languages
import dev.slne.surf.core.i18n.TranslationBundle
import dev.slne.surf.core.i18n.Translator
import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import java.util.*

/** Renders the text files of this plugin with surf-core's engine, without a running surf-core. */
class TestTranslationsApi : SurfTranslationsApi {
    private val translator = Translator(TranslationBundle().apply {
        val files = DefaultTranslations.featureFiles(TRANSLATION_NAMESPACE, TestTranslationsApi::class.java.classLoader, languages)
        replaceAll(files.associate { it.language to it.texts })
    })

    override val languages: List<String> get() = Languages.SUPPORTED

    override fun translate(language: String, key: String, vararg placeholders: Pair<String, Any?>): Component =
        translator.translate(key, language, *placeholders)

    override fun translate(audience: Audience, key: String, vararg placeholders: Pair<String, Any?>) = unsupported()
    override fun translate(uuid: UUID, key: String, vararg placeholders: Pair<String, Any?>) = unsupported()
    override fun language(audience: Audience) = unsupported()
    override fun language(uuid: UUID) = unsupported()
    override fun registeredNamespaces() = unsupported()
    override fun registerTranslations(namespace: String, classLoader: ClassLoader): TranslationRegistration = unsupported()

    private fun unsupported(): Nothing = throw UnsupportedOperationException()
}
