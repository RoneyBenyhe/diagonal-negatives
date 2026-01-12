# Diagonal Negatives (Java)

Este projeto em **Java** lê uma matriz quadrada informada pelo usuário, exibe os elementos da **diagonal principal** e calcula a **quantidade de números negativos** existentes na matriz.

## 📌 Funcionalidades

* Solicita ao usuário a **ordem da matriz** (n x n)
* Lê todos os elementos da matriz via entrada padrão
* Exibe os valores da **diagonal principal**
* Conta e exibe a **quantidade de números negativos** presentes na matriz

## 🧠 Conceitos utilizados

* Matrizes bidimensionais (`int[][]`)
* Estruturas de repetição (`for`)
* Entrada de dados com `Scanner`
* Configuração de localidade com `Locale`

## ▶️ Como executar

1. Certifique-se de ter o **JDK** instalado.
2. Compile o arquivo:

```bash
javac Diagonal_Negatives.java
```

3. Execute o programa:

```bash
java src.application.Diagonal_Negatives
```

## 💻 Exemplo de execução

Entrada:

```
Qual a ordem da matriz? 3
Elemento [0,0]: 5
Elemento [0,1]: -3
Elemento [0,2]: 10
Elemento [1,0]: 2
Elemento [1,1]: 8
Elemento [1,2]: -1
Elemento [2,0]: -7
Elemento [2,1]: 4
Elemento [2,2]: 6
```

Saída:

```
DIAGONAL PRINCIPAL:
5 8 6

QUANTIDADE DE NEGATIVOS = 3
```

## 📂 Estrutura do código

* `Diagonal_Negatives.java`: classe principal contendo o método `main` e toda a lógica do programa.

## 📚 Observações

* O programa assume que a matriz é **quadrada**.
* A diagonal principal corresponde aos elementos onde `linha == coluna`.

---

Projeto simples para fins didáticos, focado em lógica de programação e manipulação de matrizes em Java.
