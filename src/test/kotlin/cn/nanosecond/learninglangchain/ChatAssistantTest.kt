package cn.nanosecond.learninglangchain

import cn.nanosecond.learninglangchain.ai.assitant.ChatAssistant
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ChatAssistantTest(
    @Autowired
    private val chatAssistant: ChatAssistant,
) {
    @Test
    fun testUserMessage() {
        println(chatAssistant.chat("我是王小二"))
    }
}