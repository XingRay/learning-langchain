package cn.nanosecond.learninglangchain.ai.config

import org.springframework.beans.factory.annotation.Value


class DeepSeekConfig {

    @Value("\${ai.deepseek.api-key}")
    lateinit var apiKey: String

    @Value("\${ai.deepseek.base-url}")
    lateinit var baseUrl: String

    @Value("\${ai.deepseek.model-name}")
    lateinit var modelName: String
}