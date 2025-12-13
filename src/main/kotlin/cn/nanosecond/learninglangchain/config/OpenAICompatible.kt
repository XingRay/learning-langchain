package cn.nanosecond.learninglangchain.config

data class OpenAICompatible(
    val apikey: String,
    val baseUrl: String,
    val modelName: String,
)