# Antigravity (Android WebView APK)

Aplicativo Android minimalista em WebView embutido para acessar `https://antigravity.google.com/remote` em tela cheia.

## Especificações
- **Nome:** Antigravity
- **Pacote:** `com.antigravity.remoteweb`
- **Versão:** `1.3` (`versionCode: 4`)
- **Compatibilidade:** Android 7.0+ (`minSdkVersion: 24`, `targetSdkVersion: 33`)
- **Recursos:** JavaScript, DOM Storage, cookies persistentes, upload de arquivos (`onShowFileChooser`), navegação pelo botão Voltar e ícone adaptativo oficial em fundo escuro (`#121317`).

## Arquivos incluídos
- `Antigravity.apk` — APK assinado pronto para instalar no Android.
- `Antigravity_CodigoFonte.zip` — Projeto completo (`src/`, `res/`, `stubs/`, `remote_fullcolor.png`, `build.sh` e `README.md`).
- `MainActivity.java` — Código principal da Activity com WebView configurada.
- `AndroidManifest.xml` — Permissões, configurações da Activity e ícone adaptativo.
- `build.sh` — Script de compilação via CLI (`javac` + `D8` + `aapt` + `zipalign` + `apksigner`).

> Nota de segurança: o arquivo `release.keystore` não está incluído neste repositório público; defina `KEYSTORE`, `KEY_ALIAS` e `KEYSTORE_PASS` ou deixe o `build.sh` gerar uma nova chave local.
