# Programa de Fidelidade - Design Patterns

## Descrição do Problema
Este projeto implementa um sistema de fidelidade onde clientes acumulam pontos baseados em seu nível (Tier). O sistema permite a troca dinâmica de regras de pontuação, aplicação de bônus temporários e notificação do usuário sobre mudanças de status.

## Padrões Escolhidos e Justificativa

1. **Strategy (Comportamental):**
   - **Onde:** `strategies/ICalculoPontosStrategy` (implementado por `BronzeStrategy`, `PrataStrategy`).
   - **Por que:** Permite que a regra de cálculo de pontos varie (1x ou 2x) sem alterar a classe `Cliente` e sem usar múltiplos `if/else`. A troca de nível é apenas uma troca de instância da estratégia.

2. **Observer (Comportamental):**
   - **Onde:** `observers/IClienteObserver` e `domain/Cliente`.
   - **Por que:** Desacopla a lógica de negócio (ganhar pontos/subir nível) da lógica de notificação (Email/Log). O `Cliente` apenas notifica que algo aconteceu, sem saber quem está ouvindo.

3. **Decorator (Estrutural):**
   - **Onde:** `decorators/PontosDecorator` e `BonusFeriadoDecorator`.
   - **Por que:** Permite adicionar comportamentos extras (como pontos em dobro em feriados) dinamicamente a qualquer estratégia existente, sem precisar criar subclasses complexas como `BronzeFeriadoStrategy` ou `PrataFeriadoStrategy`.

4. **Singleton (Criacional):**
   - **Onde:** `infra/Logger`.
   - **Por que:** Garante que toda a aplicação utilize a mesma instância de gerenciador de logs, centralizando a saída de informações.

## Diagrama de Classes (Mermaid)

```mermaid
classDiagram
    class Cliente {
        -int saldoPontos
        -ICalculoPontosStrategy strategy
        +realizarCompra(valor)
        +ativarBonusFeriado()
        +adicionarObserver(obs)
    }

    class ICalculoPontosStrategy {
        <<interface>>
        +calcularPontos(valor)
    }
    
    class PontosDecorator {
        -ICalculoPontosStrategy strategyDecorada
    }

    class BonusFeriadoDecorator {
        +calcularPontos(valor)
    }

    class IClienteObserver {
        <<interface>>
        +atualizar(msg)
    }

    class Logger {
        <<Singleton>>
        +getInstance()
        +log(msg)
    }

    Cliente --> ICalculoPontosStrategy
    ICalculoPontosStrategy <|.. PontosDecorator
    PontosDecorator <|-- BonusFeriadoDecorator
    PontosDecorator o-- ICalculoPontosStrategy
    Cliente o-- IClienteObserver
    Cliente ..> Logger