# API de Orçamento com Spring AI

API de orçamento financeiro com comandos de voz. Projeto de estudos.

## Tecnologias
Java 21, Spring Boot 4.2, Spring AI 2.1 (OpenAI), Spring Data JPA e H2.

## Como funciona
O áudio é transcrito, a IA aciona as funções da aplicação (Tool Calling) e responde em áudio.

## Endpoints
- `POST /transacoes`: registra um lançamento
- `GET /transacoes`: lista os lançamentos
- `GET /transacoes/saldo`: mostra o saldo
- `POST /assistente/voz`: recebe o áudio no campo `audio`

## Como executar
Defina a variável `OPENAI_API_KEY` e rode `mvn spring-boot:run`.

## Observação
Código feito com a ajuda do Claude (IA). 
