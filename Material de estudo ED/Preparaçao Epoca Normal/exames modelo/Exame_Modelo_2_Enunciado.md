# Exame Modelo 2 — Estruturas de Dados (2026/2027)

- **Unidade Curricular:** Estruturas de Dados (LEI / LSIRC — ESTG / P.Porto)
- **Duração:** 1h 30m | **Observações:** Sem consulta
- **Cotação Total:** 20,0 valores (**Grupo I — Teórica: 14,0 valores** | **Grupo II — Prática / Java: 6,0 valores**)

---

## GRUPO I — Componente Teórica e Traçagem (14,0 valores)

### 1. (1,5 valores) Classificação de Estruturas e Nós Sentinela
a) **(0,75 val.)** Distinga **estruturas de dados lineares** de **estruturas de dados não lineares**, dando três exemplos de cada.
b) **(0,75 val.)** O que são **nós sentinela** numa lista ligada e que vantagem concreta trazem à implementação dos métodos de inserção e remoção face a uma lista ligada tradicional sem sentinelas?

---

### 2. (2,0 valores) Algoritmos de Ordenação Divisão e Conquista (`Merge Sort` vs. `Quick Sort`)
a) **(1,00 val.)** Compare **`Merge Sort`** e **`Quick Sort`** em termos de complexidade temporal (melhor caso, caso médio e pior caso), complexidade espacial e estabilidade.
b) **(1,00 val.)** Explique em que condições o `Quick Sort` degrada para `O(n²)`, porque é desaconselhado usar sempre o primeiro elemento (`data[min]`) como pivô, e como funciona a melhoria da **Mediana de Três**.

---

### 3. (2,0 valores) Recursividade
a) **(0,75 val.)** Que estrutura de dados interna da JVM suporta a execução de chamadas recursivas e quais os principais riscos do uso excessivo de recursividade?
b) **(1,25 val.)** Desenhe a árvore completa de chamadas recursivas para `fib(4)` segundo a definição recursiva direta `fib(n) = fib(n-1) + fib(n-2)` (com `fib(0) = 0` e `fib(1) = 1`), explique porque é que a sua complexidade é exponencial, e indique quantos movimentos executa o algoritmo recursivo das **Torres de Hanói** para `N = 4` discos.

---

### 4. (2,5 valores) Heaps (`MinHeap` / `MaxHeap`) vs. BST
a) **(0,75 val.)** Qual a diferença fundamental entre a propriedade de ordenação de uma **Heap** e a de uma **Árvore Binária de Pesquisa (BST)**, e qual a grande vantagem de implementar uma Heap num **array** em vez de uma **lista ligada**?
b) **(1,00 val.)** Construa passo a passo uma **`MinHeap`** inicialmente vazia inserindo pela ordem indicada os elementos:
   `22, 14, 8, 19, 5, 11, 3`
   *(Apresente a árvore após cada inserção).*
c) **(0,75 val.)** Sobre a `MinHeap` final obtida em b), execute **duas operações consecutivas de `removeMin()`**, desenhando todos os passos intermédios até à árvore resultante.

---

### 5. (2,0 valores) Árvores Binárias de Pesquisa (BST)
a) **(1,00 val.)** Desenhe a **Árvore Binária de Pesquisa (BST)** resultante da inserção sequencial de:
   `50, 25, 75, 12, 37, 60, 85, 30, 42`
   e indique o resultado da sua travessia **Pós-ordem (`Post-Order`)**.
b) **(1,00 val.)** Explique o processo de remoção do nó **`25`** na árvore da alínea a) (usando o critério do **sucessor *in-order*** implementado nas aulas) e desenhe a árvore resultante.

---

### 6. (2,5 valores) Grafos Pesados: Algoritmo de Dijkstra e Árvore Geradora Mínima (MST)
Considere o seguinte **grafo pesado não direcionado** com 6 vértices `{S, A, B, C, D, T}` e as arestas com os respetivos pesos:
```text
        (3)           (4)
   S --------- A ----------- C
   | \         |           /   \
   |   \ (6)   | (1)  (2)/       \ (5)
(5)|     \     |       /           \
   |       \   |     /               T
   |         \ |   /               /
   B --------- D ----------------/
        (2)            (7)
```
**Lista exata de todas as arestas e pesos do grafo `{S, A, B, C, D, T}`:**
- `S - A : 3` | `S - B : 5` | `S - D : 6`
- `A - C : 4` | `A - D : 1`
- `B - D : 2`
- `C - D : 2` | `C - T : 5`
- `D - T : 7`

a) **(1,25 val.)** Aplique o **Algoritmo de Dijkstra** para determinar o caminho mais curto desde **`S`** até **`T`**. Apresente a tabela de evolução das distâncias `D[]` e antecessores `pred[]`, o caminho final e o seu custo total.
b) **(0,75 val.)** Determine as arestas que formam a **Árvore Geradora de Custo Mínimo (MST)** deste grafo (indicando a ordem pela qual o algoritmo de Prim a partir de `S` as seleciona) e o peso total da MST.
c) **(0,50 val.)** Explique porque é que o Algoritmo de Dijkstra não garante resultados corretos se existirem arestas com **pesos negativos**.

---

### 7. (1,5 valores) Padrão `Iterator` e Modificação Concorrente
a) **(0,75 val.)** Explique como funciona o mecanismo ***fail-fast*** (`modCount` e `expectedModCount`) quando se percorre uma lista com um `Iterator<T>` e alguém altera diretamente a lista durante o ciclo.
b) **(0,75 val.)** Na implementação do método `Iterator.remove()`, para que serve o atributo booleano `okToRemove` e porque é que `Iterator.remove()` é `O(1)` numa `DoubleLinkedList` mas `O(n)` numa `ArrayList`?

---

## GRUPO II — Componente Prática / Código Java (6,0 valores)

### 8. (2,0 valores) Inserção Recursiva numa Lista Simplesmente Ligada Ordenada
Considere uma lista simplesmente ligada ordenada por ordem crescente onde cada nó é uma instância de `LinearNode<T>` (`new LinearNode<>(elem)`, `getElement()`, `getNext()`, `setNext(...)`) e `T extends Comparable<T>`.

Escreva em Java o método `public void adicionarOrdenado(T elem)` e o respetivo método auxiliar **recursivo** (sem utilizar qualquer ciclo `for` ou `while`):
```java
private LinearNode<T> inserirOrdenadoRec(LinearNode<T> atual, T elem)
```
que insere `elem` na posição ordenada correta e devolve a cabeça da sublista atualizada.

---

### 9. (2,0 valores) Análise Assintótica de Código e `CircularArrayQueue`
a) **(0,75 val.)** Determine e justifique rigorosamente a complexidade temporal assintótica (`Big-O`) do seguinte fragmento Java em função de `n`:
```java
int count = 0;
for (int i = 0; i < n; i++) {
    if (i % 2 == 0) {
        for (int j = 0; j < n; j++) {
            count++;
        }
    } else {
        for (int k = 1; k < n; k = k * 2) {
            count++;
        }
    }
}
```
b) **(1,25 val.)** Numa classe `CircularArrayQueue<T>` com os atributos `private T[] queue;`, `private int front, rear, count;`, escreva em Java os métodos `public T dequeue() throws EmptyCollectionException` e `private void expandCapacity()`.

---

### 10. (2,0 valores) Hashing para `String`s e Inserção com Hash Duplo
a) **(0,75 val.)** Escreva em Java um método `public static int hashString(String s, int tamTabela)` usando dispersão polinomial com um número primo (ex.: `151` ou `31`), explicando numa frase porque é melhor do que somar apenas os caracteres.
b) **(1,25 val.)** Considere uma tabela de hash de inteiros `private Integer[] tabela;` de tamanho primo `t = tabela.length >= 5` (onde `null` indica célula livre). Escreva em Java o método:
```java
public boolean inserirHashDuplo(int chave)
```
que insere `chave` usando **Endereçamento Aberto com Hash Duplo**, em que `f(k) = Math.abs(k) % t` e `g(k) = 1 + (Math.abs(k) % (t - 2))`, devolvendo `true` se inseriu (ou se já lá estava) e `false` se a tabela estiver completamente cheia.
