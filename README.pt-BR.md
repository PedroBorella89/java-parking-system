# Parking System

[English](README.md) | Português

## Sobre o projeto

Sistema de gerenciamento de estacionamento desenvolvido em Java,
com interface baseada em console.

O projeto foi desenvolvido com o objetivo de praticar conceitos
de programação orientada a objetos, regras de negócio,
manipulação de datas e horários, tratamento de exceções
e organização de código.

## Funcionalidades

- Cadastro de veículos.
- Listagem de veículos estacionados.
- Validação de placas duplicadas.
- Registro do horário de entrada.
- Cálculo do tempo de permanência.
- Cálculo da tarifa de estacionamento.
- Simulação de pagamento e saída de veículos.
- Consulta do faturamento acumulado.
- Validação de entradas e tratamento de exceções.

## Regras de cobrança

- Primeira hora ou fração: $10.00.
- Cada hora adicional ou fração: $5.00.
- Valor mínimo: $10.00.

| Tempo de permanência | Valor |
|----------------------|-------|
| 00h 30m | $10.00 |
| 01h 00m | $10.00 |
| 01h 01m | $15.00 |
| 02h 00m | $15.00 |
| 02h 01m | $20.00 |

## Tecnologias utilizadas

- Java 21
- Java Standard Library
- Git
- GitHub

## Estrutura do projeto

```text
src/
├── application/
│   └── Program.java
├── entities/
│   ├── ParkingLot.java
│   └── Vehicle.java
└── exceptions/
    └── DomainException.java
```

- `Program`: interface com o usuário e controle do fluxo da aplicação.
- `Vehicle`: representação dos veículos estacionados.
- `ParkingLot`: gerenciamento dos veículos e regras de negócio.
- `DomainException`: tratamento personalizado de violações das regras de negócio.

## Como executar

### Pré-requisitos

- Java Development Kit (JDK) 21.
- Git.

### Clonar o repositório

```bash
git clone https://github.com/PedroBorella89/java-parking-system.git
cd java-parking-system
```

### Executar pela IDE

1. Abra o projeto em uma IDE compatível com Java.
2. Configure o JDK 21.
3. Execute a classe `Program.java`, localizada no pacote `application`.

### Executar pelo terminal

```bash
javac -d out -sourcepath src src/application/Program.java
java -cp out application.Program
```

## Exemplo de utilização

```text
===== PARKING SYSTEM =====

1 - Register vehicle
2 - List parked vehicles
3 - Vehicle checkout
4 - Show total revenue
0 - Exit
```

Exemplo de cobrança para um veículo com permanência de 1 hora
e 1 minuto:

```text
Parking duration: 01h 01m
Parking fee: $15.00

Confirm payment (Y/N): y

Payment confirmed successfully!
```

## Conceitos aplicados

- Programação orientada a objetos (POO).
- Encapsulamento.
- Classes, objetos e construtores.
- Métodos, parâmetros e tipos de retorno.
- Coleções (`List` e `ArrayList`).
- Estruturas condicionais e de repetição.
- Manipulação de datas e horários com a API `java.time`.
- Tratamento de exceções personalizadas.
- Constantes e modificadores de acesso.
- Separação de responsabilidades.
- Refatoração de código.
- Controle de versão com Git.

## Testes

O projeto foi validado por meio de testes manuais funcionais,
de valores-limite e de regressão.

A etapa final de regressão contemplou 26 cenários de teste,
todos executados com sucesso.

## Limitações atuais

- Interface exclusivamente via console.
- Dados armazenados em memória, sem persistência.
- Horário de saída informado manualmente para fins de simulação.
- Pagamentos simulados, sem integração financeira.