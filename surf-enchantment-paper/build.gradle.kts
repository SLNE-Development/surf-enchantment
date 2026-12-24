import dev.slne.surf.api.gradle.util.registerRequired

plugins {
    id("dev.slne.surf.api.gradle.paper-plugin")
}

dependencies {
    api(projects.surfEnchantmentApi)
    compileOnly(libs.surf.core.api.paper)

    testImplementation(libs.surf.core.api.paper)
    testImplementation(libs.surf.core.i18n)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

surfPaperPluginApi {
    mainClass("dev.slne.surf.enchantment.paper.SurfEnchantment")
    bootstrapper("dev.slne.surf.enchantment.paper.SurfEnchantmentBootstrap")

    generateLibraryLoader(false)
    foliaSupported(true)

    authors.addAll("Ammo", "twisti", "red", "jofield")

    serverDependencies {
        registerRequired("surf-core-paper")
        registerRequired("packetevents")
    }
}

tasks.test {
    useJUnitPlatform()
}
