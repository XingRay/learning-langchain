package cn.nanosecond.learninglangchain.config

import dev.langchain4j.model.openai.OpenAiChatModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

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
}