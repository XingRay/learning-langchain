package cn.nanosecond.learninglangchain.ai.assitant

import dev.langchain4j.service.UserMessage
import dev.langchain4j.service.V

interface ChatAssistant {

    // 只有一个参数时，可以不用 @V ， 用 {{it}} 作为占位符
    //    @UserMessage("你是我的好朋友，请用上海话回答问题，并添加一些表情符号。{{it}}")
    @UserMessage("你是我的好朋友，请用上海话回答问题，并添加一些表情符号。{{message}}")
    fun chat(@V("message") message: String): String
}