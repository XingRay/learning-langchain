package cn.nanosecond.learninglangchain

import cn.nanosecond.learninglangchain.ai.assitant.SeparateChatAssistant
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class PromptTest(
    @Autowired
    private val separateChatAssistant: SeparateChatAssistant
) {

    @Test
    fun testSystemMessage() {
        println(separateChatAssistant.chat(4, "今天几号"))
    }

    @Test
    fun testUserInfo() {
        val username = "王小二"
        val age = 18

        println(separateChatAssistant.chat3(5, "我是谁？ 我多大了？", username, age))
    }
}