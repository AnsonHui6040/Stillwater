# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 26.4

## 언어

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　**한국어**  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 소개

**Stillwater**는 마인크래프트 자바 에디션용 Fabric 클라이언트 모드입니다. 장비와 원하는 마법을 선택하면 책이 들어 있는 상자, 합성 순서, 단계별 필요 레벨을 보여 줍니다. 낚싯대를 들고 수면을 향해 우클릭하면 자동 낚시를 시작합니다.

![마법 부여 계획](mod/docs/screenshots/ko_kr/planner.png)

*다이아몬드 곡괭이에 마법 네 가지를 선택한 예시입니다. 효율 IV 책 두 권을 합치면 효율 V가 됩니다. 별표는 추천 마법입니다.*

## 기능

설정 → 조작 → 키 설정에서 **Stillwater** 항목을 찾아 키를 바꿀 수 있습니다. 화면 언어는 게임 설정을 따릅니다.

| 기본 키 | 동작 |
| :--- | :--- |
| `J` | 자동 낚시 및 시선 고정 |
| `K` | 자동 식사 |
| `Y` | 마법 부여 계획 |

[기본 키 · Stillwater](mod/docs/screenshots/ko_kr/controls.png)

### 낚시와 보관함 정리, 숫돌

우클릭으로 낚싯줄을 던지고 직접 감으면 멈춥니다. 정지한 광산 수레나 보트에서도 낚시할 수 있습니다. 내리거나 다른 탈것에 타거나 시작점에서 한 블록 넘게 이동하면 멈춥니다.

상자에서 마법이 부여된 도구를 꺼내고 낚은 아이템을 정리하거나 분류해 보관합니다. 가방에 있는 같은 종류의 아이템도 확인하세요. 숫돌 미리 보기에서 금색 테두리를 클릭하면 제외됩니다. **확정하면 저주를 제외한 마법이 영구히 사라집니다.**

### 마법 부여 계획

1. **[주변 책](mod/docs/screenshots/ko_kr/nearby.png)**　상자, 통, 셜커 상자를 열었다 닫고 **Y**를 누르세요. 같은 차원의 10블록 이내에서 기록한 책을 표시합니다. 다시 열면 갱신되고, 월드를 나가거나 차원을 바꾸면 기록이 지워집니다.
2. **[책 가져오기](mod/docs/screenshots/ko_kr/pickup.png)**　장비와 목표 레벨을 선택하고 **자동 수집**을 눌러 좌표와 칸을 확인하세요. 직접 가져오거나 다시 확인해 평지에서 자동으로 가져올 수 있습니다. 움직이거나 Esc를 누르면 취소됩니다.
3. **[모루](mod/docs/screenshots/ko_kr/anvil.png)**　각 단계의 재료와 비용을 확인하세요. 책을 가져올 때는 경험치를 쓰지 않습니다. 빈 모루에서 미리 보기를 확인한 뒤 따로 합성을 승인하세요. 완료된 작업은 되돌릴 수 없습니다.

### 독립 실행 앱

게임을 종료한 뒤에도 낚시하려면 독립 실행 앱을 사용하세요. 컴퓨터를 절전 모드로 전환하지 말고 인터넷에 연결해 두세요. 낚싯대 교체, 방향 저장, 자동 재접속을 지원합니다.

## 다운로드

### Fabric Mod 1.7.1

**[Stillwater 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [소스 ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

Minecraft Java **26.4** · Java **25+** · Fabric Loader **0.20.1+** · Fabric API **0.169.3+** (26.4)

게임을 종료하고 해당 프로필의 `mods` 폴더에서 이전 Stillwater 또는 batch-grindstone JAR을 제거하세요. 새 JAR을 넣고 Fabric API를 유지한 채 Fabric으로 시작하세요.

### 독립 실행 앱 0.4.6

| 운영 체제 | 다운로드 | 실행 파일 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | `./Stillwater.sh` |

ZIP 전체를 풀고 운영 체제에 맞는 파일을 실행하세요. 본인의 Microsoft 계정으로 로그인하고 코드는 공유하지 마세요. 같은 계정으로 게임에 접속하기 전에는 앱 연결을 끊으세요.

## 업데이트

**[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1)**　기존 키 설정을 유지하면서 전용 분류를 추가했습니다. 9개 언어에서 실제 설정한 계획 화면 키를 안내합니다. 모드는 JAR을 교체해 업데이트하세요.

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)**　시작할 때 업데이트를 확인합니다. 연결을 끊고 업데이트하면 로그인 상태와 낚시 지점이 유지됩니다. 완전히 종료하거나 인증이 만료되면 다시 로그인하세요.

## 색인

[언어](#언어) · [소개](#소개) · [기능](#기능) · [다운로드](#다운로드) · [업데이트](#업데이트)

[게임 화면으로 보는 사용법](mod/docs/GALLERY.md) · [이전 버전](https://github.com/AnsonHui6040/Stillwater/releases)

[소스 코드](mod/) · [빌드 가이드](mod/README.md) · [파일 구조](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

모드 자체 코드, 리소스, 문서에는 MIT 라이선스가 적용됩니다. 앱은 기존 약관을 따릅니다. 자동화는 싱글플레이 또는 허용된 서버에서만 사용하세요. Mojang이나 Microsoft와 무관한 비공식 프로젝트입니다.
