# Jogo da Forca em Java

![Banner Jogo da Forca](https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen?style=for-the-badge)
![Linguagem](https://img.shields.io/badge/Linguagem-Java%2021-blue?style=for-the-badge&logo=java)
![Build Tool](https://img.shields.io/badge/Build-Maven-red?style=for-the-badge&logo=apache-maven)
![IDE](https://img.shields.io/badge/IDE-IntelliJ%20IDEA-orange?style=for-the-badge&logo=intellij-idea)
![Licença](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

---

## 🚀 Sobre o Projeto

Este é um projeto simples de um Jogo da Forca desenvolvido em Java, utilizando o Maven como ferramenta de construção (build tool) e gerenciamento de dependências. O objetivo principal foi criar uma aplicação de console funcional que demonstre conceitos básicos de programação orientada a objetos (POO), tratamento de exceções e manipulação de entrada/saída no console.

O jogo seleciona uma palavra aleatória de uma lista pré-definida e o jogador deve adivinhá-la letra por letra. O jogador tem um número limitado de tentativas antes que o boneco da forca seja completado, resultando na derrota.

## ✨ Funcionalidades

* Seleção aleatória de palavras.
* Exibição do estado atual da palavra (letras adivinhadas e lacunas).
* Controle de tentativas restantes e letras erradas já utilizadas.
* Desenho da forca progredindo a cada erro.
* Tratamento de entradas inválidas (não letras, múltiplas letras).
* Tratamento de letras já tentadas.
* Mensagens claras de vitória ou derrota.
* Opção de jogar novamente ao final de cada partida.

## 🛠️ Tecnologias Utilizadas

* **Java 21**: Linguagem de programação.
* **Apache Maven**: Ferramenta de automação de build e gerenciamento de projetos.
* **JUnit 4**: Framework para testes unitários.
* **IntelliJ IDEA**: Ambiente de Desenvolvimento Integrado (IDE).

## 📂 Estrutura do Projeto

O projeto segue a estrutura padrão de um projeto Maven: