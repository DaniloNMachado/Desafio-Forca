# Jogo da Forca em Java (Console)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Object Oriented Programming](https://img.shields.io/badge/POO-007396?style=for-the-badge&logo=files&logoColor=white)

## 🎯 Sobre o Projeto

Este projeto é uma implementação completa do clássico Jogo da Forca, desenvolvido em Java para ser executado no console. O objetivo principal foi aplicar e consolidar conceitos fundamentais da **Programação Orientada a Objetos (POO)**, criando um código limpo, modular e bem estruturado.

O jogo demonstra uma clara **separação de responsabilidades**, onde cada classe possui um papel bem definido, tornando o sistema coeso e fácil de manter.

## ✨ Funcionalidades

* **Lógica de Jogo Completa:** O sistema gerencia todo o fluxo do jogo, desde a escolha da palavra até as condições de vitória ou derrota.
* **Interface Interativa no Console:** O jogador interage com o jogo de forma clara, recebendo feedback visual a cada turno.
* **Representação Gráfica da Forca:** A forca é "desenhada" no console e evolui a cada erro do jogador.
* **Validação de Entrada:** O sistema trata entradas inválidas do usuário, como digitar mais de uma letra, números ou caracteres especiais, garantindo a robustez da aplicação.
* **Controle de Estado:** O jogo gerencia múltiplos estados, como as letras já tentadas (sem repetição), o número de erros e o status atual (jogando, vitória ou derrota).

## 🏛️ Arquitetura e Design (POO)

A aplicação foi projetada utilizando os princípios da Programação Orientada a Objetos para garantir um código desacoplado e com responsabilidades bem definidas.

### `PalavraSecreta.java` (O Cérebro do Jogo)
* **Responsabilidade:** Encapsula toda a lógica e os dados relacionados à palavra que deve ser adivinhada.
* **Conceitos Aplicados:**
    * **Encapsulamento:** Os atributos `palavra` e `letrasCorretas` são `private`, protegendo o estado interno. O acesso é feito por métodos públicos.
    * **Gerenciamento de Estado:** Utiliza um `Set<Character>` para armazenar as letras corretas, garantindo que não haja duplicatas e otimizando a consulta (`.contains()`).
    * **Manipulação de Strings:** Emprega `StringBuilder` no método `getPalavraExibida()` para construir a string de exibição (`_ A V _`) de forma eficiente dentro de um loop.

### `Forca.java` (A Camada Visual)
* **Responsabilidade:** É uma classe puramente visual. Sua única função é receber o número de erros e desenhar o estado correspondente da forca no console.
* **Conceitos Aplicados:**
    * **Separação de Responsabilidades:** Esta classe não contém nenhuma lógica de jogo, apenas de apresentação. Isso facilita a manutenção e até mesmo a troca da interface no futuro (por exemplo, para uma interface gráfica).
    * **Estruturas de Controle:** Utiliza um `switch` para exibir o desenho correto para cada estágio do jogo (de 0 a 6 erros).

### `JogoDaForca.java` (O Motor Principal)
* **Responsabilidade:** Orquestra o jogo. Contém o método `main` e o loop principal, coordenando as interações entre o usuário e os objetos `PalavraSecreta` e `Forca`.
* **Conceitos Aplicados:**
    * **Controle de Estado com `Enum`:** Utiliza um `enum StatusJogo` (`JOGANDO`, `VITORIA`, `DERROTA`) para controlar o loop principal do jogo de forma clara e segura, evitando o uso de "números mágicos" ou strings.
    * **Interação entre Objetos:** O `main` cria as instâncias das outras classes e as utiliza como "peças" para construir a experiência do jogo.
    * **Validação de Entrada:** Garante que o usuário digite apenas uma única letra, tornando a interação mais robusta.

## ▶️ Como Executar

1.  Certifique-se de ter o JDK (Java Development Kit) instalado.
2.  Coloque os três arquivos (`JogoDaForca.java`, `PalavraSecreta.java`, `Forca.java`) no mesmo diretório.
3.  Abra um terminal ou prompt de comando nesse diretório.
4.  Compile a classe principal:
    ```bash
    javac JogoDaForca.java
    ```
5.  Execute o jogo:
    ```bash
    java JogoDaForca
<<<<<<< HEAD
    ```
=======
    ```
>>>>>>> 83b5fcc06cae4e556b58ecde7ebf308f33dfbca3
