# 🖋️ Desafio Técnico: Gestão Eletrônica de Documentos (GED)

## 📌 Contexto
Sistema para armazenamento e versionamento de documentos. O foco é a separação entre metadados (quem enviou, quando, nome) e o conteúdo binário (o arquivo em si), garantindo histórico imutável.

## 🚀 Arquitetura
- **Storage Strategy:** Padrão Strategy para abstrair onde o arquivo é salvo (Disco Local, S3, etc).
- **One-to-Many Versioning:** Uma Entidade `Document` possui uma lista de `DocumentVersion`.
- **Imutabilidade:** Uma versão criada nunca é alterada. Atualizações geram novas versões (Insert-Only).

## Endpoints
| Método | URL | Descrição |
|---|---|---|
| `POST` | `/api/documents` | Cria o documento e a versão v1. |
| `POST` | `/api/documents/{id}/versions` | Adiciona uma nova versão (v2, v3...). |
| `GET` | `/api/documents/{id}/history` | Lista metadados de todas as versões. |
| `GET` | `/api/versions/{id}/download` | Baixa o binário de uma versão específica. |