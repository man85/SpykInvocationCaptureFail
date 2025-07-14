package org.bug.kotlin

import io.mockk.coVerify
import io.mockk.spyk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class ChannelMessageProcessorTest {
    @Test
    fun someTest() = runTest {
        val channelMessageProcessor = spyk(ChannelMessageProcessor())
        channelMessageProcessor.addMessageToProcess("test1")
        channelMessageProcessor.addMessageToProcess("test2")
        channelMessageProcessor.addMessageToProcess("test3")
        coVerify(exactly = 3) { channelMessageProcessor.process(any()) }
    }
}
