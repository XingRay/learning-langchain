package cn.nanosecond.learninglangchain.ai.tools

import dev.langchain4j.agent.tool.P
import dev.langchain4j.agent.tool.Tool
import dev.langchain4j.agent.tool.ToolMemoryId
import org.springframework.stereotype.Component

@Component
class CalculatorTools {

    //    @Tool
    @Tool(name = "sum", value = ["将两个参数a和b相加并返回运算结果"])
    fun sum(
        @ToolMemoryId
        memoryId: Long,

        @P(value = "加数1", required = true)
        a: Double,

        @P(value = "加数2", required = true)
        b: Double
    ): Double {
        val result = a + b
        println("[$memoryId]sum( $a, $b) => $result")
        return result
    }

    @Tool
    fun squareRoot(
        @ToolMemoryId
        memoryId: Long,

        x: Double
    ): Double {
        val result = Math.sqrt(x)
        println("[$memoryId]squareRoot( $x ) => $result")
        return result
    }
}