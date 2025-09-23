// Kotlin基本構文サンプル: 変数とデータ型

fun main() {
    println("=== Kotlin変数とデータ型のサンプル ===")
    
    // 1. valとvarの違い
    println("\n1. valとvarの違い")
    val immutableValue = "変更不可"  // 不変
    var mutableValue = "変更可能"    // 可変
    
    // immutableValue = "エラー"  // コンパイルエラー
    mutableValue = "変更されました"
    
    println("immutableValue: $immutableValue")
    println("mutableValue: $mutableValue")
    
    // 2. 型推論
    println("\n2. 型推論")
    val name = "Kotlin"           // String型
    val version = 1.9            // Double型
    val isModern = true          // Boolean型
    val year = 2023              // Int型
    
    println("name: $name (${name::class.simpleName})")
    println("version: $version (${version::class.simpleName})")
    println("isModern: $isModern (${isModern::class.simpleName})")
    println("year: $year (${year::class.simpleName})")
    
    // 3. 明示的な型指定
    println("\n3. 明示的な型指定")
    val explicitString: String = "明示的にString型"
    val explicitInt: Int = 42
    val explicitDouble: Double = 3.14
    val explicitBoolean: Boolean = false
    
    println("explicitString: $explicitString")
    println("explicitInt: $explicitInt")
    println("explicitDouble: $explicitDouble")
    println("explicitBoolean: $explicitBoolean")
    
    // 4. 数値型の変換
    println("\n4. 数値型の変換")
    val intValue = 100
    val longValue = intValue.toLong()
    val doubleValue = intValue.toDouble()
    val stringValue = intValue.toString()
    
    println("intValue: $intValue")
    println("longValue: $longValue")
    println("doubleValue: $doubleValue")
    println("stringValue: $stringValue")
    
    // 5. 文字列テンプレート
    println("\n5. 文字列テンプレート")
    val firstName = "Taro"
    val lastName = "Yamada"
    val age = 30
    
    val message = "こんにちは、${lastName}${firstName}さん。年齢は${age}歳ですね。"
    val simpleMessage = "こんにちは、${lastName}${firstName}さん。"
    
    println("message: $message")
    println("simpleMessage: $simpleMessage")
    
    // 6. 配列
    println("\n6. 配列")
    val numbers = arrayOf(1, 2, 3, 4, 5)
    val names = arrayOf("Alice", "Bob", "Charlie")
    
    println("numbers: ${numbers.contentToString()}")
    println("names: ${names.contentToString()}")
    println("numbers[0]: ${numbers[0]}")
    println("names[1]: ${names[1]}")
    
    // 7. リスト
    println("\n7. リスト")
    val mutableList = mutableListOf("apple", "banana", "orange")
    val immutableList = listOf("red", "green", "blue")
    
    mutableList.add("grape")
    // immutableList.add("yellow")  // エラー: 不変リスト
    
    println("mutableList: $mutableList")
    println("immutableList: $immutableList")
}
