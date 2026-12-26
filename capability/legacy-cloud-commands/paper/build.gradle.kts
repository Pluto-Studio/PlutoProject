plugins {
    id("plutoproject.paper")
    id("plutoproject.runtime-module")
}

dependencies {
    implementation(projects.kernel.api)
    implementation(projects.kernel.api.paper)
    implementation(projects.capability.legacyCloudCommands.api.paper)
    implementation(libs.bundles.cloud)
    implementation(libs.cloud.paper)

    constraints {
        // https://github.com/Incendo/cloud-minecraft/pull/177
        implementation(libs.cloud.bukkit)
    }
}
