# Programa de Fidelidade - Design Patterns

##  Descrição do Problema
Este projeto implementa um sistema de fidelidade onde clientes acumulam pontos baseados em seu nível (Tier). O sistema deve permitir a troca dinâmica de regras de pontuação e notificar o usuário sobre mudanças de status.

## 🛠 Padrões Escolhidos e Justificativa

1. **Strategy (Comportamental):**
   - **Onde:** `strategies/ICalculoPontosStrategy`.
   - **Por que:** Permite que a regra de acúmulo de pontos mude (Bronze vs Prata) sem alterar a classe `Cliente` e sem usar múltiplos `if/else`. A troca de "Tier" é apenas uma troca de instância de estratégia.

2. **Observer (Comportamental):**
   - **Onde:** `observers/IClienteObserver` e `domain/Cliente`.
   - **Por que:** Desacopla a lógica de negócio (subir de nível) da lógica de notificação (enviar e-mail, logar, SMS). O cliente não precisa saber como notificar, apenas que deve avisar seus observadores.

3. **Singleton (Criacional):**
   - **Onde:** `infra/Logger`.
   - **Por que:** Garante que exista apenas uma instância do gerenciador de logs em toda a aplicação, centralizando o acesso à saída do console/arquivo.

##  Diagrama de Classes (Mermaid)

```mermaid
classDiagram
    class Cliente {
        -int saldoPontos
        -ICalculoPontosStrategy strategy
        +realizarCompra(valor)
        +adicionarObserver(obs)
    }

    class ICalculoPontosStrategy {
        <<interface>>
        +calcularPontos(valor)
    }
    
    class BronzeStrategy {
        +calcularPontos(valor)
    }
    
    class PrataStrategy {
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
    ICalculoPontosStrategy <|.. BronzeStrategy
    ICalculoPontosStrategy <|.. PrataStrategy
    Cliente o-- IClienteObserver
    Cliente ..> Logger