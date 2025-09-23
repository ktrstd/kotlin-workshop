# OCI Functions デプロイメントガイド

## 概要

Kotlin で作成した OCI Functions のデプロイメント手順を説明します。

## 前提条件

### 1. 必要なツール

- OCI CLI (Oracle Cloud Infrastructure Command Line Interface)
- Docker
- Java 11 以上
- Gradle 8.0 以上

### 2. OCI アカウントの準備

- OCI アカウントの作成
- 適切な権限の設定
- リソースの作成

## セットアップ手順

### 1. OCI CLI のインストール

```bash
# macOS
brew install oci-cli

# Linux
bash -c "$(curl -L https://raw.githubusercontent.com/oracle/oci-cli/master/scripts/install/install.sh)"

# Windows
# 公式サイトからインストーラーをダウンロード
```

### 2. OCI CLI の設定

```bash
# 設定の開始
oci setup config

# 設定ファイルの場所
~/.oci/config

# 設定の確認
oci iam user get --user-id <USER_ID>
```

### 3. 必要なリソースの作成

#### 3.1 コンパートメントの作成

```bash
# コンパートメントの作成
oci iam compartment create \
  --compartment-id <ROOT_COMPARTMENT_ID> \
  --name "KotlinFunctions" \
  --description "Kotlin Functions用のコンパートメント"
```

#### 3.2 VCN の作成

```bash
# VCNの作成
oci network vcn create \
  --compartment-id <COMPARTMENT_ID> \
  --cidr-block "10.0.0.0/16" \
  --display-name "KotlinFunctionsVCN"
```

#### 3.3 サブネットの作成

```bash
# サブネットの作成
oci network subnet create \
  --compartment-id <COMPARTMENT_ID> \
  --vcn-id <VCN_ID> \
  --cidr-block "10.0.1.0/24" \
  --display-name "KotlinFunctionsSubnet"
```

#### 3.4 アプリケーションの作成

```bash
# アプリケーションの作成
oci fn application create \
  --compartment-id <COMPARTMENT_ID> \
  --display-name "KotlinFunctionsApp" \
  --subnet-ids '["<SUBNET_ID>"]'
```

## 関数のデプロイメント

### 1. プロジェクトの準備

```bash
# プロジェクトディレクトリの作成
mkdir kotlin-functions
cd kotlin-functions

# 初期化
fn init --runtime java kotlin-function
```

### 2. 関数の実装

```kotlin
// src/main/java/com/example/Function.java
package com.example;

import com.fnproject.fn.api.*;
import com.fnproject.fn.runtime.ntv.NativeRuntime;

public class Function {
    @FnFunction
    public FnOutput handleRequest(FnInput input) {
        String requestBody = input.bodyAsString();

        // 処理の実装
        String response = "{\"message\": \"Hello from Kotlin Function!\", \"input\": \"" + requestBody + "\"}";

        return FnOutput.builder()
            .withHeader("Content-Type", "application/json")
            .withBody(response)
            .build();
    }
}
```

### 3. ビルドとデプロイ

```bash
# ビルド
fn build

# デプロイ
fn deploy --app <APP_NAME>

# 関数の実行
fn invoke <APP_NAME> <FUNCTION_NAME>
```

## テストとデバッグ

### 1. ローカルテスト

```bash
# ローカルでの実行
fn run

# テスト用のリクエスト
curl -X POST http://localhost:8080/invoke/<APP_NAME>/<FUNCTION_NAME> \
  -H "Content-Type: application/json" \
  -d '{"test": "data"}'
```

### 2. ログの確認

```bash
# 関数のログを確認
fn logs <APP_NAME> <FUNCTION_NAME>

# リアルタイムログ
fn logs <APP_NAME> <FUNCTION_NAME> --follow
```

### 3. メトリクスの確認

```bash
# 関数のメトリクスを確認
oci fn function get --function-id <FUNCTION_ID>

# 実行履歴の確認
oci fn function-invocation list --function-id <FUNCTION_ID>
```

## 本番環境での運用

### 1. 環境変数の設定

```bash
# 環境変数の設定
fn config app <APP_NAME> DB_HOST "your-db-host"
fn config app <APP_NAME> DB_PORT "5432"
fn config app <APP_NAME> DB_NAME "your-db-name"
```

### 2. セキュリティの設定

```bash
# ネットワークセキュリティグループの作成
oci network nsg create \
  --compartment-id <COMPARTMENT_ID> \
  --vcn-id <VCN_ID> \
  --display-name "KotlinFunctionsNSG"

# セキュリティルールの追加
oci network nsg-rules add \
  --nsg-id <NSG_ID> \
  --security-rules '[{"direction": "INGRESS", "protocol": "6", "source": "0.0.0.0/0", "tcpOptions": {"destinationPortRange": {"min": 443, "max": 443}}}]'
```

### 3. モニタリングの設定

```bash
# アラームの作成
oci monitoring alarm create \
  --compartment-id <COMPARTMENT_ID> \
  --display-name "FunctionErrorRate" \
  --metric-compartment-id <COMPARTMENT_ID> \
  --namespace "oci_functions" \
  --query "function_errors[1m].sum()" \
  --severity "WARNING" \
  --body "Function error rate is high"
```

## トラブルシューティング

### よくある問題と解決方法

#### 1. デプロイエラー

```bash
# エラーの確認
fn deploy --app <APP_NAME> --verbose

# ログの確認
fn logs <APP_NAME> <FUNCTION_NAME>
```

#### 2. 実行時エラー

```bash
# 関数の状態確認
oci fn function get --function-id <FUNCTION_ID>

# 実行履歴の確認
oci fn function-invocation list --function-id <FUNCTION_ID>
```

#### 3. ネットワークエラー

```bash
# VCNの確認
oci network vcn get --vcn-id <VCN_ID>

# サブネットの確認
oci network subnet get --subnet-id <SUBNET_ID>
```

## ベストプラクティス

### 1. セキュリティ

- 最小権限の原則
- ネットワークセキュリティグループの適切な設定
- 環境変数での機密情報の管理

### 2. パフォーマンス

- 適切なメモリ設定
- コールドスタートの最小化
- 効率的なデータ処理

### 3. 運用

- 適切なログ出力
- メトリクスの監視
- アラームの設定

## 参考資料

- [OCI Functions Documentation](https://docs.oracle.com/en-us/iaas/Content/Functions/Concepts/functionsoverview.htm)
- [Fn Project Documentation](https://fnproject.io/)
- [OCI CLI Documentation](https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/cli.htm)
