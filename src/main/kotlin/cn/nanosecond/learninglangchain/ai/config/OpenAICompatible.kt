package cn.nanosecond.learninglangchain.ai.config

data class OpenAICompatible(
    val apikey: String,
    val baseUrl: String,
    val modelName: String,
)