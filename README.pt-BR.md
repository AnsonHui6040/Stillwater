# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## Idioma

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　**Português (Brasil)**

## Introdução

**Stillwater automatiza a pesca no Minecraft Java.** Mire a vara na água e clique uma vez com o botão direito. Quando o peixe fisgar, o mod recolhe a linha e lança de novo. Não precisa segurar o botão nem apertar J depois.

| Versões estáveis | Downloads |
| --- | --- |
| **Forge 1.8.1** · 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1 · Pesca, organização e encantamentos no jogo | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [Forge](https://files.minecraftforge.net/) |
| **NeoForge 1.8.0** · Pesca, organização e encantamentos no jogo | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [NeoForge](https://neoforged.net/) |
| **Fabric 1.7.4** · Pesca, organização e encantamentos no jogo | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [Fabric API](https://modrinth.com/mod/fabric-api/versions) |
| **Desktop 0.5.0** · Aplicativo de pesca independente | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

![Mire na água → Um clique direito → Espere a fisgada → Recolher a linha → Lançar de novo](mod/docs/flows/pt_br-fishing.png)

## Recursos

| Teclas padrão | Ação |
| :--- | :--- |
| Botão direito | Lance para iniciar. Recolha à mão para parar |
| `J` | Liga ou desliga a pesca. A mira fica fixa ao começar |
| `K` | Alterna a alimentação automática. Ela começa ligada em cada sessão |
| `Y` | Abre o plano de encantamentos |

Altere as teclas em **Opções → Controles → Teclas → Stillwater**. A interface acompanha o idioma do jogo. [Teclas padrão · Stillwater](mod/docs/screenshots/pt_br/controls.png)

Use uma vara com mais de 5 pontos de durabilidade. Deixe uma reserva na barra rápida e pão na barra ou na mão secundária. Você pode pescar em um barco ou carrinho parado. Descer, trocar de veículo ou se afastar mais de um bloco interrompe a pesca. Se fisgar uma criatura, recolha a linha e mire na água livre.

![Pesca automática](mod/docs/screenshots/fishing.png)

### Organize a pesca

| Botões à direita do baú | Ação |
| :--- | :--- |
| `Organizar tudo` (1.7.4) | Junta pilhas iguais. Primeiro a pesca, depois os demais por tipo e os espaços no fim. Move itens renomeados também. |
| `Guardar` → `Peixes` / `Tesouros` | Escolha uma categoria para guardar os itens correspondentes do inventário |
| `Pegar equip.` | Transfere ferramentas, armas e varas encantadas para o inventário |

Esvazie o rebolo e o cursor. Na prévia, clique na borda dourada para excluir um item.

`Prévia do desencantamento` → `Desencantar N`  
**Ao confirmar, os encantamentos são removidos permanentemente, exceto as maldições. Fique por perto para ganhar experiência.**

### Plano de encantamentos

![Abra e feche → Y → Pegue à mão / Coleta automática → Prévia na bigorna](mod/docs/flows/pt_br-enchanting.png)

Pare de pescar, desça do veículo e libere espaço no inventário. Abra e feche os baús. Só aparecem os que você já abriu na mesma dimensão a até dez blocos. Abra de novo para atualizar. [Próximos](mod/docs/screenshots/pt_br/nearby.png)

*As quantidades e os níveis são exemplos.*

1. **`Y` → [Encantar](mod/docs/screenshots/pt_br/planner.png) → `Usar sugestões`**  
   Escolha o equipamento e os encantamentos. Ajuste os níveis com − / + ou use as sugestões.
2. **[Buscar](mod/docs/screenshots/pt_br/pickup.png) → `Coleta auto. × 5`**<br>
   Confira as coordenadas e os espaços. Pegue os livros com borda dourada ou clique no botão com a quantidade para iniciar a coleta. Mova-se ou pressione Esc para cancelar.
3. **[Bigorna](mod/docs/screenshots/pt_br/anvil.png) → `Stillwater · Prévia da combinação` → `Confirmar · 29 nív.`**  
   Buscar livros não gasta experiência. Abra uma bigorna vazia e confira materiais, resultado e custo antes de confirmar. As etapas concluídas são irreversíveis.

### Aplicativo independente

Para pescar com o Minecraft fechado, deixe o computador ligado e conectado à internet. O aplicativo pode trocar de vara, salvar a direção e se reconectar sem depender do mod.

## Downloads

### Forge 1.8.1 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [Minecraft × Forge](mod/docs/TESTS-1.8.1.md)

Instale apenas o JAR universal do Stillwater para Forge na pasta `mods` do cliente. Para Minecraft 1.21.2, use Fabric ou NeoForge.

### NeoForge 1.8.0 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [Minecraft × NeoForge](mod/docs/TESTS-1.8.0.md)

Escolha apenas um JAR do Stillwater para o seu carregador. Com NeoForge, coloque o JAR universal na pasta `mods` do cliente. Não é necessário instalar a Fabric API. Algumas versões do NeoForge estão em fase beta.

### Fabric 1.7.4 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

Um único JAR Universal atende às 19 versões. Instale a Fabric API da sua versão do jogo. O aplicativo detecta a versão do servidor automaticamente.

Feche o jogo. Remova o JAR antigo do Stillwater ou batch-grindstone da pasta `mods` do seu perfil, coloque o novo JAR, mantenha a Fabric API e inicie o jogo com Fabric.

### Aplicativo independente 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| Sistema | Downloads | Arquivo de inicialização |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

Extraia todo o ZIP e execute o arquivo do seu sistema. Entre com sua própria conta Microsoft e mantenha o código em sigilo. Desconecte o aplicativo antes de entrar no Minecraft com a mesma conta.

## Atualizações

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　Passe o mouse sobre um encantamento ou livro em falta para ver onde obtê-lo. Organizar tudo agrupa todos os itens do baú, inclusive os renomeados.

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　O planejador tem três etapas. A coleta automática abre baús visíveis por frestas e sobe ou desce um bloco por vez.

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　O aplicativo verifica atualizações ao iniciar. A opção de desconectar e atualizar mantém a sessão e os pontos de pesca. Se você fechar o aplicativo por completo ou a sessão expirar, entre novamente.

## Índice

[Idioma](#idioma) · [Introdução](#introdução) · [Recursos](#recursos) · [Downloads](#downloads) · [Atualizações](#atualizações)

[Pesca automática](mod/docs/flows/pt_br-fishing.png) · [Plano de encantamentos](mod/docs/flows/pt_br-enchanting.png) · [Guia ilustrado](mod/docs/GALLERY.md) · [Histórico de versões](https://github.com/AnsonHui6040/Stillwater/releases)

[Código-fonte](mod/) · [Guia de compilação](mod/README.md) · [Estrutura dos arquivos](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

A licença MIT cobre o código, os recursos e a documentação originais do mod. O aplicativo mantém seus próprios termos. Use a automação apenas em mundos individuais ou servidores que a permitam. Projeto independente da Mojang e da Microsoft.
