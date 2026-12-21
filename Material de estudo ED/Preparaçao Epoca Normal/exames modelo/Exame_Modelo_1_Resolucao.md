# Resolução e Critérios de Correção — Exame Modelo 1

- **Cotação Total:** 20,0 valores (**Grupo I — Teórica: 14,0 val.** | **Grupo II — Prática: 6,0 val.**)

---

## GRUPO I — Componente Teórica e Traçagem (14,0 valores)

### Questão 1 (2,0 valores)
- **a) (0,75 val.)**
  - **ADT (0,40v):** Modelo matemático/conceptual de dados definido exclusivamente pelo comportamento das suas operações públicas (interface — *o que faz*), abstraindo totalmente a estrutura física de armazenamento (*como faz*).
  - **Encapsulamento (0,35v):** Oculta os atributos internos (`private`/`protected`), impedindo que código externo corrompa os invariantes da estrutura (ex.: aceder ao meio de uma `Stack`) e permitindo substituir a implementação interna (ex.: `ArrayStack` por `LinkedStack`) sem alterar o código cliente.
- **b) (1,25 val.)**
  - **ADT mais apropriado (0,50v):** **Fila de Prioridade (`PriorityQueue`)** implementada internamente com uma **`MinHeap` baseada em array (`ArrayHeap<PriorityQueueNode<T>>`)**, onde cada nó guarda `(priority, order, element)` e desempata prioridades iguais por ordem crescente do contador sequencial `order` (FIFO).
  - **Comparação de complexidades com `OrderedList` (0,75v):**
    - Consultar próximo documento: `O(1)` em ambas (`findMin` / `first`).
    - Inserir novo documento e remover o mais urgente: na `PriorityQueue` (MinHeap) **ambos custam `O(log n)` garantido no pior caso**; numa `OrderedList`, inserir custa **`O(n)`** (procura sequencial na ligada ou deslocamento de elementos no array) e `removeFirst` numa `ArrayOrderedList` também custaria `O(n)`. Logo a MinHeap escala muito melhor.

---

### Questão 2 (2,0 valores)
- **a) (1,25 val. — 0,125v por célula ou 0,25v por linha correta):**

| Operação | `ArrayStack` | `CircularArrayQueue` | Simplesmente Ligada (`head`+`tail`, não ord.) | Duplamente Ligada Circular (`head`, ord. cresc.) |
|---|---|---|---|---|
| **Inserir** | **`O(1)`** | **`O(1)`** | **`O(1)`** *(em `tail`)* | **`O(n)`** *(procurar posição ordenada)* |
| **Menor / próximo a sair** | **`O(1)`** *(topo)* | **`O(1)`** *(`front`)* | — | **`O(1)`** *(está em `head`)* |
| **Maior elemento** | — | — | — | **`O(1)`** *(é `head.previous` por ser circular!)* |
| **Remover no fim (`removeLast`)** | — | — | **`O(n)`** *(achar penúltimo)* | **`O(1)`** *(via `head.previous.previous`)* |
| **Remover nó `p` já localizado** | — | — | **`O(n)`** *(achar anterior a `p`)* | **`O(1)`** *(religar `p.prev` e `p.next`)* |

- **b) (0,75 val.)** Num array circular cheio (`count == length`), a fila deu a volta (*wrap-around*), pelo que `front` pode estar a meio do array (ex.: índice `3`) com elementos mais recentes nos índices `0, 1, 2`. Se copiássemos `novo[i] = antigo[i]` para um array com o dobro da capacidade mantendo `front = 3` e `rear = 3`, abrir-se-iam células `null` vazias entre o fim do array antigo e o índice `0`, partindo a sequência lógica FIFO! É obrigatório copiar `count` elementos percorrendo modularmente a partir de `front` (`(front + 1) % antigo.length`) para `novo[0 .. count-1]` e redefinir `front = 0` e `rear = count`.

---

### Questão 3 (2,0 valores)
- **a) (0,50 val.)** Ignorando constantes e termos de menor ordem (`18n log₂ n` e `75`), o termo dominante para `n → ∞` é `4n²`, logo **`O(n²)`**.
- **b) (0,75 val.)**
  - **`Selection Sort`:** É **`O(n²)` tanto no melhor caso como no pior caso** (faz sempre `n(n-1)/2` comparações para procurar o mínimo, embora faça no máximo `n - 1` trocas).
  - **`Insertion Sort`:** É **`O(n²)` no pior caso** (ordem inversa), mas **`O(n)` no melhor caso** (dados já ordenados: faz apenas `n - 1` comparações e `0` deslocamentos).
  - *Conclusão:* Em listas **já ordenadas ou quase ordenadas**, o `Insertion Sort` supera drasticamente o `Selection Sort` (`O(n)` vs. `O(n²)`).
- **c) (0,75 val.)** A Pesquisa Binária exige aceder ao elemento central em `O(1)`. Numa lista ligada não há indexação direta: chegar ao nó do meio exige percorrer ponteiros (`n/2 + n/4 + n/8 + ... + 1 = n - 1` passos), degradando a complexidade para **`O(n)`** — igual à pesquisa linear mas com sobrecarga desnecessária.

---

### Questão 4 (2,0 valores)
- **a) (1,00 val.) Reconstrução:**
  - Raiz (1.º da Pré-ordem): **`P`**.
  - Na Em-ordem: esquerda de `P` = `{B, F, G, H, K}` (Pré: `F, B, H, G, K` → raiz `F`, esq `B`, dir `H` com filhos `G` e `K`); direita de `P` = `{R, T, Z}` (Pré: `T, R, Z` → raiz `T`, esq `R`, dir `Z`).
  ```text
            P
          /   \
         F     T
        / \   / \
       B   H R   Z
          / \
         G   K
  ```
- **b) (0,50 val.)**
  - **Pós-ordem (`Esq -> Dir -> Raiz`):** **`B, G, K, H, F, R, Z, T, P`** *(0,25v)*
  - **Nível-ordem:** **`P, F, T, B, H, R, Z, G, K`** *(0,25v)*
- **c) (0,50 val.)**
  - **Cheia?** **Não** (as folhas `B, R, Z` estão no nível 2, enquanto `G, K` estão no nível 3 — não estão todas ao mesmo nível; tem 9 nós e não `2⁴ - 1 = 15`).
  - **Completa?** **Não** (no último nível 3 existem filhos de `H` [`G, K`] enquanto `B`, que está à esquerda de `H` no nível 2, não tem filhos — o último nível não está preenchido da esquerda para a direita!).
  - **BST?** **Sim!** A sua travessia Em-ordem (`B, F, G, H, K, P, R, T, Z`) está estritamente ordenada por ordem alfabética crescente (em todos os nós `esq < nó < dir`).

---

### Questão 5 (2,0 valores)
- **a) (0,50 val.)** Usando `FE = h(dir) - h(esq)`: `36` é `> 30`, `< 45`, `< 38` → entra como **filho esquerdo de `38`**.
  - `FE(36) = 0`; `FE(38) = 0 - 1 = -1` (altura 1); `FE(60) = 0`; `FE(45) = 0 - 1 = -1` (altura 2); `FE(15) = 0`; **`FE(30) = 2 - 0 = +2` (desequilibrado!)**.
- **b) (1,50 val.)**
  - **Porquê rotação dupla (0,50v):** A raiz desequilibrada `30` pende para a direita (`FE = +2`), mas o seu filho direito `45` pende para a esquerda (`FE = -1`) — sinais opostos (ziguezague **Direita-Esquerda**). Uma rotação simples à esquerda em `30` apenas passaria o desequilíbrio para o lado oposto. É obrigatória uma **Rotação Dupla Direita-Esquerda**:
  - **Passo 1 — Rotação Simples à Direita no filho direito (`45`) (0,50v):** `38` sobe a filho direito de `30`; `36` mantém-se à esquerda de `38`; `45` desce para a direita de `38` (com `60` à direita de `45`):
    ```text
          30 (+2)
         /  \
       15    38 (+1)
            /  \
          36    45 (+1)
                  \
                  60
    ```
  - **Passo 2 — Rotação Simples à Esquerda na raiz (`30`) (0,50v):** `38` sobe a nova raiz global; `30` desce para a esquerda de `38` e adota `36` como seu filho direito!
    ```text
              38 (0)
            /    \
          30      45 (+1)
         /  \       \
       15   36      60
    ```

---

### Questão 6 (2,0 valores)
- **a) (0,75 val.)** Arestas direcionadas: `A→B, A→C, A→E, B→D, C→B, C→F, D→F, E→C`.
  - **Matriz de Adjacências (`6 × 6`):**
    - `A`: `[0, 1, 1, 0, 1, 0]`
    - `B`: `[0, 0, 0, 1, 0, 0]`
    - `C`: `[0, 1, 0, 0, 0, 1]`
    - `D`: `[0, 0, 0, 0, 0, 1]`
    - `E`: `[0, 0, 1, 0, 0, 0]`
    - `F`: `[0, 0, 0, 0, 0, 0]`
- **b) (1,25 val.)**
  1. **BFS a partir de `A` (0,60v):** `A` → enfileira `B, C, E` → de `B` enfileira `D` → de `C` enfileira `F` (`B` já visitado) → de `E` (`C` já visitado) → `D` (`F` já visitado) → `F` → **`A, B, C, E, D, F`**.
  2. **DFS a partir de `A` (0,65v):** `A` → menor vizinho `B` → `D` → `F` (sem saídas, *backtrack* até `A`) → próximo vizinho de `A` não visitado: `C` (`B` e `F` já visitados, *backtrack* a `A`) → próximo vizinho de `A`: `E` (`C` já visitado, fim) → **`A, B, D, F, C, E`**.

---

### Questão 7 (2,0 valores)
- **a) (1,00 val.)**
  - `λ = n / t` (nº elementos / tamanho da tabela).
  - Tamanho `t` **primo** evita fatores comuns com regularidades das chaves, espalhando uniformemente os restos `k mod t` por todos os *buckets*.
  - **Encadeamento:** listas ligadas em cada *bucket* (aceita `λ > 1`, memória extra em ponteiros); **Endereçamento Aberto:** todos os elementos vivem nas células do array (`λ <= 1`, sondando posições alternativas em caso de colisão).
- **b) (1,00 val.)** Inserções em `t = 7` com Sondagem Linear (`h(k) = k mod 7`):
  - `14 mod 7 = 0` → `T[0] = 14`
  - `23 mod 7 = 2` → `T[2] = 23`
  - `7 mod 7 = 0` (colide em `0`) → `T[1] = 7` *(une os blocos `[0..1]` e `[2]`, formando um bloco contíguo `[0..2]`!)*
  - `30 mod 7 = 2` (colide em `2`) → `T[3] = 30` *(alarga o bloco contíguo para `[0..3]`!)*
  - `21 mod 7 = 0` (colide em `0, 1, 2, 3`!) → `T[4] = 21`.
  - **Tabela final:** `[0: 14, 1: 7, 2: 23, 3: 30, 4: 21, 5: _, 6: _]`. O **agrupamento primário** vê-se na fusão das zonas de colisão de `0` e `2` num único aglomerado `[0..4]`, obrigando `21` a fazer 5 sondagens!

---

## GRUPO II — Componente Prática / Código Java (6,0 valores)

### Questão 8 (2,0 valores)
- *Critérios:* Tratar lista vazia / `target == null` (0,25v); remover ocorrências consecutivas na cabeça `front` (0,60v); remover ocorrências consecutivas no meio/fim sem avançar `previous` indevidamente quando remove! (0,85v); atualizar `count` e retornar total removido (0,30v).

```java
public int removerTodasOcorrencias(T target) {
    if (front == null || target == null) {
        return 0;
    }

    int removidos = 0;

    // 1. Remover todas as ocorrências que estejam logo na cabeça (front)
    while (front != null && target.equals(front.getElement())) {
        LinearNode<T> temp = front;
        front = front.getNext();
        temp.setNext(null);
        count--;
        removidos++;
    }

    // 2. Percorrer o resto da lista (garantidamente front == null ou front != target)
    LinearNode<T> previous = front;
    LinearNode<T> current = (front != null) ? front.getNext() : null;

    while (current != null) {
        if (target.equals(current.getElement())) {
            // Salta current; previous NÃO avança pois o próximo também pode ser igual a target!
            LinearNode<T> temp = current;
            previous.setNext(current.getNext());
            current = current.getNext();
            temp.setNext(null);
            count--;
            removidos++;
        } else {
            previous = current;
            current = current.getNext();
        }
    }

    return removidos;
}
```

---

### Questão 9 (2,0 valores)
- *Critérios:* Uso correto de `StackADT<Integer>` (0,30v); ordem correta dos operandos `op2 = pop(), op1 = pop()` na subtração e divisão! (0,80v); validação de operandos insuficientes e tamanho final `== 1` (0,60v); parsing e operações (0,30v).

```java
public static int avaliarPostfix(String expr) throws EmptyCollectionException {
    if (expr == null || expr.trim().isEmpty()) {
        throw new IllegalArgumentException("Expressão vazia.");
    }

    StackADT<Integer> stack = new LinkedStack<>();
    String[] tokens = expr.trim().split("\\s+");

    for (String token : tokens) {
        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes para o operador: " + token);
            }
            int op2 = stack.pop(); // 1.º pop é o operando DIREITO!
            int op1 = stack.pop(); // 2.º pop é o operando ESQUERDO!

            switch (token) {
                case "+": stack.push(op1 + op2); break;
                case "-": stack.push(op1 - op2); break;
                case "*": stack.push(op1 * op2); break;
                case "/": stack.push(op1 / op2); break;
            }
        } else {
            stack.push(Integer.parseInt(token));
        }
    }

    if (stack.size() != 1) {
        throw new IllegalArgumentException("Expressão Postfix mal formada: sobraram operandos.");
    }

    return stack.pop();
}
```

---

### Questão 10 (2,0 valores)
- **a) (1,25 val.) Cálculo recursivo da altura (em arestas):**
```java
public int altura() {
    return alturaRec(this.root);
}

private int alturaRec(BinaryTreeNode<T> node) {
    if (node == null) {
        return -1; // Árvore vazia = -1; folha vai dar 1 + max(-1, -1) = 0!
    }
    int altEsq = alturaRec(node.getLeft());
    int altDir = alturaRec(node.getRight());
    return 1 + Math.max(altEsq, altDir);
}
```
- **b) (0,75 val.) `findMax()` iterativo numa BST:**
```java
public T findMax() throws EmptyCollectionException {
    if (isEmpty()) { // ou root == null
        throw new EmptyCollectionException("A BST está vazia.");
    }
    BinaryTreeNode<T> current = this.root;
    while (current.getRight() != null) {
        current = current.getRight();
    }
    return current.getElement();
}
```
  - **Complexidade:** **`O(log n)`** numa BST equilibrada; **`O(n)`** no pior caso (BST degenerada à direita).
