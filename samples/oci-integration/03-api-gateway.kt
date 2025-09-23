// OCI Functions連携サンプル: API Gateway連携

import com.fnproject.fn.api.*
import com.fnproject.fn.runtime.ntv.NativeRuntime
import java.util.*

/**
 * API Gateway連携用のOCI Functions関数
 * RESTful APIのエンドポイントとして動作します
 */
class ApiGatewayFunction {
    
    /**
     * メインのAPIエンドポイント
     * HTTPメソッドとパスに基づいてルーティングを行います
     */
    @FnFunction
    fun handleApiRequest(input: FnInput): FnOutput {
        return try {
            val method = input.headers["method"] ?: "GET"
            val path = input.headers["path"] ?: "/"
            val requestBody = input.bodyAsString()
            
            println("APIリクエスト受信: $method $path")
            println("リクエストボディ: $requestBody")
            
            // ルーティング
            val response = when {
                path.startsWith("/users") -> handleUsersEndpoint(method, path, requestBody)
                path.startsWith("/products") -> handleProductsEndpoint(method, path, requestBody)
                path.startsWith("/orders") -> handleOrdersEndpoint(method, path, requestBody)
                path == "/health" -> handleHealthCheck()
                else -> handleNotFound(path)
            }
            
            response
            
        } catch (e: Exception) {
            println("APIエラー: ${e.message}")
            createErrorResponse("Internal Server Error", 500)
        }
    }
    
    /**
     * ユーザー関連のエンドポイント
     */
    private fun handleUsersEndpoint(method: String, path: String, requestBody: String): FnOutput {
        return when (method) {
            "GET" -> {
                if (path == "/users") {
                    getAllUsers()
                } else {
                    val userId = extractIdFromPath(path, "/users/")
                    getUserById(userId)
                }
            }
            "POST" -> createUser(requestBody)
            "PUT" -> {
                val userId = extractIdFromPath(path, "/users/")
                updateUser(userId, requestBody)
            }
            "DELETE" -> {
                val userId = extractIdFromPath(path, "/users/")
                deleteUser(userId)
            }
            else -> createErrorResponse("Method Not Allowed", 405)
        }
    }
    
    /**
     * 商品関連のエンドポイント
     */
    private fun handleProductsEndpoint(method: String, path: String, requestBody: String): FnOutput {
        return when (method) {
            "GET" -> {
                if (path == "/products") {
                    getAllProducts()
                } else {
                    val productId = extractIdFromPath(path, "/products/")
                    getProductById(productId)
                }
            }
            "POST" -> createProduct(requestBody)
            "PUT" -> {
                val productId = extractIdFromPath(path, "/products/")
                updateProduct(productId, requestBody)
            }
            "DELETE" -> {
                val productId = extractIdFromPath(path, "/products/")
                deleteProduct(productId)
            }
            else -> createErrorResponse("Method Not Allowed", 405)
        }
    }
    
    /**
     * 注文関連のエンドポイント
     */
    private fun handleOrdersEndpoint(method: String, path: String, requestBody: String): FnOutput {
        return when (method) {
            "GET" -> {
                if (path == "/orders") {
                    getAllOrders()
                } else {
                    val orderId = extractIdFromPath(path, "/orders/")
                    getOrderById(orderId)
                }
            }
            "POST" -> createOrder(requestBody)
            "PUT" -> {
                val orderId = extractIdFromPath(path, "/orders/")
                updateOrder(orderId, requestBody)
            }
            "DELETE" -> {
                val orderId = extractIdFromPath(path, "/orders/")
                deleteOrder(orderId)
            }
            else -> createErrorResponse("Method Not Allowed", 405)
        }
    }
    
    /**
     * ヘルスチェック
     */
    private fun handleHealthCheck(): FnOutput {
        val response = mapOf(
            "status" to "healthy",
            "timestamp" to System.currentTimeMillis(),
            "service" to "Kotlin API Gateway Function",
            "version" to "1.0.0"
        )
        
        return createSuccessResponse(response)
    }
    
    /**
     * 404 Not Found
     */
    private fun handleNotFound(path: String): FnOutput {
        val response = mapOf(
            "error" to "Not Found",
            "message" to "エンドポイントが見つかりません: $path",
            "timestamp" to System.currentTimeMillis()
        )
        
        return createErrorResponse(response, 404)
    }
    
    // ユーザー関連のメソッド
    private fun getAllUsers(): FnOutput {
        val users = listOf(
            mapOf("id" to "1", "name" to "Alice", "email" to "alice@example.com"),
            mapOf("id" to "2", "name" to "Bob", "email" to "bob@example.com"),
            mapOf("id" to "3", "name" to "Charlie", "email" to "charlie@example.com")
        )
        
        val response = mapOf(
            "users" to users,
            "total" to users.size,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun getUserById(userId: String): FnOutput {
        val user = mapOf(
            "id" to userId,
            "name" to "User $userId",
            "email" to "user$userId@example.com",
            "createdAt" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(user)
    }
    
    private fun createUser(requestBody: String): FnOutput {
        val response = mapOf(
            "message" to "ユーザーが作成されました",
            "userId" to UUID.randomUUID().toString(),
            "data" to requestBody,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun updateUser(userId: String, requestBody: String): FnOutput {
        val response = mapOf(
            "message" to "ユーザーが更新されました",
            "userId" to userId,
            "data" to requestBody,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun deleteUser(userId: String): FnOutput {
        val response = mapOf(
            "message" to "ユーザーが削除されました",
            "userId" to userId,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    // 商品関連のメソッド
    private fun getAllProducts(): FnOutput {
        val products = listOf(
            mapOf("id" to "1", "name" to "スマートフォン", "price" to 50000),
            mapOf("id" to "2", "name" to "ノートPC", "price" to 80000),
            mapOf("id" to "3", "name" to "タブレット", "price" to 30000)
        )
        
        val response = mapOf(
            "products" to products,
            "total" to products.size,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun getProductById(productId: String): FnOutput {
        val product = mapOf(
            "id" to productId,
            "name" to "Product $productId",
            "price" to (10000 + productId.toIntOrNull() ?: 0),
            "description" to "This is product $productId",
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(product)
    }
    
    private fun createProduct(requestBody: String): FnOutput {
        val response = mapOf(
            "message" to "商品が作成されました",
            "productId" to UUID.randomUUID().toString(),
            "data" to requestBody,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun updateProduct(productId: String, requestBody: String): FnOutput {
        val response = mapOf(
            "message" to "商品が更新されました",
            "productId" to productId,
            "data" to requestBody,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun deleteProduct(productId: String): FnOutput {
        val response = mapOf(
            "message" to "商品が削除されました",
            "productId" to productId,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    // 注文関連のメソッド
    private fun getAllOrders(): FnOutput {
        val orders = listOf(
            mapOf("id" to "1", "userId" to "1", "total" to 50000, "status" to "completed"),
            mapOf("id" to "2", "userId" to "2", "total" to 80000, "status" to "pending"),
            mapOf("id" to "3", "userId" to "3", "total" to 30000, "status" to "shipped")
        )
        
        val response = mapOf(
            "orders" to orders,
            "total" to orders.size,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun getOrderById(orderId: String): FnOutput {
        val order = mapOf(
            "id" to orderId,
            "userId" to "1",
            "total" to 50000,
            "status" to "completed",
            "items" to listOf(
                mapOf("productId" to "1", "quantity" to 1, "price" to 50000)
            ),
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(order)
    }
    
    private fun createOrder(requestBody: String): FnOutput {
        val response = mapOf(
            "message" to "注文が作成されました",
            "orderId" to UUID.randomUUID().toString(),
            "data" to requestBody,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun updateOrder(orderId: String, requestBody: String): FnOutput {
        val response = mapOf(
            "message" to "注文が更新されました",
            "orderId" to orderId,
            "data" to requestBody,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    private fun deleteOrder(orderId: String): FnOutput {
        val response = mapOf(
            "message" to "注文が削除されました",
            "orderId" to orderId,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createSuccessResponse(response)
    }
    
    // ユーティリティ関数
    private fun extractIdFromPath(path: String, prefix: String): String {
        return path.removePrefix(prefix)
    }
    
    private fun createSuccessResponse(data: Map<String, Any>): FnOutput {
        return FnOutput.builder()
            .withHeader("Content-Type", "application/json")
            .withHeader("Access-Control-Allow-Origin", "*")
            .withHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
            .withHeader("Access-Control-Allow-Headers", "Content-Type, Authorization")
            .withBody(data.toJson())
            .withStatusCode(200)
            .build()
    }
    
    private fun createErrorResponse(message: String, statusCode: Int): FnOutput {
        val response = mapOf(
            "error" to message,
            "timestamp" to System.currentTimeMillis()
        )
        
        return createErrorResponse(response, statusCode)
    }
    
    private fun createErrorResponse(data: Map<String, Any>, statusCode: Int): FnOutput {
        return FnOutput.builder()
            .withHeader("Content-Type", "application/json")
            .withHeader("Access-Control-Allow-Origin", "*")
            .withBody(data.toJson())
            .withStatusCode(statusCode)
            .build()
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
                is List<*> -> json.append("[${value.joinToString(",") { 
                    if (it is Map<*, *>) {
                        (it as Map<String, Any>).toJson()
                    } else {
                        "\"$it\""
                    }
                }}]")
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
 */
fun main(args: Array<String>) {
    val runtime = NativeRuntime()
    runtime.addFunction("handleApiRequest", ApiGatewayFunction::handleApiRequest)
    runtime.run()
}
