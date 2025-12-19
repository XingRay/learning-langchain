package cn.nanosecond.learninglangchain

import dev.langchain4j.community.model.dashscope.QwenChatModel
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class QWenChatModelTest(
    @Autowired
    private val qwenChatModel: QwenChatModel
) {

    @Test
    fun testChat() {
        println(qwenChatModel.chat("你是谁？"))
    }
}