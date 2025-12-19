package cn.nanosecond.learninglangchain

import cn.nanosecond.learninglangchain.ai.assitant.SeparateChatAssistant
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ToolsTest(
    @Autowired val separateChatAssistant: SeparateChatAssistant
) {

    @Test
    fun testCalculator() {
        println(separateChatAssistant.chat(13, "1+2等于几， 475695037565平方根是多少？"))
    }
}