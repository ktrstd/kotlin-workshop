#!/bin/bash

# Kotlin勉強会プロジェクト セットアップスクリプト

echo "=== Kotlin勉強会プロジェクト セットアップ ==="

# 1. Javaの確認
echo "1. Javaの確認..."
if command -v java &> /dev/null; then
    echo "Java version: $(java -version 2>&1 | head -n 1)"
else
    echo "Javaがインストールされていません。Java 11以上をインストールしてください。"
    exit 1
fi

# 2. Kotlinの確認
echo "2. Kotlinの確認..."
if command -v kotlin &> /dev/null; then
    echo "Kotlin version: $(kotlin -version)"
else
    echo "Kotlinがインストールされていません。"
    echo "Homebrewを使用してインストールしますか？ (y/n)"
    read -r response
    if [[ "$response" =~ ^[Yy]$ ]]; then
        brew install kotlin
    else
        echo "Kotlinを手動でインストールしてください。"
        exit 1
    fi
fi

# 3. Gradleの確認
echo "3. Gradleの確認..."
if command -v gradle &> /dev/null; then
    echo "Gradle version: $(gradle --version | head -n 1)"
else
    echo "Gradleがインストールされていません。"
    echo "Homebrewを使用してインストールしますか？ (y/n)"
    read -r response
    if [[ "$response" =~ ^[Yy]$ ]]; then
        brew install gradle
    else
        echo "Gradleを手動でインストールしてください。"
        exit 1
    fi
fi

# 4. OCI CLIの確認
echo "4. OCI CLIの確認..."
if command -v oci &> /dev/null; then
    echo "OCI CLI version: $(oci --version)"
else
    echo "OCI CLIがインストールされていません。"
    echo "Homebrewを使用してインストールしますか？ (y/n)"
    read -r response
    if [[ "$response" =~ ^[Yy]$ ]]; then
        brew install oci-cli
    else
        echo "OCI CLIを手動でインストールしてください。"
    fi
fi

# 5. Dockerの確認
echo "5. Dockerの確認..."
if command -v docker &> /dev/null; then
    echo "Docker version: $(docker --version)"
else
    echo "Dockerがインストールされていません。"
    echo "Docker Desktopをインストールしてください。"
fi

# 6. プロジェクトのビルド
echo "6. プロジェクトのビルド..."
cd tools/gradle
if [ -f "build.gradle.kts" ]; then
    echo "Gradleプロジェクトをビルドしています..."
    gradle build
    if [ $? -eq 0 ]; then
        echo "ビルドが成功しました。"
    else
        echo "ビルドに失敗しました。"
        exit 1
    fi
else
    echo "build.gradle.ktsが見つかりません。"
    exit 1
fi

# 7. サンプルコードの実行テスト
echo "7. サンプルコードの実行テスト..."
cd ../../samples/basic-syntax

# 変数サンプルの実行
if [ -f "01-variables.kt" ]; then
    echo "変数サンプルを実行しています..."
    kotlinc 01-variables.kt -include-runtime -d 01-variables.jar
    if [ $? -eq 0 ]; then
        kotlin 01-variables.jar
        echo "変数サンプルの実行が成功しました。"
    else
        echo "変数サンプルの実行に失敗しました。"
    fi
fi

# 関数サンプルの実行
if [ -f "02-functions.kt" ]; then
    echo "関数サンプルを実行しています..."
    kotlinc 02-functions.kt -include-runtime -d 02-functions.jar
    if [ $? -eq 0 ]; then
        kotlin 02-functions.jar
        echo "関数サンプルの実行が成功しました。"
    else
        echo "関数サンプルの実行に失敗しました。"
    fi
fi

# null安全性サンプルの実行
if [ -f "03-null-safety.kt" ]; then
    echo "null安全性サンプルを実行しています..."
    kotlinc 03-null-safety.kt -include-runtime -d 03-null-safety.jar
    if [ $? -eq 0 ]; then
        kotlin 03-null-safety.jar
        echo "null安全性サンプルの実行が成功しました。"
    else
        echo "null安全性サンプルの実行に失敗しました。"
    fi
fi

echo "=== セットアップ完了 ==="
echo ""
echo "次のステップ:"
echo "1. IntelliJ IDEAまたはVS Codeでプロジェクトを開く"
echo "2. サンプルコードを実行して動作を確認する"
echo "3. OCI Functionsの設定を行う"
echo "4. 発表資料の準備を開始する"
echo ""
echo "プロジェクトの場所: $(pwd)"
echo "READMEファイル: $(pwd)/README.md"
