package cn.nanosecond.learninglangchain.ai.bean

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("chat_messages")
data class ChatMessages(
    @Id
    val messageId: ObjectId? = null,
    val content: String? = null,
)