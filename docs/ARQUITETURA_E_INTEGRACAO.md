# Arquitetura NEXUS CLOUDCORE X

## Camadas propostas

1. **Android Client** — interface, preferências, estado da conexão e visualização da sessão.
2. **NEXUS API Backend** — autenticação, autorização, quotas, criação/encerramento de sessão, auditoria e emissão de credenciais temporárias.
3. **Provider Adapter** — contrato interno para adaptar a API autorizada de um fornecedor de Android virtual.
4. **Remote Session Transport** — transporte de vídeo e entrada (por exemplo, WebRTC se suportado pelo provedor), com reconexão e medição de latência.
5. **Session Lifecycle** — estados explícitos: `DISCONNECTED`, `AUTHENTICATING`, `STARTING`, `READY`, `CONNECTING`, `CONNECTED`, `STOPPING`, `ERROR`.

## Fluxo de conexão futuro

1. O app autentica o usuário no backend NEXUS por HTTPS.
2. O backend verifica permissões e solicita uma sessão ao provedor autorizado.
3. O backend retorna um identificador de sessão e credenciais temporárias de curta duração.
4. O cliente abre o canal de streaming documentado pelo provedor.
5. O cliente envia eventos de entrada autorizados e recebe vídeo/estado remoto.
6. Encerrar a sessão invalida credenciais temporárias e registra o resultado.

## Decisões de segurança
- Não guardar tokens permanentes no APK.
- Usar HTTPS e validar certificados.
- Aplicar autenticação, limites de uso, quotas e logs no backend.
- Nunca presumir que uma chamada remota teve sucesso sem resposta confirmada.
- Não tratar `AccessibilityService`, root ou permissões Android como substitutos para um backend de virtualização.

## Dependências ainda necessárias
- Escolher fornecedor de Android virtual e obter documentação/API autorizada; **ou** desenvolver/contratar infraestrutura própria.
- Definir autenticação e backend, orçamento, limites de sessão e regiões.
- Escolher protocolo de vídeo/entrada suportado pelo servidor.
- Implementar armazenamento de perfis e sessão persistente.
- Acrescentar testes unitários, testes de integração e testes em dispositivo.

## Estado atual
Somente o cliente Android inicial e o workflow de build estão incluídos. A conexão remota não está implementada e não deve ser apresentada como funcional até que exista um servidor real para testar.
