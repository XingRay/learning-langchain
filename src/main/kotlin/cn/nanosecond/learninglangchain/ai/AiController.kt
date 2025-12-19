package cn.nanosecond.learninglangchain.ai

import cn.nanosecond.learninglangchain.ai.assitant.ChatAssistant
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/ai")
class AiController(
    private val chatAssistant: ChatAssistant,
) {

    @GetMapping("/chat")
    fun chat(@RequestParam("message") message: String): String {
        return chatAssistant.chat(message)
    }
}