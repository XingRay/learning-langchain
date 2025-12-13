package cn.nanosecond.learninglangchain.ai

import dev.langchain4j.model.openai.OpenAiChatModel
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/ai")
class AiController(
    private val openAiChatModel: OpenAiChatModel,
) {

    @GetMapping("/chat")
    fun chat(@RequestParam("message") message: String): String {
        return openAiChatModel.chat(message)
    }
}