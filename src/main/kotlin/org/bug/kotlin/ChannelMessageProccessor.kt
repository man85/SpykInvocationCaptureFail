package org.bug.kotlin

import io.github.oshai.kotlinlogging.KotlinLogging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch

open class ChannelMessageProcessor(
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob())
) {

    companion object {
        private val LOGGER = KotlinLogging.logger("ChannelMessageProcessor")
    }


    private val channel = Channel<String>(
        capacity = 100,
    )

    init {
        initializeExecutingChannel()
    }

    private fun initializeExecutingChannel() {
        scope.launch {
            for (msg in channel) {
                process(msg)
            }
        }
    }

    open suspend fun addMessageToProcess(msg: String) {
        channel.send(msg)
    }

    internal suspend fun process(msg: String) {
        LOGGER.info { "== Process method invoked with `$msg`" }
    }
}