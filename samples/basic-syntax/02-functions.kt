// Kotlin基本構文サンプル: 関数

fun main() {
    println("=== Kotlin関数のサンプル ===")
    
    // 1. 基本的な関数
    println("\n1. 基本的な関数")
    greet("Kotlin")
    val result = add(5, 3)
    println("5 + 3 = $result")
    
    // 2. デフォルト引数
    println("\n2. デフォルト引数")
    greetWithDefault()  // デフォルト値を使用
    greetWithDefault("Java")  // 引数を指定
    
    // 3. 名前付き引数
    println("\n3. 名前付き引数")
    createUser(name = "Alice", age = 25, email = "alice@example.com")
    createUser(age = 30, name = "Bob", email = "bob@example.com")  // 順序を変更可能
    
    // 4. 可変長引数
    println("\n4. 可変長引数")
    val sum1 = sumNumbers(1, 2, 3, 4, 5)
    val sum2 = sumNumbers(10, 20)
    println("sum1: $sum1")
    println("sum2: $sum2")
    
    // 5. 単一式関数
    println("\n5. 単一式関数")
    val square1 = square(5)
    val square2 = square(3)
    println("5の2乗: $square1")
    println("3の2乗: $square2")
    
    // 6. 拡張関数
    println("\n6. 拡張関数")
    val text = "Hello, World!"
    println("元の文字列: $text")
    println("逆順: ${text.reverse()}")
    println("単語数: ${text.wordCount()}")
    
    // 7. 高階関数
    println("\n7. 高階関数")
    val numbers = listOf(1, 2, 3, 4, 5)
    val doubled = numbers.map { it * 2 }
    val evenNumbers = numbers.filter { it % 2 == 0 }
    val sum = numbers.reduce { acc, num -> acc + num }
    
    println("元の数値: $numbers")
    println("2倍: $doubled")
    println("偶数: $evenNumbers")
    println("合計: $sum")
    
    // 8. ラムダ式
    println("\n8. ラムダ式")
    val multiply = { x: Int, y: Int -> x * y }
    val result2 = multiply(4, 5)
    println("4 × 5 = $result2")
    
    // 9. 関数型
    println("\n9. 関数型")
    val operation: (Int, Int) -> Int = { a, b -> a + b }
    val result3 = operation(10, 20)
    println("10 + 20 = $result3")
    
    // 10. 関数のオーバーロード
    println("\n10. 関数のオーバーロード")
    println("文字列の長さ: ${getLength("Hello")}")
    println("リストの長さ: ${getLength(listOf(1, 2, 3, 4, 5))}")
    println("配列の長さ: ${getLength(arrayOf("a", "b", "c"))}")
}

// 基本的な関数
fun greet(name: String) {
    println("こんにちは、${name}さん！")
}

fun add(a: Int, b: Int): Int {
    return a + b
}

// デフォルト引数
fun greetWithDefault(name: String = "World") {
    println("こんにちは、${name}さん！")
}

// 名前付き引数
fun createUser(name: String, age: Int, email: String) {
    println("ユーザー作成: 名前=$name, 年齢=$age, メール=$email")
}

// 可変長引数
fun sumNumbers(vararg numbers: Int): Int {
    return numbers.sum()
}

// 単一式関数
fun square(x: Int): Int = x * x

// 拡張関数
fun String.reverse(): String {
    return this.reversed()
}

fun String.wordCount(): Int {
    return this.split(" ").size
}

// 高階関数
fun <T> List<T>.customMap(transform: (T) -> T): List<T> {
    val result = mutableListOf<T>()
    for (item in this) {
        result.add(transform(item))
    }
    return result
}

// 関数のオーバーロード
fun getLength(str: String): Int = str.length
fun getLength(list: List<*>): Int = list.size
fun getLength(array: Array<*>): Int = array.size
