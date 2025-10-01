# Kotlin モダン機能サンプル

## 概要

Kotlin のモダンな機能を学習するためのサンプルコード集です。

## 内容

### 1. データクラス

- データクラスの定義
- 自動生成されるメソッド
- コピー機能

### 2. 拡張関数

- 既存クラスの拡張
- ユーティリティ関数の作成
- スコープ関数

### 3. 高階関数とラムダ

- 関数を引数として渡す
- ラムダ式の記法
- 関数型

### 4. コルーチン

- 非同期処理の基本
- 軽量スレッド
- 実用的な使用例

### 5. DSL 構築

- 型安全な DSL
- ビルダーパターン
- 実用的な DSL 例

### 6. その他のモダン機能

- シールドクラス
- インライン関数
- 委譲プロパティ

## 実行方法

```bash
kotlinc 01-data-classes.kt -include-runtime -d 01-data-classes.jar
java -jar 01-data-classes.jar

kotlinc 02-extension-functions.kt -include-runtime -d 02-extension-functions.jar
java -jar 02-extension-functions.jar
```

## 学習のポイント

- 関数型プログラミングの概念
- 簡潔で表現力豊かなコード
- 実用的なアプリケーションでの活用
