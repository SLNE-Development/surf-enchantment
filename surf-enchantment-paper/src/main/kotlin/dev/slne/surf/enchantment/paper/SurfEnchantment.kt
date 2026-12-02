package dev.slne.surf.enchantment.paper

import com.github.shynixn.mccoroutine.folia.SuspendingJavaPlugin
import dev.slne.surf.api.paper.event.register
import dev.slne.surf.api.paper.packet.SurfPaperPacketApi
import dev.slne.surf.enchantment.paper.commands.surfEnchantmentCommand
import dev.slne.surf.enchantment.paper.enchantment.enchantmentManagerImpl
import dev.slne.surf.enchantment.paper.i18n.registerEnchantmentTranslations
import dev.slne.surf.enchantment.paper.i18n.unregisterEnchantmentTranslations
import dev.slne.surf.enchantment.paper.listener.GameplayObtainabilityListener
import dev.slne.surf.enchantment.paper.listener.OverMaxAnvilEnchantmentsListener
import dev.slne.surf.enchantment.paper.lore.SurfEnchantmentPacketLoreHandler
import org.bukkit.plugin.java.JavaPlugin

class SurfEnchantment : SuspendingJavaPlugin() {
    override suspend fun onLoadAsync() {
        registerEnchantmentTranslations(javaClass.classLoader, slF4JLogger)
        enchantmentManagerImpl.freeze()
        enchantmentManagerImpl.registerVanillaEnchantments()
    }

    override suspend fun onEnableAsync() {
        enchantmentManagerImpl.registerEnchantmentListeners()
        SurfPaperPacketApi.INSTANCE.registerPacketLoreListenerGlobal(
            this,
            SurfEnchantmentPacketLoreHandler
        )
        enchantmentManagerImpl.startEnchantmentJobs()

        surfEnchantmentCommand()

        OverMaxAnvilEnchantmentsListener.register()
        GameplayObtainabilityListener.register()
    }

    override suspend fun onDisableAsync() {
        enchantmentManagerImpl.stopEnchantmentJobs()
        unregisterEnchantmentTranslations()
    }
}

val plugin get() = JavaPlugin.getPlugin(SurfEnchantment::class.java)
