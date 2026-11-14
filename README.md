# Padrão Façade — Abertura de conta bancária

Exemplo do padrão estrutural **Façade**: abrir uma conta exige validar CPF, consultar restrições, analisar risco, verificar duplicidade, gerar o número, gravar o cadastro e notificar o cliente. A classe `AberturaContaFacade` esconde esses seis subsistemas atrás de uma única operação, `abrirConta(...)`.

## Diagrama UML

![Diagrama UML](docs/diagrama-uml.png)

## Participantes do padrão

| Papel | Classe |
|---|---|
| Facade | `AberturaContaFacade` |
| Subsistemas | `ValidadorCpf`, `ConsultaRestricoes`, `AnaliseRisco`, `CadastroClientes`, `GeradorNumeroConta`, `ServicoNotificacao` |
| Apoio | `Conta`, `TipoConta`, `AberturaContaException` |
| Cliente | `Main` |

## Casos de teste (JUnit 5)

- `AberturaContaFacadeTest` (11 testes): abertura com sucesso; numeração sequencial; notificação de boas-vindas; recusas por CPF inválido, restrição cadastral, menor de idade, renda insuficiente e conta duplicada; poupança com renda baixa; tipos diferentes para o mesmo cliente; recusa não consome número nem notifica.
- `SubsistemasTest` (5 testes): cada subsistema continua utilizável de forma isolada.

## Como executar

- **IntelliJ**: `File > Open` e selecione a pasta do projeto (o `pom.xml` é importado automaticamente; JDK 11).
  - Testes: botão direito em `src/test/java` > *Run 'All Tests'*.
  - Demonstração: execute a classe `padroesestruturais.facade.Main`.
- **Maven**: `mvn test`

O diagrama pode ser regerado com `python docs/gerar_uml.py` (requer matplotlib).
