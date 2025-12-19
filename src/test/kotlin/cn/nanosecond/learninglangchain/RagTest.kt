package cn.nanosecond.learninglangchain

import dev.langchain4j.community.model.dashscope.QwenTokenizer
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter
import dev.langchain4j.data.message.UserMessage
import dev.langchain4j.data.segment.TextSegment
import dev.langchain4j.model.embedding.onnx.HuggingFaceTokenizer
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class RagTest {

    private val docPath = "D:/softwares/MinerU/output/北科医疗电子手册/vlm/北科医疗电子手册.md"

    @Test
    fun testReadDocument() {
        val doc = FileSystemDocumentLoader.loadDocument(docPath)
        println(doc.text())
    }

    @Test
    fun testReadDocumentAndStore() {
        val document = FileSystemDocumentLoader.loadDocument(docPath)
        val embeddingStore: InMemoryEmbeddingStore<TextSegment> = InMemoryEmbeddingStore()

        EmbeddingStoreIngestor.ingest(document, embeddingStore)
        println(embeddingStore)
    }

    fun testDocumentSplitter() {
        val document = FileSystemDocumentLoader.loadDocument(docPath)
        val embeddingStore: InMemoryEmbeddingStore<TextSegment> = InMemoryEmbeddingStore()

        // 按token计算
        val documentSplitter = DocumentByParagraphSplitter(
            300,
            30,
            HuggingFaceTokenizer()
        )

        // 按字符计算
//        val documentSplitter2 = DocumentByParagraphSplitter(300, 30)
        EmbeddingStoreIngestor.builder()
            .embeddingStore(embeddingStore)
            .documentSplitter(documentSplitter)
            .build()
            .ingest(document)
    }

    @Test
    fun testDocumentSplitter2() {
        val text = "这是一个示例文本，用于测试 token 长度计算"
        val userMessage = UserMessage.userMessage(text)

        val tokenizer = HuggingFaceTokenizer()
        val count = tokenizer.estimateTokenCountInMessage(userMessage)
        println("token的长度: $count")
    }



    @Value("\${langchain4j.community.dashscope.chat-model.api-key}")
    lateinit var qwenApiKey: String

    @Value("\${langchain4j.community.dashscope.chat-model.model-name}")
    lateinit var qwenModelName: String

    @Test
    fun testDocumentSplitter3() {
        val text = "这是一个示例文本，用于测试 token 长度计算"
        val userMessage = UserMessage.userMessage(text)

        val tokenizer = QwenTokenizer(qwenApiKey, "qwen-max")
        val count = tokenizer.estimateTokenCountInMessage(userMessage)
        println("token的长度: $count")
    }
}