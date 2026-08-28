# Challenge EcoPulse — Sprint 3

Implementação em Java com Spring Boot dos requisitos de **Domain Driven Design using Java**. O projeto foi estruturado em modelo, conexão, DAO e serviço, mantendo a persistência JDBC em banco H2 local.

## Estrutura

| Camada | Responsabilidade | Classes principais |
| --- | --- | --- |
| `model` | Entidades encapsuladas com atributos, construtores, getters e setters | `User`, `Mission`, `UserMission` |
| `connection` | Abertura da conexão e inicialização do schema | `DatabaseConnection` |
| `dao` | CRUD completo com `PreparedStatement` | `CrudDao`, `UserDao`, `MissionDao` |
| `service` | Regras de negócio do domínio EcoPulse | `EcoPulseService` |
| teste | Testes automatizados e simulação por `main` | `CrudAndBusinessRulesTest`, `TesteSprint3` |

## Regras de negócio implementadas

A aplicação valida dados obrigatórios e formato de e-mail, impede e-mails duplicados, registra atividades positivas convertendo cada unidade em dez pontos, atualiza a sequência de participação, impede a conclusão de missões inativas e calcula o nível do usuário conforme sua pontuação.

## Execução

Para executar os testes automatizados:

```bash
./mvnw test
```

Para executar a simulação solicitada na entrega, primeiro compile o projeto e depois execute a classe `soulup.chalengeecopulse.TesteSprint3` pela sua IDE. A conexão utiliza o banco H2 em arquivo no diretório `data/`, com usuário `sa` e senha `ecopulse123`, definidos explicitamente em `DatabaseConnection` conforme o requisito da atividade.

O teste demonstra as operações **Create, Read, Update e Delete** e imprime o resultado das regras de pontuação e nível.
