package cn.nanosecond.learninglangchain

import cn.nanosecond.learninglangchain.ai.assitant.ChatAssistant
import cn.nanosecond.learninglangchain.ai.assitant.SeparateChatAssistant
import dev.langchain4j.data.message.UserMessage
import dev.langchain4j.memory.chat.MessageWindowChatMemory
import dev.langchain4j.model.openai.OpenAiChatModel
import dev.langchain4j.service.AiServices
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class LearningLangchainApplicationTests(
    @Autowired private val chatAssistant: ChatAssistant,
    @Autowired private val openAiChatModel: OpenAiChatModel,
    @Autowired private val separateChatAssistant: SeparateChatAssistant,
) {

    @Test
    fun helloWorld() {
        print(chatAssistant.chat("你是谁？"))
    }

    @Test
    fun testMemory() {
        print(chatAssistant.chat("我是王小二"))
        print(chatAssistant.chat("你知道我是谁吗"))
    }

    @Test
    fun memoryTest() {
        // 第一轮
        val userMessage1 = UserMessage.userMessage("你好，我叫王小二")
        val chatResponse = openAiChatModel.chat(userMessage1)
        val aiMessage1 = chatResponse.aiMessage()
        println(aiMessage1)

        // 第二轮
        val userMessage2 = UserMessage.userMessage("你知道我是谁吗？")
        val chatResponse2 = openAiChatModel.chat(listOf(userMessage1, aiMessage1, userMessage2))
        val aiMessage2 = chatResponse2.aiMessage()
        println(aiMessage2)
    }

    @Test
    fun testChatMemory() {
        val chatMemory = MessageWindowChatMemory.withMaxMessages(10)

        val assistant = AiServices.builder(ChatAssistant::class.java)
            .chatLanguageModel(openAiChatModel)
            .chatMemory(chatMemory)
            .build()

        println(assistant.chat("你好，我叫王小二"))
        println(assistant.chat("你知道我是谁吗？"))

    }

    @Test
    fun testSeparateChatAssistant() {
        println(separateChatAssistant.chat(1, "你好，我是王小二"))
        println(separateChatAssistant.chat(1, "你知道我是谁吗？"))

        println(separateChatAssistant.chat(2, "你知道我是谁吗？"))
    }
}
