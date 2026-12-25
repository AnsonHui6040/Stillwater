# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## 言語

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　**日本語**　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 紹介

**Stillwater は Minecraft Java 版の自動釣り Mod です。** 水面に竿を向けて右クリックするだけで、魚が食いつくたびに巻き取って投げ直します。マウスの長押しも J の追加操作も不要です。

| 最新の安定版 | ダウンロード |
| --- | --- |
| **Forge 1.8.1** · 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1 · ゲーム内の釣り・整理・エンチャント | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [Forge](https://files.minecraftforge.net/) |
| **NeoForge 1.8.0** · ゲーム内の釣り・整理・エンチャント | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [NeoForge](https://neoforged.net/) |
| **Fabric 1.7.4** · ゲーム内の釣り・整理・エンチャント | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [Fabric API](https://modrinth.com/mod/fabric-api/versions) |
| **Desktop 0.5.0** · 釣り専用アプリ | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

![水面に竿を向ける → 右クリック 1 回 → アタリを待つ → 自動で巻き取る → 自動で投げ直す](mod/docs/flows/ja_jp-fishing.png)

## 機能

| 初期キー | 操作 |
| :--- | :--- |
| 右クリック | 投げて開始、手動で巻き取って停止 |
| `J` | 自動釣りを切り替え、開始時の向きを固定 |
| `K` | 自動飲食を切り替え。釣り開始時は毎回オン |
| `Y` | エンチャント計画を開く |

「設定 → 操作設定 → キー割り当て」の **Stillwater** 欄で変更できます。表示はゲームの言語に合わせて切り替わります。 [初期キー · Stillwater](mod/docs/screenshots/ja_jp/controls.png)

耐久値が 6 以上の竿を使います。予備の竿はホットバー、パンはホットバーかオフハンドに入れます。静止したトロッコやボートでも釣れます。降りる、乗り換える、1 ブロックを超えて移動すると停止します。生き物に引っかかったら巻き取って投げ直してください。

![自動釣り](mod/docs/screenshots/fishing.png)

### 釣果の整理

| チェスト画面の右側のボタン | 操作 |
| :--- | :--- |
| `全て整理` (1.7.4) | 同じ物をまとめ、釣果を先頭に、他は種類順に並べます。名付けた物も移動し、空きは末尾に集めます。 |
| `釣果を収納` → `魚` / `宝` | 種類を選び、手持ちの該当アイテムを収納 |
| `装備を取る` | エンチャントされた道具、武器、竿を取り出す |

砥石とカーソルを空にします。プレビューの金枠をクリックすると対象から外せます。

`解除対象を確認` → `N 個を解除`  
**確定すると呪い以外のエンチャントが消えます。近くで経験値を受け取ってください。**

### エンチャント計画

![チェストを開閉 → Y → 手動で回収 / 自動回収を確定 → 金床で確認](mod/docs/flows/ja_jp-enchanting.png)

釣りを止めて乗り物から降り、空きスロットを確保します。チェストを開閉すると本を記録します。同じディメンションの 10 ブロック以内が対象です。再度開くと更新されます。 [近くの本](mod/docs/screenshots/ja_jp/nearby.png)

*個数とレベルは表示例です。*

1. **`Y` → [選択](mod/docs/screenshots/ja_jp/planner.png) → `おすすめ適用`**  
   装備と効果を選び、− / + でレベルを調整するか、おすすめを適用します。
2. **[本の回収](mod/docs/screenshots/ja_jp/pickup.png) → `自動回収 × 5`**<br>
   座標とスロットを確認し、金枠の本を取るか、冊数の付いたボタンで自動回収します。移動操作か Esc で中止できます。
3. **[金床](mod/docs/screenshots/ja_jp/anvil.png) → `Stillwater · 自動合成の確認` → `合成する · 29 レベル`**  
   回収には経験値を使いません。空の金床で材料、結果、コストを確認してから確定します。完了した操作は元に戻せません。

### 単体アプリ

ゲームを閉じたまま釣るには単体アプリを使います。パソコンをスリープさせず、ネットに接続してください。予備の竿への交換、向きの保存、再接続ができます。

## ダウンロード

### Forge 1.8.1 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [Minecraft × Forge](mod/docs/TESTS-1.8.1.md)

クライアントの `mods` フォルダーには Stillwater の Forge 版 JAR だけを入れてください。Minecraft 1.21.2 では Fabric または NeoForge を使用してください。

### NeoForge 1.8.0 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [Minecraft × NeoForge](mod/docs/TESTS-1.8.0.md)

使用するローダーに合わせて Stillwater の JAR を一つだけ選択してください。NeoForge ではクライアントの `mods` フォルダーに共通 JAR を配置します。Fabric API は不要です。一部のバージョンでは NeoForge のベータ版を使用しています。

### Fabric 1.7.4 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

19 バージョン共通の Universal JAR と、ゲームに対応する Fabric API を導入してください。アプリはサーバーのバージョンを自動で検出します。

ゲームを終了し、使用中のプロファイルの `mods` から旧 Stillwater または batch-grindstone の JAR を外します。新しい JAR を入れ、Fabric API を残して Fabric で起動します。

### 単体アプリ 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| 環境 | ダウンロード | 起動ファイル |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

ZIP 全体を展開し、環境に合ったファイルを実行します。自分の Microsoft アカウントでログインし、コードは共有しないでください。同じアカウントでゲームに入る前にアプリを切断します。

## 更新

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　エンチャント名や不足している本にカーソルを合わせると入手方法が表示されます。チェスト内の名付けた物も含めてすべて整理できます。

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　計画画面を3段階に整理しました。自動回収では隙間から見えるチェストを開き、1ブロックずつ段差を上り下りできます。

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　起動時に更新を確認します。接続中は切断して更新する操作でログイン状態と釣り場を保持できます。完全終了後や認証期限切れの際は再ログインが必要です。

## 索引

[言語](#言語) · [紹介](#紹介) · [機能](#機能) · [ダウンロード](#ダウンロード) · [更新](#更新)

[自動釣り](mod/docs/flows/ja_jp-fishing.png) · [エンチャント計画](mod/docs/flows/ja_jp-enchanting.png) · [ゲーム画面で見る使い方](mod/docs/GALLERY.md) · [過去のリリース](https://github.com/AnsonHui6040/Stillwater/releases)

[ソースコード](mod/) · [ビルド手順](mod/README.md) · [ファイル構成](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

Mod 独自のコード・素材・文書には MIT ライセンスが適用されます。アプリには従来の条件が適用されます。自動操作はシングルプレイか許可されたサーバーのみでご利用ください。Mojang および Microsoft とは無関係の非公式プロジェクトです。
