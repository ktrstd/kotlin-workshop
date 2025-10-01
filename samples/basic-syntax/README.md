# Kotlin 基本構文サンプル

## 概要

Kotlin の基本構文を学習するためのサンプルコード集です。

## 内容

### 1. 変数とデータ型

- `val`と`var`の違い
- 基本的なデータ型
- 型推論

### 2. 関数

- 関数の定義方法
- パラメータと戻り値
- デフォルト引数
- 名前付き引数

### 3. クラスとオブジェクト

- クラスの定義
- プロパティ
- コンストラクタ
- 継承

### 4. null 安全性

- 非 null 型と nullable 型
- 安全呼び出し演算子
- Elvis 演算子
- 非 null アサーション

### 5. コレクション

- List, Set, Map
- 不変コレクションと可変コレクション
- コレクション操作

## 実行方法

```bash
kotlinc 01-variables.kt -include-runtime -d 01-variables.jar
java -jar 01-variables.jar

kotlinc 02-functions.kt -include-runtime -d 02-functions.jar
java -jar 02-functions.jar

kotlinc 03-null-safety.kt -include-runtime -d 03-null-safety.jar
java -jar 03-null-safety.jar
```

## 学習のポイント

- Java との違いを意識する
- null 安全性の重要性を理解する
- 簡潔で読みやすいコードを書く
