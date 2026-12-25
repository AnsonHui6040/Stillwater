# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## 언어

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　**한국어**  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 소개

**Stillwater는 마인크래프트 자바 에디션용 자동 낚시 모드입니다.** 낚싯대를 들고 수면을 향해 한 번 우클릭하세요. 물고기가 물면 자동으로 감고 다시 던집니다. 계속 누르거나 J를 따로 누를 필요가 없습니다.

| 최신 정식 버전 | 다운로드 |
| --- | --- |
| **Forge 1.8.1** · 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1 · 게임 내 낚시, 정리 및 마법 부여 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [Forge](https://files.minecraftforge.net/) |
| **NeoForge 1.8.0** · 게임 내 낚시, 정리 및 마법 부여 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [NeoForge](https://neoforged.net/) |
| **Fabric 1.7.4** · 게임 내 낚시, 정리 및 마법 부여 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [Fabric API](https://modrinth.com/mod/fabric-api/versions) |
| **Desktop 0.5.0** · 독립형 낚시 앱 | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

![수면을 조준 → 한 번 우클릭 → 입질 대기 → 자동으로 감기 → 다시 던지기](mod/docs/flows/ko_kr-fishing.png)

## 기능

| 기본 키 | 동작 |
| :--- | :--- |
| 우클릭 | 던지면 시작하고 직접 감으면 중지 |
| `J` | 자동 낚시를 켜거나 끄고 시작할 때 시선 고정 |
| `K` | 자동 식사 전환. 낚시를 시작할 때마다 켜짐 |
| `Y` | 마법 부여 계획 열기 |

설정 → 조작 → 키 설정에서 **Stillwater** 항목을 찾아 키를 바꿀 수 있습니다. 화면 언어는 게임 설정을 따릅니다. [기본 키 · Stillwater](mod/docs/screenshots/ko_kr/controls.png)

내구도가 6 이상인 낚싯대를 사용하세요. 여분의 낚싯대는 단축바에, 빵은 단축바나 보조 손에 두세요. 정지한 광산 수레나 보트에서도 가능합니다. 내리거나 갈아타거나 한 블록 넘게 이동하면 멈춥니다. 몹에 걸리면 직접 감고 다시 던지세요.

![자동 낚시](mod/docs/screenshots/fishing.png)

### 낚은 아이템 정리

| 상자를 열면 오른쪽에 있는 버튼 | 동작 |
| :--- | :--- |
| `전체 정리` (1.7.4) | 같은 물품을 합치고 낚시품부터 종류별로 정리합니다. 이름을 붙인 물품도 옮기며 빈칸은 뒤로 보냅니다. |
| `어획물 보관` → `물고기` / `보물` | 종류를 골라 가방에 있는 같은 종류의 아이템 보관 |
| `장비 꺼내기` | 마법이 부여된 도구와 무기, 낚싯대를 가방으로 가져오기 |

숫돌과 커서를 비우세요. 미리 보기에서 금색 테두리를 클릭하면 제외됩니다.

`마법 제거 미리 보기` → `N개 제거 확인`  
**확정하면 저주를 제외한 마법이 영구히 사라집니다. 근처에서 경험치를 받으세요.**

### 마법 부여 계획

![상자 열고 닫기 → Y → 직접 가져오기 / 자동 수집 확정 → 모루 미리 보기](mod/docs/flows/ko_kr-enchanting.png)

낚시를 멈추고 탈것에서 내린 뒤 가방을 비워 공간을 확보하세요. 같은 차원에서 열었다 닫은 10블록 이내의 상자만 표시됩니다. 다시 열면 갱신됩니다. [주변 책](mod/docs/screenshots/ko_kr/nearby.png)

*수량과 레벨은 예시입니다.*

1. **`Y` → [마법 선택](mod/docs/screenshots/ko_kr/planner.png) → `추천 적용`**  
   장비와 마법을 선택하고 − / + 로 레벨을 조절하거나 추천 조합을 적용하세요.
2. **[책 가져오기](mod/docs/screenshots/ko_kr/pickup.png) → `자동 수집 × 5`**<br>
   좌표와 칸을 보고 금색 테두리의 책을 직접 가져오거나 권수가 적힌 버튼을 눌러 자동 수집하세요. 이동하거나 Esc를 누르면 취소됩니다.
3. **[모루](mod/docs/screenshots/ko_kr/anvil.png) → `Stillwater · 자동 결합 미리 보기` → `결합 확인 · 29레벨`**  
   책을 가져올 때는 경험치를 쓰지 않습니다. 빈 모루에서 재료와 결과, 비용을 확인한 뒤 확정하세요. 완료된 단계는 되돌릴 수 없습니다.

### 독립 실행 앱

게임을 종료한 뒤에도 낚시하려면 독립 실행 앱을 사용하세요. 컴퓨터를 절전 모드로 전환하지 말고 인터넷에 연결해 두세요. 낚싯대 교체, 방향 저장, 자동 재접속을 지원합니다.

## 다운로드

### Forge 1.8.1 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [Minecraft × Forge](mod/docs/TESTS-1.8.1.md)

클라이언트의 `mods` 폴더에는 Stillwater의 Forge용 통합 JAR 하나만 설치하세요. Minecraft 1.21.2에서는 Fabric 또는 NeoForge를 사용하세요.

### NeoForge 1.8.0 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [Minecraft × NeoForge](mod/docs/TESTS-1.8.0.md)

사용하는 로더에 맞는 Stillwater JAR 하나만 설치하세요. NeoForge에서는 클라이언트의 `mods` 폴더에 범용 JAR을 넣으세요. Fabric API는 필요하지 않습니다. 일부 버전은 NeoForge 베타 빌드로 테스트했습니다.

### Fabric 1.7.4 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

19개 버전에서 같은 Universal JAR을 사용합니다. 게임 버전에 맞는 Fabric API를 설치하세요. 앱은 서버 버전을 자동 감지합니다.

게임을 종료하고 해당 프로필의 `mods` 폴더에서 이전 Stillwater 또는 batch-grindstone JAR을 제거하세요. 새 JAR을 넣고 Fabric API를 유지한 채 Fabric으로 시작하세요.

### 독립 실행 앱 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| 운영 체제 | 다운로드 | 실행 파일 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

ZIP 전체를 풀고 운영 체제에 맞는 파일을 실행하세요. 본인의 Microsoft 계정으로 로그인하고 코드는 공유하지 마세요. 같은 계정으로 게임에 접속하기 전에는 앱 연결을 끊으세요.

## 업데이트

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　마법 부여 이름이나 부족한 책에 마우스를 올려 획득 방법을 확인하세요. 전체 정리로 이름을 붙인 물품까지 상자 안의 모든 물품을 정리합니다.

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　계획 화면을 세 단계로 간소화했습니다. 자동 수집 시 틈새로 보이는 상자를 열고 한 블록씩 오르내릴 수 있습니다.

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　시작할 때 업데이트를 확인합니다. 연결을 끊고 업데이트하면 로그인 상태와 낚시 지점이 유지됩니다. 완전히 종료하거나 인증이 만료되면 다시 로그인하세요.

## 색인

[언어](#언어) · [소개](#소개) · [기능](#기능) · [다운로드](#다운로드) · [업데이트](#업데이트)

[자동 낚시](mod/docs/flows/ko_kr-fishing.png) · [마법 부여 계획](mod/docs/flows/ko_kr-enchanting.png) · [게임 화면으로 보는 사용법](mod/docs/GALLERY.md) · [이전 버전](https://github.com/AnsonHui6040/Stillwater/releases)

[소스 코드](mod/) · [빌드 가이드](mod/README.md) · [파일 구조](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

모드 자체 코드, 리소스, 문서에는 MIT 라이선스가 적용됩니다. 앱은 기존 약관을 따릅니다. 자동화는 싱글플레이 또는 허용된 서버에서만 사용하세요. Mojang이나 Microsoft와 무관한 비공식 프로젝트입니다.
