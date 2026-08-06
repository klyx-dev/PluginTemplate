package com.klyx.plugin.template

import com.klyx.api.plugin.KlyxPlugin
import com.klyx.api.plugin.PluginManifest
import com.klyx.api.plugin.plugin
import com.klyx.api.service.Logger
import com.klyx.api.service.info
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

@PluginManifest(
    id = "com.klyx.plugin.template",
    name = "Plugin Template",
)
class MyPlugin : KlyxPlugin {

    private val logger: Logger by plugin()

    override suspend fun onLoad() {
        logger.info("Hello from MyPlugin")
        delay(1.seconds)
        logger.info("MyPlugin is loading")
        delay(1.seconds)
        logger.info("MyPlugin is loaded")
        (1..20).forEach {
            logger.info("MyPlugin is running $it")
            delay(100.milliseconds)
        }
    }

    override suspend fun onStart() {
        logger.info("MyPlugin is running")
    }

    override suspend fun onStop() {
        logger.info("MyPlugin is stopping")
    }

    override suspend fun onUnload() {
        logger.info("MyPlugin is unloading")
    }
}
