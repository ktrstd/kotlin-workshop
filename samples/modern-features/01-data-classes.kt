// Kotlinモダン機能サンプル: データクラス

fun main() {
    println("=== Kotlinデータクラスのサンプル ===")
    
    // 1. 基本的なデータクラス
    println("\n1. 基本的なデータクラス")
    val person1 = Person("Alice", 25, "alice@example.com")
    val person2 = Person("Bob", 30, "bob@example.com")
    
    println("person1: $person1")
    println("person2: $person2")
    
    // 2. 自動生成されるメソッド
    println("\n2. 自動生成されるメソッド")
    
    // toString()
    println("toString(): $person1")
    
    // equals()
    val person3 = Person("Alice", 25, "alice@example.com")
    println("person1 == person3: ${person1 == person3}")
    println("person1 == person2: ${person1 == person2}")
    
    // hashCode()
    println("person1.hashCode(): ${person1.hashCode()}")
    println("person3.hashCode(): ${person3.hashCode()}")
    
    // 3. コピー機能
    println("\n3. コピー機能")
    val person4 = person1.copy()
    val person5 = person1.copy(name = "Charlie")
    val person6 = person1.copy(age = 26, email = "charlie@example.com")
    
    println("person1: $person1")
    println("person4 (コピー): $person4")
    println("person5 (名前変更): $person5")
    println("person6 (年齢とメール変更): $person6")
    
    // 4. 分解宣言 (Destructuring)
    println("\n4. 分解宣言 (Destructuring)")
    val (name, age, email) = person1
    println("分解: 名前=$name, 年齢=$age, メール=$email")
    
    // 一部のみ分解
    val (nameOnly, _, _) = person1
    println("名前のみ: $nameOnly")
    
    // 5. 実用的な例: 商品管理
    println("\n5. 実用的な例: 商品管理")
    val product1 = Product("スマートフォン", 50000, "Electronics")
    val product2 = Product("ノートPC", 80000, "Electronics")
    val product3 = Product("コーヒー", 300, "Food")
    
    val products = listOf(product1, product2, product3)
    
    // 商品の表示
    products.forEach { product ->
        println("商品: ${product.name}, 価格: ¥${product.price}, カテゴリ: ${product.category}")
    }
    
    // 価格でフィルタリング
    val expensiveProducts = products.filter { it.price > 10000 }
    println("\n高価な商品: $expensiveProducts")
    
    // 6. ネストしたデータクラス
    println("\n6. ネストしたデータクラス")
    val address = Address("東京都", "渋谷区", "123-4567")
    val customer = Customer("田中太郎", address, listOf(product1, product3))
    
    println("顧客情報: $customer")
    println("住所: ${customer.address}")
    println("購入商品数: ${customer.purchasedProducts.size}")
    
    // 7. データクラスの比較
    println("\n7. データクラスの比較")
    val order1 = Order("ORD-001", customer, 50300)
    val order2 = Order("ORD-001", customer, 50300)
    val order3 = Order("ORD-002", customer, 50300)
    
    println("order1 == order2: ${order1 == order2}")
    println("order1 == order3: ${order1 == order3}")
    
    // 8. データクラスの拡張
    println("\n8. データクラスの拡張")
    val extendedPerson = person1.copy().apply {
        println("拡張処理: $name の情報を更新中...")
    }
    
    // 9. 実用的な例: 設定管理
    println("\n9. 実用的な例: 設定管理")
    val defaultConfig = AppConfig("localhost", 8080, false, "dev")
    val productionConfig = defaultConfig.copy(
        host = "api.example.com",
        port = 443,
        debug = false,
        environment = "production"
    )
    
    println("デフォルト設定: $defaultConfig")
    println("本番設定: $productionConfig")
    
    // 10. データクラスの制限事項
    println("\n10. データクラスの制限事項")
    val simpleData = SimpleData("test")
    println("シンプルなデータ: $simpleData")
    
    // データクラスは継承できない
    // class ExtendedData : SimpleData("extended") // エラー
}

// 基本的なデータクラス
data class Person(
    val name: String,
    val age: Int,
    val email: String
)

// 商品データクラス
data class Product(
    val name: String,
    val price: Int,
    val category: String
)

// 住所データクラス
data class Address(
    val prefecture: String,
    val city: String,
    val postalCode: String
)

// 顧客データクラス
data class Customer(
    val name: String,
    val address: Address,
    val purchasedProducts: List<Product>
)

// 注文データクラス
data class Order(
    val orderId: String,
    val customer: Customer,
    val totalAmount: Int
)

// アプリケーション設定データクラス
data class AppConfig(
    val host: String,
    val port: Int,
    val debug: Boolean,
    val environment: String
)

// シンプルなデータクラス
data class SimpleData(val value: String)
