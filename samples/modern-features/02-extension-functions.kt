// Kotlinモダン機能サンプル: 拡張関数

fun main() {
    println("=== Kotlin拡張関数のサンプル ===")
    
    // 1. 基本的な拡張関数
    println("\n1. 基本的な拡張関数")
    val text = "Hello, World!"
    println("元の文字列: $text")
    println("逆順: ${text.reverse()}")
    println("単語数: ${text.wordCount()}")
    println("最初の文字: ${text.firstChar()}")
    println("最後の文字: ${text.lastChar()}")
    
    // 2. 数値の拡張関数
    println("\n2. 数値の拡張関数")
    val number = 42
    println("数値: $number")
    println("偶数か: ${number.isEven()}")
    println("奇数か: ${number.isOdd()}")
    println("2乗: ${number.squared()}")
    println("階乗: ${5.factorial()}") // 5の階乗を計算
    
    // 3. リストの拡張関数
    println("\n3. リストの拡張関数")
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 1, 2, 3) // 重複を含む
    println("数値リスト: $numbers")
    println("平均: ${numbers.average()}")
    println("中央値: ${numbers.median()}")
    println("重複除去: ${numbers.unique()}")
    println("チャンク分割: ${numbers.splitIntoChunks(3)}")
    
    // 4. 文字列の拡張関数
    println("\n4. 文字列の拡張関数")
    val email = "user@example.com"
    val phone = "090-1234-5678"
    val url = "https://www.example.com"
    
    println("メール: $email")
    println("有効なメール: ${email.isValidEmail()}")
    println("ドメイン: ${email.extractDomain()}")
    
    println("\n電話番号: $phone")
    println("有効な電話番号: ${phone.isValidPhone()}")
    println("数字のみ: ${phone.digitsOnly()}")
    
    println("\nURL: $url")
    println("有効なURL: ${url.isValidUrl()}")
    println("ドメイン: ${url.extractDomain()}")
    
    // 5. 日付の拡張関数
    println("\n5. 日付の拡張関数")
    val date = java.time.LocalDate.now()
    println("今日の日付: $date")
    println("曜日: ${date.dayOfWeekInJapanese()}")
    println("月末日: ${date.endOfMonth()}")
    println("月初日: ${date.startOfMonth()}")
    println("年齢計算: ${date.calculateAge(java.time.LocalDate.of(1990, 5, 15))}歳")
    
    // 6. コレクションの拡張関数
    println("\n6. コレクションの拡張関数")
    val fruits = listOf("apple", "banana", "orange", "grape", "kiwi")
    println("果物リスト: $fruits")
    println("長い名前の果物: ${fruits.filterLongNames(5)}")
    println("文字数でグループ化: ${fruits.groupByLength()}")
    println("ランダム選択: ${fruits.randomElement()}")
    
    // 7. 実用的な例: ファイル操作
    println("\n7. 実用的な例: ファイル操作")
    val filePath = "/path/to/file.txt"
    println("ファイルパス: $filePath")
    println("拡張子: ${filePath.extension()}")
    println("ファイル名: ${filePath.fileName()}")
    println("ディレクトリ: ${filePath.directory()}")
    
    // 8. スコープ関数との組み合わせ
    println("\n8. スコープ関数との組み合わせ")
    val result = "Hello, Kotlin!".let { text ->
        text.uppercase()
            .replace("!", "?")
            .addPrefix(">>> ")
            .addSuffix(" <<<")
    }
    println("スコープ関数の結果: $result")
    
    // 9. 拡張プロパティ
    println("\n9. 拡張プロパティ")
    val list = listOf(1, 2, 3, 4, 5)
    println("リスト: $list")
    println("中間値: ${list.middle}")
    println("範囲: ${list.range}")
    
    // 10. 実用的な例: データ変換
    println("\n10. 実用的な例: データ変換")
    val userData = "name:Alice,age:25,email:alice@example.com"
    val user = userData.toUser()
    println("ユーザーデータ: $userData")
    println("変換されたユーザー: $user")
}

// 文字列の拡張関数
fun String.reverse(): String = this.reversed()

fun String.wordCount(): Int = this.split(" ").size

fun String.firstChar(): Char = this.first()

fun String.lastChar(): Char = this.last()

fun String.isValidEmail(): Boolean {
    return this.contains("@") && this.contains(".")
}

fun String.extractDomain(): String {
    return if (this.contains("@")) {
        this.substringAfter("@")
    } else if (this.startsWith("http")) {
        this.substringAfter("://").substringBefore("/")
    } else {
        ""
    }
}

fun String.isValidPhone(): Boolean {
    return this.matches(Regex("\\d{3}-\\d{4}-\\d{4}"))
}

fun String.digitsOnly(): String = this.filter { it.isDigit() }

fun String.isValidUrl(): Boolean {
    return this.startsWith("http://") || this.startsWith("https://")
}

fun String.addPrefix(prefix: String): String = "$prefix$this"

fun String.addSuffix(suffix: String): String = "$this$suffix"

// 数値の拡張関数
fun Int.isEven(): Boolean = this % 2 == 0

fun Int.isOdd(): Boolean = this % 2 != 0

fun Int.squared(): Int = this * this

fun Int.factorial(): Long {
    return if (this <= 1) 1L else this * (this - 1).factorial()
}

// リストの拡張関数
fun List<Int>.average(): Double = this.sum().toDouble() / this.size

fun List<Int>.median(): Double {
    val sorted = this.sorted()
    return if (sorted.size % 2 == 0) {
        (sorted[sorted.size / 2 - 1] + sorted[sorted.size / 2]) / 2.0
    } else {
        sorted[sorted.size / 2].toDouble()
    }
}

fun List<Int>.unique(): List<Int> = this.distinct()

fun List<Int>.splitIntoChunks(size: Int): List<List<Int>> = this.chunked(size)

fun List<String>.filterLongNames(minLength: Int): List<String> = this.filter { it.length >= minLength }

fun List<String>.groupByLength(): Map<Int, List<String>> = this.groupBy { it.length }

fun List<String>.randomElement(): String = this.random()

// 日付の拡張関数
fun java.time.LocalDate.dayOfWeekInJapanese(): String {
    val days = mapOf(
        java.time.DayOfWeek.MONDAY to "月曜日",
        java.time.DayOfWeek.TUESDAY to "火曜日",
        java.time.DayOfWeek.WEDNESDAY to "水曜日",
        java.time.DayOfWeek.THURSDAY to "木曜日",
        java.time.DayOfWeek.FRIDAY to "金曜日",
        java.time.DayOfWeek.SATURDAY to "土曜日",
        java.time.DayOfWeek.SUNDAY to "日曜日"
    )
    return days[this.dayOfWeek] ?: "不明"
}

fun java.time.LocalDate.endOfMonth(): java.time.LocalDate = this.withDayOfMonth(this.lengthOfMonth())

fun java.time.LocalDate.startOfMonth(): java.time.LocalDate = this.withDayOfMonth(1)

fun java.time.LocalDate.calculateAge(birthDate: java.time.LocalDate): Int {
    return java.time.temporal.ChronoUnit.YEARS.between(birthDate, this).toInt()
}

// ファイルパスの拡張関数
fun String.extension(): String = this.substringAfterLast(".")

fun String.fileName(): String = this.substringAfterLast("/")

fun String.directory(): String = this.substringBeforeLast("/")

// 拡張プロパティ
val List<Int>.middle: Int
    get() = this[this.size / 2]

val List<Int>.range: Int
    get() = this.maxOrNull()!! - this.minOrNull()!!

// データ変換の拡張関数
fun String.toUser(): User {
    val pairs = this.split(",").map { it.trim() }
    var name = ""
    var age = 0
    var email = ""
    
    pairs.forEach { pair ->
        val (key, value) = pair.split(":")
        when (key) {
            "name" -> name = value
            "age" -> age = value.toIntOrNull() ?: 0
            "email" -> email = value
        }
    }
    
    return User(name, age, email)
}

// ユーザーデータクラス
data class User(
    val name: String,
    val age: Int,
    val email: String
)
