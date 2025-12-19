package cn.nanosecond.learninglangchain.ai.config

import cn.nanosecond.learninglangchain.ai.assitant.ChatAssistant
import cn.nanosecond.learninglangchain.ai.assitant.MongoChatMemoryStore
import cn.nanosecond.learninglangchain.ai.assitant.SeparateChatAssistant
import cn.nanosecond.learninglangchain.ai.assitant.XiaoZhiAgent
import cn.nanosecond.learninglangchain.appointment.AppointmentTools
import dev.langchain4j.community.model.dashscope.QwenChatModel
import dev.langchain4j.memory.ChatMemory
import dev.langchain4j.memory.chat.ChatMemoryProvider
import dev.langchain4j.memory.chat.MessageWindowChatMemory
import dev.langchain4j.model.openai.OpenAiChatModel
import dev.langchain4j.service.AiServices
import dev.langchain4j.store.memory.chat.ChatMemoryStore
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.core.MongoTemplate

@Configuration
class AIConfiguration {

    @Bean
    fun getDeepSeekConfig(): DeepSeekConfig {
        return DeepSeekConfig()
    }

    @Bean
    fun getOpenAICompatible(deepSeekConfig: DeepSeekConfig): OpenAICompatible {
        return OpenAICompatible(
            deepSeekConfig.apiKey,
            deepSeekConfig.baseUrl,
            deepSeekConfig.modelName,
        )
    }

    @Bean
    fun openAiChatModel(openAICompatible: OpenAICompatible): OpenAiChatModel {
        return OpenAiChatModel.builder()
            .baseUrl(openAICompatible.baseUrl)
            .apiKey(openAICompatible.apikey)
            .modelName(openAICompatible.modelName)
            .logRequests(true)
            .logResponses(true)
            .build()
    }

    @Bean
    fun chatMemory(): ChatMemory {
        return MessageWindowChatMemory.withMaxMessages(10)
    }

    @Bean
    fun aiService(openAiChatModel: OpenAiChatModel, chatMemory: ChatMemory): ChatAssistant {
        return AiServices.builder(ChatAssistant::class.java)
            .chatLanguageModel(openAiChatModel)
            .chatMemory(chatMemory)
            .build()
    }

    @Bean
    fun chatMemoryStore(mongoTemplate: MongoTemplate): ChatMemoryStore {
        return MongoChatMemoryStore(mongoTemplate)
    }

    @Bean
    fun chatMemoryProvider(
        chatMemoryStore: ChatMemoryStore
    ): ChatMemoryProvider {
        return ChatMemoryProvider { memoryId ->
            return@ChatMemoryProvider MessageWindowChatMemory.builder()
                .id(memoryId)
                .chatMemoryStore(chatMemoryStore)
                .maxMessages(20)
                .build()
        }
    }

    @Bean
    fun separateChatAssistant(
        openAiChatModel: OpenAiChatModel,
        chatMemoryProvider: ChatMemoryProvider,
        appointmentTools: AppointmentTools
    ): SeparateChatAssistant {
        return AiServices.builder(SeparateChatAssistant::class.java)
            .chatLanguageModel(openAiChatModel)
            .chatMemoryProvider(chatMemoryProvider)
            .tools(appointmentTools)
            .build()
    }

    @Bean
    fun xiaozhiAgent(
        qwenChatModel: QwenChatModel,
        openAiChatModel: OpenAiChatModel,
        chatMemoryProvider: ChatMemoryProvider,
        appointmentTools: AppointmentTools
    ): XiaoZhiAgent {
        return AiServices.builder(XiaoZhiAgent::class.java)
            .chatLanguageModel(openAiChatModel)
            .chatMemoryProvider(chatMemoryProvider)
            .tools(appointmentTools)
            .build()
    }
}