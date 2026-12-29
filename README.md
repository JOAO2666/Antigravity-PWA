# Antigravity (Android WebView APK)

Aplicativo Android minimalista em WebView embutido para acessar `https://antigravity.google.com/remote` em tela cheia.

## Especificações
- **Nome:** Antigravity
- **Pacote:** `com.antigravity.remoteweb`
- **Versão:** `1.4` (`versionCode: 5`)
- **Compatibilidade:** Android 7.0+ (`minSdkVersion: 24`, `targetSdkVersion: 33`)
- **Recursos:** JavaScript, DOM Storage, cookies persistentes, upload de imagens/arquivos com suporte a `ClipData` e múltiplos arquivos (`onShowFileChooser`), navegação pelo botão Voltar e ícone adaptativo oficial em fundo escuro (`#121317`).

## Histórico
- **v1.4 (`versionCode: 5`):** Corrigido o envio de imagens/arquivos na Galeria do Android/Samsung lendo `ClipData` além de `Intent.getData()`, com `EXTRA_ALLOW_MULTIPLE`, `FLAG_GRANT_READ_URI_PERMISSION` e normalização de tipos MIME.
- **v1.3 (`versionCode: 4`):** Ícone adaptativo oficial em fundo escuro (`#121317`) e nome **Antigravity**.

## Estrutura
- `Antigravity.apk` — APK assinado pronto para instalar no Android.
- `AndroidManifest.xml` — Permissões, configurações da Activity e ícone adaptativo.
- `src/com/antigravity/remoteweb/MainActivity.java` — Código-fonte principal da WebView.
- `res/` — Recursos (nome do app, cor de fundo e ícones adaptativo/legado).
- `stubs/` — Stubs mínimos da API Android para compilação leve sem Android Studio.
- `remote_fullcolor.png` — Logo oficial em alta resolução (540x540).
- `build.sh` — Script de compilação completo via CLI (`javac` + `D8` + `aapt` + `zipalign` + `apksigner`).

## Build

O arquivo `release.keystore` não está incluído neste repositório público. Para assinar o APK, coloque sua keystore localmente (ela está no `.gitignore`) e defina a senha por variável de ambiente:

```sh
KEYSTORE_PASS='sua-senha' bash build.sh
```

Opcionalmente, defina `KEYSTORE` (padrão: `release.keystore`) e `KEY_ALIAS` (padrão: `antigravity`).
