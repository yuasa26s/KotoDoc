# KotoDoc

KotoDocは、Markdown形式でナレッジを記録・共有できるシンプルなメモアプリケーションです。

## 特徴
- **Markdown対応**: 記述したMarkdownをリアルタイムにHTMLへ変換してレンダリングします。
- **タグ機能**: メモにタグを付けて整理・絞り込みが可能です。
- **モダンデザイン**: Tailwind CSSを採用し、レスポンシブで清潔感のあるUIを実現しています。
- **CRUD機能**: メモの新規作成、一覧表示、編集、削除（CRUD）をサポートしています。

## 技術スタック
- **Language**: Java 21
- **Framework**: Spring Boot 3.2.5
- **Template Engine**: Thymeleaf
- **Database**: H2 Database (JPA)
- **CSS**: Tailwind CSS (CDN)
- **Markdown Processor**: CommonMark

## 開発環境のセットアップ

### 前提条件
- Java 21 がインストールされていること

### 起動手順

1. リポジトリをクローンします。
2. プロジェクトのルートディレクトリに移動します。
3. 以下のコマンドでアプリケーションを起動します。

```bash
./gradlew bootRun

ブラウザで http://localhost:8081 にアクセスしてください。

### プロジェクト構成

src/main/java/com/example/kotodoc/
├── Memo.java (Entity)
├── MemoRepository.java (Repository)
├── MemoService.java (Service)
└── MemoController.java (Controller)

### ライセンス
MIT License
---

```bash
git add README.md
git commit -m "Add README"
git push -u origin main

# ER図
erDiagram
    Memo {
        BIGINT id PK "整数・自動採番"
        VARCHAR title "タイトル"
        CLOB content "長文テキスト (Markdown)"
        VARCHAR tags "カンマ区切りのタグ"
        TIMESTAMP createdAt "作成日時"
    }
