# PaymentBarber Gateway

Este projeto é uma API de integração de pagamentos desenvolvida com Java 21 e Spring Boot 3, focada em processar checkouts e gerenciar assinaturas recorrentes utilizando a infraestrutura da Stripe.

O sistema foi arquitetado para suportar um modelo de recorrência mensal, garantindo que o status do serviço seja atualizado automaticamente via Webhooks sempre que um novo ciclo de pagamento for confirmado.

## Competências utilizadas

- Java 21
- Spring Boot 3.x
- Stripe Java SDK (Integração de pagamentos)
- Postgresql (Persistência de dados)
- Maven (Gerenciador de dependências)

## Funcionalidades

- Criação de Payment Intents: Geração de intenções de pagamento com suporte a métodos de pagamento automáticos.
- Webhook Integration: Endpoint para captura de eventos assíncronos da Stripe (confirmação de pagamento, falha, etc.).
- Fluxo de Recorrência: Preparado para modelos de assinatura mensal.
- Validação de Assinatura: Segurança implementada para garantir que as notificações de Webhook venham exclusivamente da Stripe.

## Configuração Local

- Conta na Stripe (Modo de Teste)
- Stripe CLI (para testes de Webhook em localhost)
