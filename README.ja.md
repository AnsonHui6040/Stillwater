# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 26.4

## 言語

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　**日本語**　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 紹介

**Stillwater** は Minecraft Java 版向けのクライアント用 Fabric Mod です。装備と目標のエンチャントを選ぶと、本が入っているチェスト、合成順、必要な経験値レベルを確認できます。釣り竿を水面に向けて右クリックすると、自動釣りが始まります。

![エンチャント計画](mod/docs/screenshots/ja_jp/planner.png)

*ダイヤモンドのツルハシに付ける効果を 4 つ選んだ例です。効率強化 IV の本を 2 冊合わせると V になります。星印はおすすめです。*

## 機能

「設定 → 操作設定 → キー割り当て」の **Stillwater** 欄で変更できます。表示はゲームの言語に合わせて切り替わります。

| 初期キー | 操作 |
| :--- | :--- |
| `J` | 自動釣りと向きの固定 |
| `K` | 自動飲食 |
| `Y` | エンチャント計画 |

[初期キー · Stillwater](mod/docs/screenshots/ja_jp/controls.png)

### 釣り・収納・砥石

右クリックで投げ、手動で巻き取ると停止します。止まっているトロッコやボートでも釣れます。降りる、乗り換える、開始位置から 1 ブロックを超えて移動する場合は停止します。

チェストではエンチャント済みの道具をまとめて取り出し、釣果を整理して種類別に収納できます。手持ちの同種アイテムも確認してください。砥石のプレビューで金枠をクリックすると除外できます。**確定すると呪い以外のエンチャントが消えます。**

### エンチャント計画

1. **[近くの本](mod/docs/screenshots/ja_jp/nearby.png)**　チェスト、樽、シュルカーボックスを開いて閉じ、**Y** を押します。同じディメンションの 10 ブロック以内で記録した本が表示されます。再度開くと更新され、ワールドを離れるか別のディメンションに移ると記録が消えます。
2. **[本の回収](mod/docs/screenshots/ja_jp/pickup.png)**　装備とレベルを選び「自動回収」で座標とスロットを確認します。自分で取りに行くか、もう一度確定すると平坦な道を自動で歩きます。移動操作か Esc で中止できます。
3. **[金床](mod/docs/screenshots/ja_jp/anvil.png)**　各手順の材料と必要レベルを確認します。本の回収に経験値は不要です。空の金床でプレビューを確認し、別途合成を実行してください。完了した操作は元に戻せません。

### 単体アプリ

ゲームを閉じたまま釣るには単体アプリを使います。パソコンをスリープさせず、ネットに接続してください。予備の竿への交換、向きの保存、再接続ができます。

## ダウンロード

### Fabric Mod 1.7.1

**[Stillwater 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [ソース ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

Minecraft Java **26.4** · Java **25+** · Fabric Loader **0.20.1+** · Fabric API **0.169.3+** (26.4)

ゲームを終了し、使用中のプロファイルの `mods` から旧 Stillwater または batch-grindstone の JAR を外します。新しい JAR を入れ、Fabric API を残して Fabric で起動します。

### 単体アプリ 0.4.6

| 環境 | ダウンロード | 起動ファイル |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | `./Stillwater.sh` |

ZIP 全体を展開し、環境に合ったファイルを実行します。自分の Microsoft アカウントでログインし、コードは共有しないでください。同じアカウントでゲームに入る前にアプリを切断します。

## 更新

**[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1)**　専用のキー設定欄を追加し、以前の割り当てを引き継ぎます。全 9 言語で現在の計画画面のキーを表示します。Mod は JAR を交換して更新します。

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)**　起動時に更新を確認します。接続中は切断して更新する操作でログイン状態と釣り場を保持できます。完全終了後や認証期限切れの際は再ログインが必要です。

## 索引

[言語](#言語) · [紹介](#紹介) · [機能](#機能) · [ダウンロード](#ダウンロード) · [更新](#更新)

[ゲーム画面で見る使い方](mod/docs/GALLERY.md) · [過去のリリース](https://github.com/AnsonHui6040/Stillwater/releases)

[ソースコード](mod/) · [ビルド手順](mod/README.md) · [ファイル構成](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

Mod 独自のコード・素材・文書には MIT ライセンスが適用されます。アプリには従来の条件が適用されます。自動操作はシングルプレイか許可されたサーバーのみでご利用ください。Mojang および Microsoft とは無関係の非公式プロジェクトです。
