# Resolução e Critérios de Correção — Exame Modelo 2

- **Cotação Total:** 20,0 valores (**Grupo I — Teórica: 14,0 val.** | **Grupo II — Prática: 6,0 val.**)

---

## GRUPO I — Componente Teórica e Traçagem (14,0 valores)

### Questão 1 (1,5 valores)
- **a) (0,75 val.)**
  - **Lineares:** Elementos dispostos numa sequência onde cada elemento tem um único antecessor e sucessor (ex.: **Listas**, **Pilhas / Stacks**, **Filas / Queues**).
  - **Não lineares:** Elementos organizados de forma hierárquica, em rede ou por dispersão, sem sequência única (ex.: **Árvores Binárias / BST / AVL**, **Heaps**, **Grafos**, **Tabelas de Hash**).
- **b) (0,75 val.)** **Nós sentinela (*dummy nodes*)** são nós fictícios permanentes nas extremidades (`head` e/ou `tail`) sem dados válidos (`element == null`). Eliminam todos os casos especiais de fronteira (`if (front == null)` ou inserção/remoção no 1.º e último elemento), garantindo que qualquer operação ocorre sempre entre nós existentes e simplificando o código.

---

### Questão 2 (2,0 valores)
- **a) (1,00 val.)**
  - **Tempo:** `Merge Sort` é **`O(n log n)`** no melhor, médio e pior caso; `Quick Sort` é **`O(n log n)`** no melhor e médio caso, mas **`O(n²)`** no pior caso.
  - **Espaço:** `Merge Sort` exige **`O(n)`** de espaço auxiliar extra para fundir subarrays; `Quick Sort` é ***in-place***, gastando apenas **`O(log n)`** na pilha de chamadas recursivas.
  - **Estabilidade:** `Merge Sort` é **estável**; `Quick Sort` **não é estável**.
- **b) (1,00 val.)** `Quick Sort` cai em `O(n²)` quando o pivô escolhido é repetidamente o menor ou maior valor do subarray (partições `0` e `n - 1`). Usar `data[min]` provoca precisamente `O(n²)` sempre que os dados de entrada **já vêm ordenados** (ou inversamente ordenados). A **Mediana de Três** analisa `data[min]`, `data[(min+max)/2]` e `data[max]` e usa o valor intermédio (mediana) dos três como pivô, garantindo partições equilibradas em inputs ordenados.

---

### Questão 3 (2,0 valores)
- **a) (0,75 val.)** É usada a **Pilha de Execução (*Call Stack*)**, empilhando um *stack frame* (parâmetros, variáveis locais, endereço de retorno) por chamada. Riscos: esgotamento da memória da pilha (**`StackOverflowError`**), *overhead* de chamadas de função e recálculo exponencial de subproblemas repetidos.
- **b) (1,25 val.)**
  - **Árvore de `fib(4)` (0,60v):** `fib(4)` chama `fib(3)` [`fib(2)` (`fib(1)`, `fib(0)`) + `fib(1)`] e `fib(2)` [`fib(1)`, `fib(0)`] = `3` (total de 9 chamadas!).
  - **Porquê exponencial (0,35v):** Subproblemas idênticos (`fib(2)`, `fib(1)`) são recalculados repetidamente do zero nos dois ramos da árvore (`O(2ⁿ)`).
  - **Torres de Hanói para `N = 4` (0,30v):** `2⁴ - 1` = **`15` movimentos**.

---

### Questão 4 (2,5 valores)
- **a) (0,75 val.)** A BST tem **ordem total esquerda-direita** (`esq < nó <= dir`), enquanto a Heap tem apenas **ordem parcial vertical pai-filho** (`pai <= filhos` na MinHeap, sem ordem entre irmãos) aliada à **completude estrutural obrigatória**. Num **array**, por ser sempre completa, uma Heap ocupa posições contíguas `0 .. n-1` sem buracos `null` e navega entre pai `(i-1)/2` e filhos `2i+1, 2i+2` em `O(1)` sem gastar memória com 3 ponteiros por nó.
- **b) (1,00 val.) Construção da `MinHeap` com `22, 14, 8, 19, 5, 11, 3`:**
  1. `22`: `[22]`
  2. `14`: sobe acima de `22` → `[14, 22]`
  3. `8`: entra à dir de `14`, sobe acima de `14` → `[8, 22, 14]`
  4. `19`: entra à esq de `22`, `19 < 22` troca com `22` → `[8, 19, 14, 22]`
  5. `5`: entra à dir de `19`, `5 < 19` (troca) e `5 < 8` (troca) → `[5, 8, 14, 22, 19]`
  6. `11`: entra à esq de `14`, `11 < 14` (troca), `11 >= 5` → `[5, 8, 11, 22, 19, 14]`
  7. `3`: entra à dir de `11`, `3 < 11` (troca) e `3 < 5` (troca) → **Final: `[3, 8, 5, 22, 19, 14, 11]`**
     ```text
               3
            /     \
           8       5
          / \     / \
        22  19   14  11
     ```
- **c) (0,75 val.) Duas operações `removeMin()`:**
  - **1.º `removeMin()` (sai `3`):** Última folha `11` sobe à raiz `[11, 8, 5, 22, 19, 14]`. Menor filho de `11` é `5` → troca `11` com `5` (`[5, 8, 11, 22, 19, 14]`); `11` tem filho único esq `14 >= 11`, pára!
  - **2.º `removeMin()` (sai `5`):** Última folha `14` sobe à raiz `[14, 8, 11, 22, 19]`. Menor filho de `14` é `8` → troca `14` com `8` (`[8, 14, 11, 22, 19]`); filhos de `14` são `22` e `19` (`>= 14`), pára!
  - **MinHeap resultante:** **`[8, 14, 11, 22, 19]`** (`8` raiz; esq `14` com `22, 19`; dir `11`).

---

### Questão 5 (2,0 valores)
- **a) (1,00 val.) BST após inserir `50, 25, 75, 12, 37, 60, 85, 30, 42`:**
  ```text
              50
           /      \
         25        75
        /  \      /  \
      12   37    60  85
          /  \
         30  42
  ```
  - **Pós-ordem (`Esq -> Dir -> Raiz`):** **`12, 30, 42, 37, 25, 60, 85, 75, 50`**.
- **b) (1,00 val.) Remover `25` (nó com 2 filhos: `12` e `37`):**
  - Procura-se o **sucessor *in-order*** de `25` (menor nó da sua subárvore direita `37`): desce à esquerda de `37` e encontra **`30`** (que é folha).
  - **`30` substitui `25`** (herdando `12` à esquerda e `37` à direita, enquanto `37` fica com `left = null` e `right = 42`):
  ```text
              50
           /      \
         30        75
        /  \      /  \
      12   37    60  85
             \
             42
  ```

---

### Questão 6 (2,5 valores)
- **a) (1,25 val.) Dijkstra de `S` até `T`:**

| Passo (Fixado) | `D[S]` | `D[A]` | `D[B]` | `D[C]` | `D[D]` | `D[T]` | Relaxamentos |
|---|---|---|---|---|---|---|---|
| **Inicial** | **`0 (-)`** | `∞` | `∞` | `∞` | `∞` | `∞` | — |
| **1. Fixa `S (0)`** | *fixo* | **`3 (S)`** | `5 (S)` | `∞` | `6 (S)` | `∞` | `A:3, B:5, D:6` |
| **2. Fixa `A (3)`** | *fixo* | *fixo* | `5 (S)` | `7 (A)` | **`4 (A)`** | `∞` | `C: 3+4=7`, `D: 3+1=4 < 6`! |
| **3. Fixa `D (4)`** | *fixo* | *fixo* | `5 (S)` *(4+2=6)* | **`6 (D)`** | *fixo* | `11 (D)` | `C: 4+2=6 < 7`!, `T: 4+7=11` |
| **4. Fixa `B (5)`** | *fixo* | *fixo* | *fixo* | **`6 (D)`** | *fixo* | `11 (D)` | *(S e D já fixos)* |
| **5. Fixa `C (6)`** | *fixo* | *fixo* | *fixo* | *fixo* | *fixo* | **`11 (D ou C)`** | `T: 6+5 = 11` *(empate com `11`!)* |
| **6. Fixa `T (11)`** | *fixo* | *fixo* | *fixo* | *fixo* | *fixo* | *fixo* | Fim! |

  - **Caminho mais curto de `S` a `T`:** **`S → A → D → T`** (`3 + 1 + 7 = 11`) *(ou equivalentemente **`S → A → D → C → T`**, `3 + 1 + 2 + 5 = 11` — ambos com **custo mínimo `11`**!)*.
- **b) (0,75 val.) MST (`|V| - 1 = 5` arestas, Prim a partir de `S`):**
  1. `S - A (3)` → `{S, A}`
  2. `A - D (1)` → `{S, A, D}`
  3. `D - B (2)` *(ou `D - C (2)`)* → `{S, A, D, B}`
  4. `D - C (2)` → `{S, A, D, B, C}`
  5. `C - T (5)` *(menor que `D-T(7)`)* → `{S, A, D, B, C, T}`
  - **Arestas MST:** **`{S-A (3), A-D (1), D-B (2), D-C (2), C-T (5)}`** | **Peso Total = `13`**.
- **c) (0,50 val.)** Dijkstra é ganancioso e fecha definitivamente o vértice `u` com menor `D[u]` provisório assumindo que somar novas arestas nunca pode diminuir o custo acumulado; se houver uma aresta negativa mais à frente, um caminho inicialmente mais caro pode subtrair peso e tornar-se menor que `D[u]` depois de `u` já estar fechado e não voltar a ser reavaliado.

---

### Questão 7 (1,5 valores)
- **a) (0,75 val.)** A lista incrementa `modCount` em qualquer mutação estrutural (`add`/`remove`). O iterador guarda `expectedModCount = modCount` na criação e compara-os no início de `next()`/`remove()`: se `modCount != expectedModCount`, lança imediatamente **`ConcurrentModificationException`**.
- **b) (0,75 val.)** `okToRemove` impede que `iterator.remove()` seja chamado antes do primeiro `next()` ou duas vezes seguidas sem um `next()` pelo meio (lançando `IllegalStateException`). Na `DoubleLinkedList`, como o iterador já tem o ponteiro para o nó a remover, basta religar `prev` e `next` em **`O(1)`**, enquanto na `ArrayList` é obrigatório deslocar todos os elementos seguintes uma posição para a esquerda (**`O(n)`**).

---

## GRUPO II — Componente Prática / Código Java (6,0 valores)

### Questão 8 (2,0 valores)
```java
public void adicionarOrdenado(T elem) {
    if (elem == null) {
        throw new IllegalArgumentException("Elemento não pode ser null.");
    }
    this.front = inserirOrdenadoRec(this.front, elem);
    this.count++;
}

private LinearNode<T> inserirOrdenadoRec(LinearNode<T> atual, T elem) {
    // Caso base: chegou ao fim da lista OU encontrou o 1.º nó maior/igual a elem!
    if (atual == null || elem.compareTo(atual.getElement()) <= 0) {
        LinearNode<T> novo = new LinearNode<>(elem);
        novo.setNext(atual);
        return novo; // novo passa a ser a cabeça desta sublista!
    }

    // Passo recursivo: insere na sublista seguinte e religa atual.next
    atual.setNext(inserirOrdenadoRec(atual.getNext(), elem));
    return atual;
}
```

---

### Questão 9 (2,0 valores)
- **a) (0,75 val.)**
  - Existem `n / 2` iterações em que `i` é **par**, e em cada uma delas o primeiro ciclo interno executa `n` passos → `(n / 2) × n = n² / 2` passos.
  - Existem `n / 2` iterações em que `i` é **ímpar**, e em cada uma delas o segundo ciclo interno duplica `k` (`log₂ n` passos) → `(n / 2) × log₂(n)` passos.
  - Soma total: `T(n) = (1/2)n² + (1/2)n log₂(n)`. Como `n²` domina `n log₂(n)`, a complexidade assintótica é **`O(n²)`**!
- **b) (1,25 val.) `dequeue()` e `expandCapacity()` em `CircularArrayQueue<T>`:**
```java
public T dequeue() throws EmptyCollectionException {
    if (count == 0) {
        throw new EmptyCollectionException("A Queue está vazia.");
    }
    T removed = queue[front];
    queue[front] = null; // limpeza para GC
    front = (front + 1) % queue.length;
    count--;
    return removed;
}

@SuppressWarnings("unchecked")
private void expandCapacity() {
    T[] larger = (T[]) (new Object[queue.length * 2]);
    for (int i = 0; i < count; i++) {
        larger[i] = queue[front];
        front = (front + 1) % queue.length;
    }
    front = 0;
    rear = count;
    queue = larger;
}
```

---

### Questão 10 (2,0 valores)
- **a) (0,75 val.)** Multiplicar pelo primo faz a **posição/ordem dos caracteres pesar**, evitando que anagramas (ex.: `"ator"` e `"rota"`) produzam sempre colisão:
```java
public static int hashString(String s, int tamTabela) {
    int hash = 0;
    for (int i = 0; i < s.length(); i++) {
        hash = (hash * 151 + s.charAt(i)) % tamTabela;
    }
    return hash;
}
```
- **b) (1,25 val.) Inserção com Hash Duplo:**
```java
public boolean inserirHashDuplo(int chave) {
    int t = tabela.length;
    int absKey = Math.abs(chave);
    int f = absKey % t;
    int g = 1 + (absKey % (t - 2)); // garantidamente em [1 .. t-2], logo != 0 e coprimo com t primo!

    for (int i = 0; i < t; i++) {
        int idx = (f + i * g) % t;
        if (tabela[idx] == null) {
            tabela[idx] = chave;
            return true;
        }
        if (tabela[idx] == chave) {
            return true; // Chave já existe
        }
    }
    return false; // Tabela completamente cheia
}
```
