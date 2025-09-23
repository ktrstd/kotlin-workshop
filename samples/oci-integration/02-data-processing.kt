// OCI Functions連携サンプル: データ処理関数

import com.fnproject.fn.api.*
import com.fnproject.fn.runtime.ntv.NativeRuntime
import java.util.*

/**
 * データ処理用のOCI Functions関数
 * ユーザーデータの処理、検証、変換を行います
 */
class DataProcessingFunction {
    
    /**
     * ユーザーデータ処理のメイン関数
     */
    @FnFunction
    fun processUserData(input: FnInput): FnOutput {
        return try {
            val requestBody = input.bodyAsString()
            val headers = input.headers
            
            println("ユーザーデータ処理開始: $requestBody")
            
            // リクエストデータの解析
            val userData = parseUserData(requestBody)
            
            // データの検証
            val validationResult = validateUserData(userData)
            
            if (!validationResult.isValid) {
                return createValidationErrorResponse(validationResult.errors)
            }
            
            // データの処理
            val processedData = processData(userData)
            
            // レスポンスの作成
            val response = createSuccessResponse(processedData)
            
            FnOutput.builder()
                .withHeader("Content-Type", "application/json")
                .withBody(response)
                .build()
                
        } catch (e: Exception) {
            println("データ処理エラー: ${e.message}")
            createErrorResponse(e.message ?: "データ処理中にエラーが発生しました")
        }
    }
    
    /**
     * ユーザーデータの解析
     */
    private fun parseUserData(requestBody: String): UserData {
        // 簡易的なJSON解析（実際の実装では適切なJSONライブラリを使用）
        val data = mutableMapOf<String, String>()
        
        // 基本的なJSON解析
        val cleanJson = requestBody.replace("{", "").replace("}", "").replace("\"", "")
        val pairs = cleanJson.split(",")
        
        pairs.forEach { pair ->
            val keyValue = pair.split(":")
            if (keyValue.size == 2) {
                data[keyValue[0].trim()] = keyValue[1].trim()
            }
        }
        
        return UserData(
            name = data["name"] ?: "",
            email = data["email"] ?: "",
            age = data["age"]?.toIntOrNull() ?: 0,
            phone = data["phone"] ?: "",
            address = data["address"] ?: ""
        )
    }
    
    /**
     * ユーザーデータの検証
     */
    private fun validateUserData(userData: UserData): ValidationResult {
        val errors = mutableListOf<String>()
        
        // 名前の検証
        if (userData.name.isBlank()) {
            errors.add("名前は必須です")
        } else if (userData.name.length < 2) {
            errors.add("名前は2文字以上である必要があります")
        }
        
        // メールアドレスの検証
        if (userData.email.isBlank()) {
            errors.add("メールアドレスは必須です")
        } else if (!isValidEmail(userData.email)) {
            errors.add("有効なメールアドレスを入力してください")
        }
        
        // 年齢の検証
        if (userData.age <= 0) {
            errors.add("年齢は正の数である必要があります")
        } else if (userData.age > 150) {
            errors.add("年齢は150歳以下である必要があります")
        }
        
        // 電話番号の検証
        if (userData.phone.isNotBlank() && !isValidPhone(userData.phone)) {
            errors.add("有効な電話番号を入力してください")
        }
        
        return ValidationResult(errors.isEmpty(), errors)
    }
    
    /**
     * データの処理
     */
    private fun processData(userData: UserData): ProcessedUserData {
        val timestamp = System.currentTimeMillis()
        val userId = generateUserId(userData.name, userData.email)
        
        // データの正規化
        val normalizedName = userData.name.trim().replace("\\s+".toRegex(), " ")
        val normalizedEmail = userData.email.lowercase().trim()
        val normalizedPhone = userData.phone.replace("-", "").replace(" ", "")
        
        // 追加情報の生成
        val ageGroup = determineAgeGroup(userData.age)
        val emailDomain = extractEmailDomain(userData.email)
        
        return ProcessedUserData(
            userId = userId,
            name = normalizedName,
            email = normalizedEmail,
            age = userData.age,
            phone = normalizedPhone,
            address = userData.address,
            ageGroup = ageGroup,
            emailDomain = emailDomain,
            processedAt = timestamp,
            status = "active"
        )
    }
    
    /**
     * 成功レスポンスの作成
     */
    private fun createSuccessResponse(processedData: ProcessedUserData): FnOutput {
        val response = mapOf(
            "status" to "success",
            "message" to "ユーザーデータが正常に処理されました",
            "data" to mapOf(
                "userId" to processedData.userId,
                "name" to processedData.name,
                "email" to processedData.email,
                "age" to processedData.age,
                "phone" to processedData.phone,
                "address" to processedData.address,
                "ageGroup" to processedData.ageGroup,
                "emailDomain" to processedData.emailDomain,
                "processedAt" to processedData.processedAt,
                "status" to processedData.status
            ),
            "metadata" to mapOf(
                "functionName" to "DataProcessingFunction",
                "version" to "1.0.0",
                "processingTime" to System.currentTimeMillis()
            )
        )
        
        return FnOutput.builder()
            .withHeader("Content-Type", "application/json")
            .withBody(response.toJson())
            .build()
    }
    
    /**
     * 検証エラーレスポンスの作成
     */
    private fun createValidationErrorResponse(errors: List<String>): FnOutput {
        val response = mapOf(
            "status" to "validation_error",
            "message" to "データの検証に失敗しました",
            "errors" to errors,
            "metadata" to mapOf(
                "functionName" to "DataProcessingFunction",
                "version" to "1.0.0",
                "timestamp" to System.currentTimeMillis()
            )
        )
        
        return FnOutput.builder()
            .withHeader("Content-Type", "application/json")
            .withBody(response.toJson())
            .withStatusCode(400)
            .build()
    }
    
    /**
     * エラーレスポンスの作成
     */
    private fun createErrorResponse(errorMessage: String): FnOutput {
        val response = mapOf(
            "status" to "error",
            "message" to errorMessage,
            "timestamp" to System.currentTimeMillis()
        )
        
        return FnOutput.builder()
            .withHeader("Content-Type", "application/json")
            .withBody(response.toJson())
            .withStatusCode(500)
            .build()
    }
    
    // ユーティリティ関数
    private fun isValidEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".") && email.length > 5
    }
    
    private fun isValidPhone(phone: String): Boolean {
        val cleanPhone = phone.replace("-", "").replace(" ", "")
        return cleanPhone.matches(Regex("\\d{10,11}"))
    }
    
    private fun generateUserId(name: String, email: String): String {
        val hash = (name + email).hashCode().toString().replace("-", "")
        return "user_${hash.take(8)}"
    }
    
    private fun determineAgeGroup(age: Int): String {
        return when (age) {
            in 0..12 -> "child"
            in 13..19 -> "teenager"
            in 20..39 -> "young_adult"
            in 40..59 -> "middle_aged"
            else -> "senior"
        }
    }
    
    private fun extractEmailDomain(email: String): String {
        return if (email.contains("@")) {
            email.substringAfter("@")
        } else {
            ""
        }
    }
    
    // 拡張関数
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

// データクラス
data class UserData(
    val name: String,
    val email: String,
    val age: Int,
    val phone: String,
    val address: String
)

data class ProcessedUserData(
    val userId: String,
    val name: String,
    val email: String,
    val age: Int,
    val phone: String,
    val address: String,
    val ageGroup: String,
    val emailDomain: String,
    val processedAt: Long,
    val status: String
)

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)

/**
 * 関数のエントリーポイント
 */
fun main(args: Array<String>) {
    val runtime = NativeRuntime()
    runtime.addFunction("processUserData", DataProcessingFunction::processUserData)
    runtime.run()
}
