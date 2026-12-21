# Dia 11 (31 dez) — Revisão Global (T1 a T13): Prova-Modelo 14v Teórico + 6v Prático

**Objetivo deste ficheiro:** Prova-modelo original completa de **1h30m** (sem usar nenhum dos 6 exames reservados para 1–6 de janeiro!), calibrada exatamente para o formato do exame 2026/2027: **14 valores Teórico + 6 valores Prático**.

---

## Parte 1 — Enunciado da Prova-Modelo Global (1h30m | Sem Consulta)

### GRUPO I — Componente Teórica e Traçagem (14,0 valores)

**1. (2,0 valores) [Escolha Justificada de ADTs]**
Para cada um dos dois sistemas seguintes, indique qual o ADT estudado na UC mais apropriado e justifique comparando as complexidades das operações críticas:
a) Um sistema nacional de portagens eletrónicas que precisa de validar, milhões de vezes por hora, se uma matrícula (ex.: `"AA-12-BB"`) pertence à base de dados de clientes ativos, sem necessidade de listar matrículas por ordem alfabética.
b) Um catálogo de produtos de uma loja online onde os preços são atualizados constantemente e o utilizador pede frequentemente para listar todos os produtos cujo preço está num intervalo `[20€, 50€]` por ordem crescente.

**2. (2,0 valores) [Análise Assintótica e Ordenação]**
a) Determine e justifique a complexidade `Big-O` de `f(n) = 6n² + 50n log₂(n) + 1000`.
b) Compare os algoritmos `Insertion Sort`, `Merge Sort` e `Quick Sort` quanto a complexidade temporal (melhor caso e pior caso), complexidade espacial e estabilidade.

**3. (2,5 valores) [Árvores Binárias e Rotações AVL]**
a) Numa árvore binária com `n = 15` nós (onde 1 único nó tem altura `0`), qual é a **altura mínima** e qual é a **altura máxima** possível?
b) Insira o elemento **`28`** na seguinte **Árvore AVL**:
   - Raiz `40` tem filho esquerdo `20` e filho direito `50`;
   - `20` tem filho esquerdo `10` e filho direito `30` (`50` não tem filhos).
   Mostre os fatores de equilíbrio após inserir `28`, identifique o tipo de rotação necessária e desenhe todos os passos intermédios até à árvore AVL reequilibrada.

**4. (2,5 valores) [MinHeap e Fila de Prioridade]**
Considere a MinHeap representada pelo array: `[4, 9, 7, 14, 12, 10]`.
a) Desenhe a árvore correspondente e mostre passo a passo a inserção do elemento **`5`**.
b) Sobre a árvore resultante de a), execute uma operação **`removeMin()`**, desenhando todos os passos intermédios e indicando o array final.

**5. (3,0 valores) [Grafos: BFS, DFS, Dijkstra e MST]**
Considere um grafo pesado **não direcionado** com vértices `{A, B, C, D, E}` e arestas:
`A-B (2)`, `A-C (5)`, `B-C (2)`, `B-D (6)`, `C-D (1)`, `C-E (4)`, `D-E (1)`.
a) Ignorando os pesos e desempatando por ordem alfabética a partir de `A`, indique a ordem de visita de **BFS** e de **DFS**.
b) Com os pesos indicados, aplique o **Algoritmo de Dijkstra** para encontrar o caminho mais curto e o respetivo custo de **`A` até `E`**.
c) Indique as arestas que compõem a **Árvore Geradora de Custo Mínimo (MST)** deste grafo e o seu peso total.

**6. (2,0 valores) [Tabelas de Hash e Iteradores]**
a) Numa Tabela de Hash de tamanho `t = 11` com Endereçamento Aberto, explique o que é o **fator de carga**, porque deve manter-se tipicamente `< 0.75`, e porque não se pode remover um elemento colocando simplesmente `null` na sua célula.
b) Explique como a classe `ArrayOrderedList` e o seu `Iterator` coordenam a deteção de modificações concorrentes.

---

### GRUPO II — Componente Prática / Código Java (6,0 valores)

**7. (2,0 valores) [Remoção Iterativa ou Recursiva em Lista Simplesmente Ligada]**
Dada a classe `LinearNode<Integer>` (`getElement()`, `getNext()`, `setNext(...)`), escreva em Java um método **recursivo** `public static LinearNode<Integer> removerTodosMenores(LinearNode<Integer> head, int limite)` que remove da lista todos os nós cujo valor seja estritamente menor que `limite` e devolve a cabeça da lista resultante.

**8. (2,0 valores) [Método sobre Árvore Binária Ligada]**
Na classe `LinkedBinaryTree<T>` (com atributo `BinaryTreeNode<T> root`, onde cada nó tem `getElement()`, `getLeft()`, `getRight()`), escreva em Java um método `public int contarFolhas()` (com auxiliar recursivo) que devolve o número total de nós folha da árvore (devolvendo `0` se a árvore estiver vazia) e indique a sua complexidade `Big-O`.

**9. (2,0 valores) [Verificação de Parênteses / Expressão com `StackADT` ou Complexidade de Código]**
a) Determine e justifique a complexidade temporal `Big-O` do seguinte método Java:
```java
public static int misterio(int n) {
    int c = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 1; j < n; j *= 2) {
            c++;
        }
    }
    return c;
}
```
b) Escreva em Java um método `public static <T> void inverterQueue(QueueADT<T> fila) throws EmptyCollectionException` que inverte a ordem de todos os elementos de uma `QueueADT<T>` recorrendo a uma `StackADT<T>` auxiliar (`new LinkedStack<>()`).

---

## Parte 2 — Respostas Modelo e Cotações

<details>
<summary><strong>Ver Resposta Modelo — Questão 1 (2,0 valores)</strong></summary>

- **a) Tabela de Hash (`HashMap` / `HashSet`):** Permite pesquisa exata por matrícula (`contains`/`get`), inserção e remoção em **`O(1)` no caso médio** (usando uma função de hash polinomial sobre a `String` da matrícula), muito mais rápida para milhões de acessos/hora do que `O(log n)` numa árvore ou `O(n)` numa lista, e como não são pedidas listagens alfabéticas a ausência de ordenação não é desvantagem.
- **b) Árvore Binária de Pesquisa Auto-Balanceada (`Árvore AVL` / `Red-Black`):** Mantém os produtos ordenados pelo preço, garantindo atualizações (inserção/remoção) em **`O(log n)`** no pior caso (evitando o `O(n)` de deslocamentos de uma `ArrayOrderedList` e o risco de degeneração `O(n)` de uma BST simples) e permitindo encontrar o início do intervalo `20€` em `O(log n)` e listar os `k` elementos até `50€` por travessia *in-order* parcial (algo impossível em `O(log n + k)` numa Tabela de Hash ou numa Heap!).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 2 (2,0 valores)</strong></summary>

- **a)** Para `n → ∞`, `n²` cresce mais depressa que `n log₂(n)` e `1000`. Logo o termo dominante é `6n²` → **`O(n²)`**.
- **b)**
  - `Insertion Sort`: Melhor caso **`O(n)`** (já ordenado), Pior caso **`O(n²)`**; Espaço **`O(1)`**; **Estável**.
  - `Merge Sort`: Melhor e Pior caso **`O(n log n)`**; Espaço **`O(n)`** (array auxiliar); **Estável**.
  - `Quick Sort`: Melhor/Médio caso **`O(n log n)`**, Pior caso **`O(n²)`**; Espaço **`O(log n)`** na pilha recursiva (*in-place*); **Não estável**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 3 (2,5 valores)</strong></summary>

- **a)** Para `n = 15` nós (`15 = 2⁴ - 1`, árvore cheia perfeita de 4 níveis):
  - **Altura mínima:** `⌊log₂(15)⌋` = **`3`** (arestas).
  - **Altura máxima:** `n - 1 = 15 - 1` = **`14`** (arestas, árvore degenerada).
- **b) Inserir `28` na AVL (`FE = h(dir) - h(esq)`):**
  - `28 < 40` (esq `20`), `28 > 20` (dir `30`), `28 < 30` (entra como **filho esquerdo de `30`**!).
  - Fatores de equilíbrio após inserir `28`: `30` fica com `FE = -1`; `20` fica com `FE = +1` (`h(esq 10)=0`, `h(dir 30->28)=1`); **`40` fica desequilibrado com `FE = -2`** (`h(esq 20)=2`, `h(dir 50)=0`)!
  - Como `FE(40) = -2` e o seu filho esquerdo `20` tem `FE(20) = +1` (sinais opostos → ziguezague **Esquerda-Direita**), aplica-se uma **Rotação Dupla Esquerda-Direita**:
    1. **Passo 1 — Rotação Simples à Esquerda no filho esquerdo (`20`):** `30` sobe a filho esquerdo de `40`; `20` desce para filho esquerdo de `30`; `28` (que era filho esq de `30`) passa a **filho direito de `20`**!
       ```text
             40 (-2)
            /  \
          30    50
         /
        20
       /  \
      10  28
       ```
    2. **Passo 2 — Rotação Simples à Direita na raiz (`40`):** `30` sobe a nova raiz global; `40` desce para filho direito de `30` (mantendo `50` à sua direita):
       ```text
               30 (0)
             /    \
           20      40
          /  \       \
        10   28      50
       ```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 4 (2,5 valores)</strong></summary>

- **a) Árvore inicial `[4, 9, 7, 14, 12, 10]` e inserção de `5`:**
  - Inicial: `4` raiz; filhos `9` (com `14, 12`) e `7` (com esq `10`).
  - `5` entra na próxima posição completa: **filho direito de `7`** (índice `6`): `[4, 9, 7, 14, 12, 10, 5]`.
  - *Bubble-up:* `5 < 7` (pai no índice `2`) → troca `5` com `7` (`[4, 9, 5, 14, 12, 10, 7]`). Compara com raiz `4`: `5 >= 4`, pára!
- **b) `removeMin()` sobre `[4, 9, 5, 14, 12, 10, 7]`:**
  - Sai `4`; última folha (`7`, índice `6`) sobe para a raiz: `[7, 9, 5, 14, 12, 10]`.
  - *Sink-down* de `7`: filhos são `9` e `5` → menor é **`5`** (`5 < 7`), troca `7` com `5` → `[5, 9, 7, 14, 12, 10]`.
  - Agora `7` (índice `2`) tem apenas filho esquerdo `10` (`10 >= 7`), pára!
  - **Array final:** **`[5, 9, 7, 14, 12, 10]`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 5 (3,0 valores)</strong></summary>

- **a) Travessias a partir de `A` (vizinhos: `A:[B,C]`, `B:[A,C,D]`, `C:[A,B,D,E]`, `D:[B,C,E]`, `E:[C,D]`):**
  - **BFS:** **`A, B, C, D, E`**
  - **DFS:** `A → B → C → D → E` → **`A, B, C, D, E`** *(neste grafo coincidem!)*.
- **b) Dijkstra de `A` até `E`:**
  1. Fixa `A(0)` → `D[B]=2(A)`, `D[C]=5(A)`
  2. Fixa `B(2)` → `D[C] = min(5, 2+2) = 4(B)`, `D[D] = 2+6 = 8(B)`
  3. Fixa `C(4)` → `D[D] = min(8, 4+1) = 5(C)`, `D[E] = 4+4 = 8(C)`
  4. Fixa `D(5)` → `D[E] = min(8, 5+1) = 6(D)`
  5. Fixa `E(6)` → **Caminho mais curto:** **`A → B → C → D → E`**, **Custo = `6`**.
- **c) MST (`|V| - 1 = 4` arestas, Prim a partir de `A`):**
  1. `A - B (2)`
  2. `B - C (2)` *(evita `A-C(5)`)*
  3. `C - D (1)`
  4. `D - E (1)`
  - **Arestas MST:** **`{A-B (2), B-C (2), C-D (1), D-E (1)}`** | **Peso Total = `6`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 6 (2,0 valores)</strong></summary>

- **a)** Fator de carga `λ = n / t` (`n` elementos / `11` células). No Endereçamento Aberto deve manter-se `< 0.75` porque quando `λ` se aproxima de `1` formam-se longas sequências de colisão/agrupamento e o número médio de sondagens dispara drasticamente (degradando de `O(1)` para `O(n)`). Ao remover, não se pode colocar `null` porque quebraria a sequência de sondagem de chaves inseridas posteriormente que tinham colidido nessa posição (usa-se um marcador *tombstone* `REMOVIDO`).
- **b)** `ArrayOrderedList` mantém `int modCount` incrementado em cada `add` ou `remove`. Ao criar o `Iterator`, este copia `expectedModCount = modCount`; em cada `next()` verifica `if (modCount != expectedModCount)` e, se diferirem, lança imediatamente `ConcurrentModificationException` (*fail-fast*).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 7 (2,0 valores)</strong></summary>

```java
public static LinearNode<Integer> removerTodosMenores(LinearNode<Integer> head, int limite) {
    if (head == null) {
        return null; // Caso base
    }

    // Processa recursivamente o resto da lista primeiro
    LinearNode<Integer> restoFiltrado = removerTodosMenores(head.getNext(), limite);

    if (head.getElement() < limite) {
        // Descarta o nó atual devolvendo apenas o resto filtrado
        head.setNext(null);
        return restoFiltrado;
    } else {
        // Mantém o nó atual ligado ao resto filtrado
        head.setNext(restoFiltrado);
        return head;
    }
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 8 (2,0 valores)</strong></summary>

```java
public int contarFolhas() {
    return contarFolhasRec(this.root);
}

private int contarFolhasRec(BinaryTreeNode<T> node) {
    if (node == null) {
        return 0;
    }
    if (node.getLeft() == null && node.getRight() == null) {
        return 1; // É folha!
    }
    return contarFolhasRec(node.getLeft()) + contarFolhasRec(node.getRight());
}
```
- **Complexidade Temporal:** **`O(n)`** (visita cada nó da árvore exatamente uma vez). Espacial: `O(h)` na *Call Stack*.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Questão 9 (2,0 valores)</strong></summary>

- **a)** O ciclo externo executa `n` vezes (`i = 0 .. n-1`) e o ciclo interno duplica `j` (`1, 2, 4, ..., < n`), executando `⌈log₂ n⌉` vezes por cada `i`. Produto: **`O(n log n)`**.
- **b) `inverterQueue` com `StackADT`:**
```java
public static <T> void inverterQueue(QueueADT<T> fila) throws EmptyCollectionException {
    StackADT<T> pilhaAux = new LinkedStack<>();

    // 1. Retira da Queue (FIFO) e empilha na Stack
    while (!fila.isEmpty()) {
        pilhaAux.push(fila.dequeue());
    }

    // 2. Desempilha da Stack (LIFO -> ordem invertida!) de volta para a Queue
    while (!pilhaAux.isEmpty()) {
        fila.enqueue(pilhaAux.pop());
    }
}
```
</details>
