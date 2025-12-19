package cn.nanosecond.learninglangchain.ai.assitant

import dev.langchain4j.service.MemoryId
import dev.langchain4j.service.SystemMessage
import dev.langchain4j.service.UserMessage

interface XiaoZhiAgent {
    @SystemMessage(fromResource = "xiaozhi-prompt-template.txt")
    fun chat(@MemoryId memoryId: Long, @UserMessage message: String): String
}