package cn.nanosecond.learninglangchain.ai.assitant

import dev.langchain4j.service.MemoryId
import dev.langchain4j.service.SystemMessage
import dev.langchain4j.service.UserMessage
import dev.langchain4j.service.V

interface SeparateChatAssistant {

    //    @SystemMessage("你是我的好朋友，请用东北话回答问题。今天是{{current_date}}")
    @SystemMessage(fromResource = "my-prompt-template.txt")
    fun chat(@MemoryId memoryId: Int, @UserMessage message: String): String

    @SystemMessage(fromResource = "my-prompt-template3.txt")
    fun chat3(
        @MemoryId memoryId: Int,
        @UserMessage message: String,
        @V("username") username: String,
        @V("age") age: Int,
    ): String
}