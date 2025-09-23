# OCI Functions 連携サンプル

## 概要

Oracle Cloud Infrastructure (OCI) Functions と Kotlin を連携させるサンプルコード集です。

## サンプル一覧

### 1. 基本的な関数 (`01-basic-function.kt`)

- OCI Functions の基本的な実装
- HTTP リクエストの受信とレスポンス
- エラーハンドリング
- ログ出力

### 2. データ処理関数 (`02-data-processing.kt`)

- ユーザーデータの処理
- データの検証と変換
- エラーレスポンスの生成
- 実用的なデータ処理例

### 3. API Gateway 連携 (`03-api-gateway.kt`)

- RESTful API の実装
- HTTP メソッドのルーティング
- CRUD 操作の実装
- CORS 対応

## セットアップ手順

### 1. 前提条件

- OCI アカウント
- OCI CLI のインストール
- Docker（ローカルテスト用）
- Java 11 以上

### 2. OCI CLI の設定

```bash
# OCI CLIの設定
oci setup config

# 設定の確認
oci iam user get --user-id <USER_ID>
```

### 3. 関数のデプロイ

```bash
# 関数のデプロイ
fn deploy --app myapp

# 関数の実行
fn invoke myapp myfunction
```

### 4. ローカルテスト

```bash
# ローカルでの実行
fn run

# テスト用のリクエスト送信
curl -X POST http://localhost:8080/invoke/myapp/myfunction \
  -H "Content-Type: application/json" \
  -d '{"name": "Alice", "age": 25}'
```

## 実装のポイント

### 1. エラーハンドリング

- 適切な HTTP ステータスコードの設定
- エラーメッセージの統一
- ログ出力の実装

### 2. データ処理

- 入力データの検証
- データの正規化
- レスポンス形式の統一

### 3. パフォーマンス

- 効率的なデータ処理
- メモリ使用量の最適化
- レスポンス時間の短縮

## トラブルシューティング

### よくある問題

1. **関数のデプロイエラー**

   - OCI CLI の設定を確認
   - 権限の確認
   - ネットワーク接続の確認

2. **実行時エラー**

   - ログの確認
   - 入力データの形式確認
   - 依存関係の確認

3. **パフォーマンス問題**
   - メモリ使用量の監視
   - 実行時間の測定
   - 最適化の実施

## 参考資料

- [OCI Functions Documentation](https://docs.oracle.com/en-us/iaas/Content/Functions/Concepts/functionsoverview.htm)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Fn Project Documentation](https://fnproject.io/)
