// Kotlin基本構文サンプル: null安全性

fun main() {
    println("=== Kotlin null安全性のサンプル ===")
    
    // 1. 非null型とnullable型
    println("\n1. 非null型とnullable型")
    val nonNullString: String = "これはnullにはなりません"
    val nullableString: String? = "これはnullになる可能性があります"
    val nullString: String? = null
    
    println("nonNullString: $nonNullString")
    println("nullableString: $nullableString")
    println("nullString: $nullString")
    
    // 2. 安全呼び出し演算子 (?.)
    println("\n2. 安全呼び出し演算子 (?.)")
    val text1: String? = "Hello, World!"
    val text2: String? = null
    
    val length1 = text1?.length
    val length2 = text2?.length
    
    println("text1の長さ: $length1")
    println("text2の長さ: $length2")
    
    // 3. Elvis演算子 (?:)
    println("\n3. Elvis演算子 (?:)")
    val name1: String? = "Alice"
    val name2: String? = null
    
    val displayName1 = name1 ?: "Unknown"
    val displayName2 = name2 ?: "Unknown"
    
    println("displayName1: $displayName1")
    println("displayName2: $displayName2")
    
    // 4. 非nullアサーション演算子 (!!)
    println("\n4. 非nullアサーション演算子 (!!)")
    val definitelyNotNull: String? = "これは確実にnullではありません"
    val length = definitelyNotNull!!.length  // 危険！nullの場合は例外が発生
    
    println("definitelyNotNullの長さ: $length")
    
    // 5. 安全キャスト (as?)
    println("\n5. 安全キャスト (as?)")
    val obj1: Any = "Hello"
    val obj2: Any = 42
    val obj3: Any? = null
    
    val str1 = obj1 as? String
    val str2 = obj2 as? String
    val str3 = obj3 as? String
    
    println("obj1 as? String: $str1")
    println("obj2 as? String: $str2")
    println("obj3 as? String: $str3")
    
    // 6. let関数
    println("\n6. let関数")
    val nullableValue: String? = "Kotlin"
    val result = nullableValue?.let { value ->
        "値は: $value, 長さは: ${value.length}"
    }
    println("let関数の結果: $result")
    
    val nullValue: String? = null
    val nullResult = nullValue?.let { value ->
        "値は: $value"
    }
    println("nullValueのlet関数の結果: $nullResult")
    
    // 7. 実用的な例: ユーザー情報の処理
    println("\n7. 実用的な例: ユーザー情報の処理")
    val user1 = User("Alice", "alice@example.com", 25)
    val user2 = User("Bob", null, 30)
    val user3 = User("Charlie", "charlie@example.com", null)
    
    processUser(user1)
    processUser(user2)
    processUser(user3)
    
    // 8. コレクションでのnull安全性
    println("\n8. コレクションでのnull安全性")
    val list = listOf("apple", null, "banana", null, "orange")
    val nonNullList = list.filterNotNull()
    val lengths = list.mapNotNull { it?.length }
    
    println("元のリスト: $list")
    println("nullを除去したリスト: $nonNullList")
    println("長さのリスト: $lengths")
    
    // 9. エラーハンドリング
    println("\n9. エラーハンドリング")
    val result1 = safeDivide(10, 2)
    val result2 = safeDivide(10, 0)
    val result3 = safeDivide(10, null)
    
    println("10 / 2 = $result1")
    println("10 / 0 = $result2")
    println("10 / null = $result3")
}

// データクラス
data class User(
    val name: String,
    val email: String?,
    val age: Int?
)

// ユーザー情報の処理
fun processUser(user: User) {
    println("\n--- ユーザー情報処理 ---")
    println("名前: ${user.name}")
    
    // メールアドレスの処理
    user.email?.let { email ->
        println("メール: $email")
        if (email.contains("@")) {
            println("有効なメールアドレスです")
        } else {
            println("無効なメールアドレスです")
        }
    } ?: println("メールアドレスが設定されていません")
    
    // 年齢の処理
    user.age?.let { age ->
        println("年齢: ${age}歳")
        when {
            age < 18 -> println("未成年です")
            age >= 18 && age < 65 -> println("成人です")
            else -> println("高齢者です")
        }
    } ?: println("年齢が設定されていません")
}

// 安全な除算
fun safeDivide(a: Int, b: Int?): String {
    return b?.let { divisor ->
        if (divisor != 0) {
            "結果: ${a / divisor}"
        } else {
            "エラー: ゼロ除算"
        }
    } ?: "エラー: 除数がnull"
}
