# Resolução e Critérios de Correção — Exame Modelo 2

- **Cotação Total:** 20,0 valores (**PARTE 1 [Q1–Q7]: 14,0 val.** | **PARTE 2 [Q1–Q3]: 6,0 val.**)

---

## PARTE 1 (14,0 valores)

### 1. (1,5 valores — 0,10 val. por célula correta)

| Operação | Lista simplesmente ligada ordenada *(sem `rear`)* | `ArrayOrderedList` | Lista duplamente ligada ordenada *(`front` + `rear`)* |
|---|---|---|---|
| **Encontrar o menor elemento** | **`O(1)`** | **`O(1)`** | **`O(1)`** |
| **Encontrar o maior elemento** | **`O(n)`** | **`O(1)`** | **`O(1)`** |
| **Pesquisar por um determinado elemento** | **`O(n)`** | **`O(log n)`** *(pesquisa binária)* | **`O(n)`** |
| **Remover elemento (sem custo de encontrar)** | **`O(n)`** *(achar anterior)* | **`O(n)`** *(deslocamentos)* | **`O(1)`** *(religar `prev`/`next`)* |
| **Inserir novo elemento mantendo ordem** | **`O(n)`** *(procurar posição)* | **`O(n)`** *(deslocamentos)* | **`O(n)`** *(procurar posição)* |

---

### 2. (2,0 valores)
- **Quando ocorre `O(n²)` e porquê (1,25 val.):** Com `partitionelement = data[min]`, o `Quicksort` cai no pior caso **`O(n²)`** sempre que o array de entrada **já está ordenado** (crescente ou decrescente). Em cada chamada recursiva, o pivô `data[min]` é o menor (ou maior) elemento de todos, dividindo o problema em duas partições totalmente desequilibradas de tamanhos `0` e `n - 1` (`n` níveis de recursão com `O(n)` comparações por nível → `(n-1) + (n-2) + ... + 1 = O(n²)`).
- **Solução Mediana de Três (0,75 val.):** Compara `data[min]`, `data[(min + max) / 2]` e `data[max]` e escolhe o **valor mediano** entre os três como pivô. Num array ordenado (ou inverso), essa mediana é exatamente o elemento central, garantindo partições equilibradas `n/2` e `n/2` (`O(n log n)`).

---

### 3. (2,0 valores)
O ADT mais apropriado é uma **Árvore Binária de Pesquisa Auto-Balanceada (`Árvore AVL`)**.
- **Justificação:** Garante inserções, remoções e pesquisas em tempo **`O(log n)` no pior caso** (muito mais eficiente para inserções/remoções constantes do que o `O(n)` de uma `OrderedList`, e sem o risco de degenerar em `O(n)` como uma BST simples), permitindo ainda listar todos os imóveis por ordem crescente de preço em **`O(n)`** através de uma travessia **em-ordem (`In-Order`)** (algo que nem uma Tabela de Hash nem uma Heap permitem fazer diretamente em `O(n)`).

---

### 4. (2,0 valores — 0,50 val. por alínea)
- **a) Nº máximo de nós numa árvore binária de altura `d`:** **`2^(d + 1) - 1`**
- **b) Nº mínimo de nós numa árvore binária de altura `d`:** **`d + 1`**
- **c) Altura máxima de uma árvore binária com `n` nós:** **`n - 1`**
- **d) Altura mínima de uma árvore binária com `n` nós:** **`⌊log₂(n)⌋`** *(ou `⌈log₂(n + 1)⌉ - 1`)*

---

### 5. (2,0 valores)
- Raiz = 1.º da Pré-ordem = **`M`**.
- Na Em-ordem (`B E K | M | D P R W`), esquerda de `M` é `{B, E, K}` (com Pré `E B K` → raiz `E`, esq `B`, dir `K`) e direita de `M` é `{D, P, R, W}` (com Pré `R P D W` → raiz `R`, esq `{D, P}` [Pré `P D` → raiz `P` com filho esq `D`], dir `W`):
```text
            M
          /   \
         E     R
        / \   / \
       B   K P   W
            /
           D
```

---

### 6. (2,0 valores — 1,0 val. por cada remoção)
- **1.ª remoção (`removeMin()` — sai `4`):**
  1. A última folha (`19`) sobe para a raiz: raiz `19`, filhos `7` e `11` (`12` fica só com filho esq `25`).
  2. *Sink-down* de `19`: menor filho entre `7` e `11` é **`7`** (`7 < 19`) → troca `19` com `7`.
  3. Agora os filhos de `19` são `12` e `9` → menor é **`9`** (`9 < 19`) → troca `19` com `9` (`9` não tinha filhos, pára):
     ```text
                 7
              /     \
             9       11
            / \     /  \
          12  19   16  14
         /
       25
     ```
- **2.ª remoção (`removeMin()` — sai `7`):**
  1. A nova última folha (`25`, filho esq de `12`) sobe para a raiz: raiz `25`, filhos `9` e `11` (`12` fica folha).
  2. *Sink-down* de `25`: menor filho entre `9` e `11` é **`9`** (`9 < 25`) → troca `25` com `9`.
  3. Filhos de `25` são `12` e `19` → menor é **`12`** (`12 < 25`) → troca `25` com `12` (folha, pára!):
     ```text
                 9
              /     \
            12       11
            / \     /  \
          25  19   16  14
     ```

---

### 7. (2,5 valores)
- **a) (0,85 val.) Grafo direcionado:** Vértices `{A, B, C, D, E}` com setas `A→B`, `A→D`, `B→C`, `B→E`, `C→A`, `C→D`, `D→E`.
- **b) (0,85 val.) Matriz de Adjacências (`5 × 5`):**

| | A | B | C | D | E |
|---|---|---|---|---|---|
| **A** | 0 | **1** | 0 | **1** | 0 |
| **B** | 0 | 0 | **1** | 0 | **1** |
| **C** | **1** | 0 | 0 | **1** | 0 |
| **D** | 0 | 0 | 0 | 0 | **1** |
| **E** | 0 | 0 | 0 | 0 | 0 |

- **c) (0,80 val.) Definição precisa de Árvore Geradora:** De um grafo não direcionado conexo `G = (V, E)`, uma árvore geradora é um **subgrafo conexo e acíclico (árvore) que contém todos os `|V|` vértices de `G`** (possuindo exatamente `|V| - 1` arestas).

---

## PARTE 2 (6,0 valores)

### 1) (2,0 valores)
Após `enqueue(e1)` e `enqueue(e2)`, `filaEnvio` (frente → fim) é **`[e1, e2]`**.
- **a) Execução com o código original:**
  - **`(1)` `despacharProxima()`:** Faz `dequeue()` retirando `e1` (`8.0 > 5.0`), e ao fazer `filaEnvio.enqueue(e1)` **coloca `e1` no FIM da fila**, atrás de `e2`! Devolve **`false`** | `filaEnvio.toString()` = **`[e2, e1]`**.
  - **`(2)` `despacharProxima()`:** Agora na frente está `e2` (`3.0 <= 5.0`)! Retira `e2`, adiciona a `enviadas` e devolve **`true`** | `filaEnvio.toString()` = **`[e1]`**.
  - **`(3)` `pesoTotalEmFila()`:** Soma apenas `e1` (`8.0` kg) → devolve **`8.0`** | `filaEnvio.toString()` = **`[e1]`**.
- **b) O que está errado e regra violada:** Numa `Queue` (FIFO), fazer `dequeue()` seguido de `enqueue(e)` **não repõe o elemento no início** — envia-o para a cauda! Isso viola simultaneamente *"nada muda na fila"* e a ordem estrita FIFO (*"a primeira encomenda a chegar tem obrigatoriamente de ser a primeira a ser despachada"*), permitindo que `e2` ultrapasse `e1`.
- **c) Correção em Java:**
```java
public boolean despacharProxima() throws EmptyCollectionException {
    Encomenda e = filaEnvio.first(); // Consulta a frente SEM remover!
    if (e.getPeso() > cargaMaximaDrone) {
        return false;                // Nada muda na fila!
    }
    filaEnvio.dequeue();             // Só remove quando vai efetivamente partir
    enviadas.addToRear(e);
    return true;
}
```
- **d) Com a implementação corrigida:**
  - **`(1)` devolve `false`**, **`(2)` devolve `false`** e **`(3)` devolve `11.0`** (`8.0 + 3.0 = 11.0`, mantendo sempre `filaEnvio = [e1, e2]`).
  - Para `e2` poder ser despachada, tem primeiro de chegar um drone com `cargaMaximaDrone >= 8.0` capaz de despachar `e1` da frente da fila.

---

### 2) (2,0 valores)
- **a) Algoritmo de `pesoTotalEmFila()` na Abordagem A (rotação completa na própria fila):**
  1. Guardar `int n = filaEnvio.size();` e inicializar `double soma = 0.0;`.
  2. Executar um ciclo `for (int i = 0; i < n; i++)`: fazer `Encomenda e = filaEnvio.dequeue();`, somar `soma += e.getPeso();` e voltar a inserir `filaEnvio.enqueue(e);`.
  3. Após exatamente `n` rotações, todos os elementos regressaram à **mesma posição original** `[e1, e2, ..., en]`! Devolver `soma`.
- **b) O que aconteceria com a Abordagem B (`Stack` auxiliar) sobre `[e1, e2, e3]`:**
  - Ao fazer `dequeue` e `push` na `Stack`: `e1` fica na base, `e2` no meio e `e3` no topo da `Stack`.
  - Ao fazer `pop` da `Stack` e `enqueue` na `filaEnvio`: entra primeiro `e3`, depois `e2`, depois `e1` → a fila fica **`[e3, e2, e1]` (completamente invertida!)**, destruindo a ordem de chegada FIFO das encomendas!
- **c) Complexidade na Abordagem A (com `LinkedQueue`):**
  - **Tempo no pior caso:** **`O(n)`** (`n` chamadas a `dequeue` `O(1)` + `n` chamadas a `enqueue` `O(1)`).
  - **Espaço auxiliar extra:** **`O(1)`** (apenas variáveis escalares `n`, `i`, `soma` e `e`, sem alocar nenhuma coleção extra!).

---

### 3) (2,0 valores)
- **a)** A **`BFS`** ignora os pesos das arestas e encontra o caminho com o **menor número de arestas (menos escalas intermédias)**, enquanto o algoritmo de **`Dijkstra`** encontra o caminho cuja **soma dos pesos das arestas (distância total em km)** é mínima.
- **b) Contraexemplo com 3 estações (`A, B, C`):**
  - Rota direta `A — C` com peso **`20` km** (1 aresta);
  - Rota com escala `A — B` (**`6` km**) e `B — C` (**`7` km**) (2 arestas, total **`13` km**).
  - A `BFS` escolheria a rota direta `A → C` (`20` km, por ter apenas 1 aresta), enquanto `Dijkstra` escolhe a rota ótima `A → B → C` (`13` km, poupando `7` km)!
