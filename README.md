# Tech-and-Play
Sistema de gerenciamento de concessionária desenvolvido em Java, com cadastro de veículos e clientes, controle de estoque, realização de vendas e histórico de transações, aplicando conceitos de Programação Orientada a Objetos.

🚗 Tech & Play — Sistema de Gerenciamento de Concessionária

## Sobre o projeto

A Tech & Play é uma aplicação desenvolvida em Java com o objetivo de gerenciar as operações básicas de uma concessionária de veículos.

O sistema permite cadastrar e administrar veículos e clientes, realizar vendas e consultar o histórico de transações por meio de um menu interativo no console.

## Funcionalidades

- Cadastro de carros e motos.

- Cadastro de clientes.

- Listagem de veículos e clientes.

- Edição de veículos e clientes.

- Exclusão de veículos e clientes.

- Realização de vendas.

- Atualização do status do veículo após a venda.

- Consulta ao histórico de vendas.

- Validação de dados e tratamento de exceções.

## Tecnologias utilizadas

- Java

- IntelliJ IDEA

## Conceitos de orientação a objetos

- O projeto aplica os seguintes conceitos:

- Encapsulamento: atributos privados e utilização de getters e setters.

- Herança: as classes Carro e Moto herdam características da classe Veiculo.

- Polimorfismo: sobrescrita do método exibirDetalhes().

- Coleções: utilização de ArrayList para armazenar veículos, clientes e vendas.

- Tratamento de exceções: validação de entradas e tratamento de dados inválidos.

## Estrutura do projeto

Concessionaria/
├── src/
│   └── Concessionaria/
│       ├── Veiculo.java
│       ├── Carro.java
│       ├── Moto.java
│       ├── Cliente.java
│       ├── Venda.java
│       ├── Estoque.java
│       └── Main.java
├── documentacao/
│   ├── Tech_and_Play_Diagrama_UML.png
│   └── Tech_and_Play_Diagrama_UML.pdf
└── README.md

## Como executar

- Abra o projeto em uma IDE compatível com Java, como IntelliJ IDEA.

- Verifique se o JDK está configurado.

- Localize a classe Main.java.

- Execute o método main().

- Utilize as opções apresentadas no menu do sistema.

## Diagrama de classes

- O projeto possui um diagrama UML que representa as classes, seus atributos, métodos e relacionamentos.

- Os arquivos do diagrama estão disponíveis na pasta documentacao.

## Objetivo acadêmico

Este projeto foi desenvolvido como atividade acadêmica com a finalidade de aplicar, na prática, os conceitos de Programação Orientada a Objetos utilizando Java.

Tech & Play — Tecnologia e organização para uma concessionária.
