# Dia 2 (29 Dez) — Resumo Completo: Recursividade, Pesquisas e Algoritmos de Ordenação

> **Objetivo de hoje:** Dominar a Recursividade (incluindo escrever um método recursivo simples numa lista ligada, que saiu em `ER 23/24`!), perceber Pesquisa Linear vs. Binária, e dominar os 5 Algoritmos de Ordenação (especialmente as armadilhas do `Quicksort` de `EN 23/24`!).

---

## 1. Recursividade (Cap. 9)

- **O que é:** Um método que se chama a si próprio para resolver uma versão mais pequena do mesmo problema.
- **2 Partes Obrigatórias (se faltar uma, dá ciclo infinito!):**
  1. **Caso Base (paragem):** Caso simples que retorna logo **sem** fazer chamada recursiva (ex.: `if (node == null) return null;`).
  2. **Passo Recursivo:** Chama o método aproximando-se sempre do caso base (ex.: `node.next` ou `n - 1`).
- **Direta vs. Indireta:** Direta (`A` chama `A`); Indireta (`A` chama `B` e `B` chama `A`).
- **Que estrutura suporta a recursividade na memória? (Pergunta de Exame!)**
  - A **Pilha de Execução (*Call Stack*)**! Cada chamada faz `push` de um *stack frame* (parâmetros, variáveis locais, linha de retorno); ao retornar do caso base faz `pop` pela ordem LIFO.
- **Riscos do uso excessivo de recursividade:**
  1. **Estoiro de memória da pilha (`StackOverflowError`)** se a profundidade for muito grande;
  2. ***Overhead* (lentidão)** de criar/destruir *frames* face a um ciclo `while`/`for`;
  3. **Recálculo exponencial `O(2ⁿ)`** quando repete os mesmos cálculos (como no **Fibonacci recursivo**!).
- **Os 2 Exemplos Clássicos de Exame:**
  - **Fibonacci (`fib(n) = fib(n-1) + fib(n-2)`, `fib(1)=1, fib(2)=1`):** Para `fib(5) = 5`, `fib(5)` chama `fib(4)` e `fib(3)`; `fib(4)` volta a chamar `fib(3)` e `fib(2)`... Recalcula os mesmos valores vezes sem conta → **`O(2ⁿ)`**!
  - **Torres de Hanói (`n` discos):** 1) Move `n-1` discos da Origem para Auxiliar; 2) Move o disco maior da Origem para Destino; 3) Move `n-1` discos da Auxiliar para Destino. Muito mais curto e elegante recursivamente do que iterativamente! Nº de movimentos = **`2ⁿ - 1` → `O(2ⁿ)`**.
- **Receita de Ouro — Remoção Recursiva numa Lista Ligada (`ER 23/24 Q2`!):**
  ```java
  // Remove a PRIMEIRA ocorrência de target e devolve a cabeça da lista resultante:
  public ListNode removerPrimeira(ListNode head, int target) {
      if (head == null) return null;                 // Caso base 1: lista vazia / não encontrou
      if (head.value() == target) return head.next;  // Caso base 2: encontrou! Salta este nó!
      head.next = removerPrimeira(head.next, target);// Passo recursivo: limpa o resto e religa!
      return head;
  }
  ```

---

## 2. Pesquisas: Linear vs. Binária (Cap. 10)

| Algoritmo | Pré-condição | Melhor Caso | Caso Médio / Pior Caso | Funciona bem em Lista Ligada? |
|---|---|---|---|---|
| **Pesquisa Linear** | Nenhuma *(serve desordenado)* | `O(1)` | **`O(n)`** | **Sim** (`O(n)`) |
| **Pesquisa Binária** | **Dados ORDENADOS + Acesso `O(1)` ao meio** | `O(1)` | **`O(log₂ n)`** | **NÃO!** *(achar o meio na lista ligada custa `O(n)`, estragando tudo para `O(n)`!)* |

- **Como funciona a Pesquisa Binária num Array Ordenado:** Calcula `meio = (min + max) / 2`. Se `data[meio] == alvo`, achou! Se `alvo < data[meio]`, procura só na metade esquerda (`min .. meio - 1`); se `alvo > data[meio]`, procura só na metade direita (`meio + 1 .. max`). Corta metade do array em cada passo!

---

## 3. Os 5 Algoritmos de Ordenação (Cap. 11)

### 3.1. Tabela Comparativa Completa (Memoriza estas diferenças!)

| Algoritmo | Melhor Caso | Caso Médio | Pior Caso | Memória Extra | Estável? | Como Funciona / Quando Ganha |
|---|---|---|---|---|---|---|
| **`Bubble Sort`** | `O(n)` *(só c/ flag)* | `O(n²)` | `O(n²)` | `O(1)` | Sim | Compara vizinhos `(j, j+1)` e troca-os se fora de ordem, empurrando o maior para o fim. Faz **muitas trocas (`O(n²)`)**. |
| **`Selection Sort`** | **`O(n²)`** | `O(n²)` | `O(n²)` | `O(1)` | Não | Procura o **mínimo** do resto do array e faz **1 única troca por passagem (`<= n-1` trocas = `O(n)`)**! Mais rápido na prática que o Bubble Sort em dados baralhados. |
| **`Insertion Sort`** | **`O(n)`** | `O(n²)` | `O(n²)` | `O(1)` | Sim | Pega no elemento `i` e insere-o na parte esquerda já ordenada, puxando maiores à direita. **Imbatível em arrays pequenos ou quase ordenados (`O(n)`)!** |
| **`Merge Sort`** | **`O(n log n)`** | **`O(n log n)`** | **`O(n log n)`** | **`O(n)`** | Sim | **Divisão e Conquista:** parte sempre ao meio até tamanho 1 e funde (*merge*) metades ordenadas. **Garante `O(n log n)` sempre**, mas gasta **`O(n)` memória extra**! |
| **`Quick Sort`** | **`O(n log n)`** | **`O(n log n)`** | **`O(n²)`** | `O(log n)` | Não | **Divisão e Conquista:** escolhe um **pivô**, mete menores à esquerda e maiores à direita (*in-place*, sem array auxiliar). É o mais rápido na prática no caso médio, mas **cai em `O(n²)` se o pivô for mau!** |

### 3.2. O Segredo do `Quicksort` e do seu Pior Caso `O(n²)` (Saiu em `EN 17/18` e `EN 23/24`!)
- **Quando é que o `Quicksort` bate no pior caso `O(n²)`?**
  Sempre que, em todas as chamadas recursivas, o **pivô escolhido calha ser o menor (ou o maior) elemento** do subarray! Assim, em vez de dividir ao meio (`n/2` e `n/2`), divide em **`0` elementos de um lado e `n - 1` do outro** (`n` níveis × `O(n)` = **`O(n²)`**).
- **Caso 1:** Se o pivô for o primeiro elemento `data[min]` → qualquer array **já ordenado** (ex.: `[1, 2, 3, 4, 5]`) dá pior caso `O(n²)`!
- **Caso 2 (`EN 23/24 Q2`!):** E se o código escolher o elemento do meio `partitionelement = data[(min + max) / 2]`? Como construímos um input que dê pior caso `O(n²)`?
  - Basta colocar os **menores (ou maiores) elementos nas posições que vão sendo escolhidas como centro `(min + max) / 2`** em cada passo da partição! Por exemplo, num código que troca logo o pivô central com `data[min]`, se colocarmos o menor elemento global no índice central `(0 + n - 1)/2` e dispusermos os restantes de modo que, após essa troca inicial, o 2.º menor fique no novo centro `(1 + n - 1)/2`, o 3.º menor em `(2 + n - 1)/2`, etc. (ex. padrão "organ-pipe" / montanha como `[2, 4, 6, 1, 5, 3]` ajustado às trocas do método `findPartition`), em todas as passagens o pivô escolhido será o extremo mínimo, gerando partições `0` e `n - 1` e forçando **`O(n²)`**!
- **Como evitar isto na prática (`EN 17/18 Q5`)?**
  1. **Mediana de Três (*Median-of-Three*):** Olhar para `data[min]`, `data[mid]` e `data[max]` e escolher a **mediana** (o valor do meio entre os três) como pivô!
  2. Ou escolher um **pivô aleatório** entre `min` e `max`.
