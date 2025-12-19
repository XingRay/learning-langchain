package cn.nanosecond.learninglangchain.ai.assitant

import cn.nanosecond.learninglangchain.ai.bean.ChatMessages
import dev.langchain4j.data.message.ChatMessage
import dev.langchain4j.data.message.ChatMessageDeserializer
import dev.langchain4j.data.message.ChatMessageSerializer
import dev.langchain4j.store.memory.chat.ChatMemoryStore
import org.springframework.data.mongodb.core.MongoTemplate
import org.springframework.data.mongodb.core.query.Criteria
import org.springframework.data.mongodb.core.query.Query
import org.springframework.data.mongodb.core.query.Update
import java.util.*


class MongoChatMemoryStore(
    private val mongoTemplate: MongoTemplate,
) : ChatMemoryStore {

    override fun getMessages(memoryId: Any?): List<ChatMessage?> {
        val criteria = Criteria.where("memoryId").`is`(memoryId)
        val query = Query(criteria)
        val chatMessages = mongoTemplate.findOne(query, ChatMessages::class.java) ?: return LinkedList()
        return ChatMessageDeserializer.messagesFromJson(chatMessages.content)
    }

    override fun updateMessages(
        memoryId: Any,
        messages: List<ChatMessage>
    ) {
        val criteria = Criteria.where("memoryId").`is`(memoryId)
        val query = Query(criteria)
        val update = Update()
        update.set("content", ChatMessageSerializer.messagesToJson(messages))
        mongoTemplate.upsert(query, update, ChatMessages::class.java)
    }

    override fun deleteMessages(memoryId: Any) {
        val criteria = Criteria.where("memoryId").`is`(memoryId)
        val query = Query(criteria)
        mongoTemplate.remove(query, ChatMessages::class.java)
    }
}