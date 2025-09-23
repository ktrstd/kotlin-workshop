// OCI Functions連携サンプル: 基本的な関数

import com.fnproject.fn.api.*
import com.fnproject.fn.runtime.ntv.NativeRuntime
import java.util.*

/**
 * OCI Functions用の基本的なKotlin関数
 * この関数はHTTPリクエストを受け取り、JSONレスポンスを返します
 */
class BasicFunction {
    
    /**
     * メインの関数エントリーポイント
     * @param input HTTPリクエストの入力
     * @return HTTPレスポンス
     */
    @FnFunction
    fun handleRequest(input: FnInput): FnOutput {
        return try {
            // リクエストの解析
            val requestBody = input.bodyAsString()
            val headers = input.headers
            
            println("受信したリクエスト:")
            println("Body: $requestBody")
            println("Headers: $headers")
            
            // レスポンスの作成
            val response = createResponse(requestBody, headers)
            
            // 成功レスポンス
            FnOutput.builder()
                .withHeader("Content-Type", "application/json")
                .withBody(response)
                .build()
                
        } catch (e: Exception) {
            println("エラーが発生しました: ${e.message}")
            
            // エラーレスポンス
            val errorResponse = createErrorResponse(e.message ?: "Unknown error")
            
            FnOutput.builder()
                .withHeader("Content-Type", "application/json")
                .withBody(errorResponse)
                .withStatusCode(500)
                .build()
        }
    }
    
    /**
     * レスポンスの作成
     */
    private fun createResponse(requestBody: String, headers: Map<String, String>): String {
        val timestamp = System.currentTimeMillis()
        val requestId = UUID.randomUUID().toString()
        
        val response = mapOf(
            "status" to "success",
            "message" to "リクエストが正常に処理されました",
            "timestamp" to timestamp,
            "requestId" to requestId,
            "receivedData" to requestBody,
            "headers" to headers,
            "functionInfo" to mapOf(
                "name" to "BasicFunction",
                "version" to "1.0.0",
                "runtime" to "Kotlin",
                "platform" to "OCI Functions"
            )
        )
        
        return response.toJson()
    }
    
    /**
     * エラーレスポンスの作成
     */
    private fun createErrorResponse(errorMessage: String): String {
        val timestamp = System.currentTimeMillis()
        val requestId = UUID.randomUUID().toString()
        
        val errorResponse = mapOf(
            "status" to "error",
            "message" to errorMessage,
            "timestamp" to timestamp,
            "requestId" to requestId,
            "functionInfo" to mapOf(
                "name" to "BasicFunction",
                "version" to "1.0.0",
                "runtime" to "Kotlin",
                "platform" to "OCI Functions"
            )
        )
        
        return errorResponse.toJson()
    }
    
    /**
     * MapをJSON文字列に変換（簡易実装）
     */
    private fun Map<String, Any>.toJson(): String {
        val json = StringBuilder()
        json.append("{")
        
        val entries = this.entries.toList()
        entries.forEachIndexed { index, entry ->
            json.append("\"${entry.key}\":")
            
            when (val value = entry.value) {
                is String -> json.append("\"$value\"")
                is Number -> json.append(value)
                is Boolean -> json.append(value)
                is Map<*, *> -> json.append((value as Map<String, Any>).toJson())
                is List<*> -> json.append("[${value.joinToString(",") { "\"$it\"" }}]")
                else -> json.append("\"$value\"")
            }
            
            if (index < entries.size - 1) {
                json.append(",")
            }
        }
        
        json.append("}")
        return json.toString()
    }
}

/**
 * 関数のエントリーポイント
 * OCI Functionsランタイムから呼び出されます
 */
fun main(args: Array<String>) {
    val runtime = NativeRuntime()
    runtime.addFunction("handleRequest", BasicFunction::handleRequest)
    runtime.run()
}
