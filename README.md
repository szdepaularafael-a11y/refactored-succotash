# NEXUS CLOUDCORE X

**Versão inicial 0.1.0 — cliente Android nativo para uma futura plataforma de Android virtual na nuvem.**

Interface mobile-first em tema escuro, módulos de visão geral, centro de dispositivo virtual, perfis, ferramentas e configurações. Projeto Android/Kotlin com fluxo de compilação automática por GitHub Actions.

## O que esta versão faz
- Abre como aplicativo Android nativo.
- Apresenta o painel e o estado real local do cliente.
- Organiza a arquitetura inicial para sessões, perfis e adaptadores de provedor.
- Compila um APK de debug pelo workflow do GitHub Actions.

## O que ainda NÃO faz
- Não inicia uma máquina Android na nuvem.
- Não contém o backend nem as credenciais do Redfinger.
- Não executa um Android completo dentro do telefone.
- Não conecta a uma API remota até um provedor compatível ser escolhido e integrado.

Os botões e telas de integração indicam o estado atual; não fingem que uma sessão virtual existe.

## Como compilar no GitHub usando apenas o celular
1. Baixe e extraia este ZIP.
2. Crie um repositório vazio no GitHub.
3. Envie **o conteúdo da pasta** para a raiz do repositório (não envie somente o ZIP como arquivo).
4. Abra **Actions** e habilite workflows se o GitHub pedir.
5. Execute **Build NEXUS CLOUDCORE X APK** em **Run workflow**, ou faça um commit na branch `main`.
6. Quando terminar com sucesso, abra a execução e baixe o artefato `NEXUS-CLOUDCORE-X-debug-apk`.

## Requisitos
- Android Studio/Gradle para build local, ou GitHub Actions.
- Java 17, Gradle 8.9, Android Gradle Plugin 8.7.3 e SDK Android 35.

## Segurança
Não insira tokens de acesso, senhas ou chaves privadas no app ou no repositório. A autenticação de um serviço real deve ser mediada por backend seguro.

Leia `docs/ANALISE_APK_E_LIMITES.md` e `docs/ARQUITETURA_E_INTEGRACAO.md` antes de adicionar integração de nuvem.
