package cn.nanosecond.learninglangchain.ai.web

import cn.nanosecond.learninglangchain.ai.assitant.XiaoZhiAgent
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/ai/agent/xiaozhi")
class ChatController(
    private val xiaoZhiAgent: XiaoZhiAgent
) {

    @PostMapping("/chat")
    fun chat(@RequestBody chatForm: ChatForm): String {
        return xiaoZhiAgent.chat(chatForm.memoryId, chatForm.message)
    }
}