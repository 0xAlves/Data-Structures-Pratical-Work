# Resolução e Critérios de Correção — Exame Modelo 3

- **Cotação Total:** 20,0 valores (**Grupo I — Teórica: 14,0 val.** | **Grupo II — Prática: 6,0 val.**)

---

## GRUPO I — Componente Teórica e Traçagem (14,0 valores)

### Questão 1 (2,0 valores)
- **a) (0,65 val.) Árvore Geral (*General Tree* / árvore `n`-ária):** Modela naturalmente relações hierárquicas pai-filhos sem ciclos onde cada nó (diretoria) pode ter um número variável e ilimitado de descendentes diretos (ao contrário de uma árvore binária restrita a 2 filhos).
- **b) (0,65 val.) Pilha (`StackADT`):** Cada `<tag>` aberta é empilhada (`push` `O(1)`); como a última etiqueta aberta tem obrigatoriamente de ser a primeira a fechar (**LIFO**), ao ler `</tag>` faz-se `pop()` `O(1)` e confirma-se se o nome coincide e se no final a pilha fica vazia (tempo total `O(n)`).
- **c) (0,70 val.)**
  - **Pesquisa exata por NIF:** **Tabela de Hash** (`O(1)` médio para inserir/pesquisar/remover por chave única, máxima velocidade sem necessidade de ordem).
  - **Agenda ordenada por apelido:** **Árvore Binária de Pesquisa Auto-Balanceada (`Árvore AVL`)**, pois mantém os elementos ordenados permitindo inserções/remoções/pesquisas em `O(log n)` garantido e listagem alfabética completa em `O(n)` via travessia *in-order* (numa Tabela de Hash não há ordem alfabética!).

---

### Questão 2 (2,0 valores)
- **a) (1,00 val. — 0,25v por fórmula):**
  1. Altura `h` (em arestas, 1 nó → `h = 0`): **Máximo de nós = `2^(h + 1) - 1`**; **Mínimo de nós = `h + 1`**.
  2. Com `n` nós: **Altura máxima = `n - 1`** (degenerada); **Altura mínima = `⌊log₂(n)⌋`**.
- **b) (1,00 val.) Diagnóstico da `MinHeap` em estado intermédio:**
  1. **(0,50v)** O único par que viola a propriedade `pai <= filho` é **`15` (pai) e `9` (filho esquerdo)**, pois `15 > 9`!
     - **Operação a decorrer:** **`addElement(9)`**? Não! Repare que `9` não é a última folha (depois de `9` ainda existem `18` e `11`), nem `9` poderia ter vindo da última folha por *bubble-up* deixando `18` e `11` intactos à direita! Na verdade, **`15` estava na raiz? Não, a raiz é `4` (`4 < 7, 4 < 9`)!** Como pode `15` estar no nível 1 com filhos `9` e `18`, enquanto `11` é a última folha?
     - Vejamos: durante **`addElement`**, o elemento novo começa na última folha (`11`, filho esq de `7` — não passa pelo ramo esquerdo `15`!). E durante **`removeMin`**, o elemento substituto começa na raiz (`4` já é `< 9` e `< 7`)... **Espere:** e se a operação for **`addElement` quando a árvore tinha apenas 3 nós?** Não, já tem 6 nós! Então como chegou `9` a filho esquerdo de `15`?
     - **Análise exata:** Se um novo valor foi inserido ou se a chave foi alterada? Nas operações padrão de `MinHeap` (`addElement` e `removeMin`):
       - Se estava a decorrer **`removeMin()`** numa árvore cujo mínimo anterior (ex.: `2`) estava na raiz e a antiga última folha era **`15`** (filho direito de `7` numa árvore de 7 nós!):
         1. Raiz antiga `2` foi removida e substituída pela última folha **`15`** (que estava à direita de `7`, ficando a árvore com 6 nós e `15` na raiz!);
         2. No 1.º passo do *heapifyRemove (sink-down)*, `15` na raiz comparou os seus filhos **`4` (à esquerda)** e **`7` (à direita)** → o menor era **`4`**, logo **`15` trocou com `4`**, descendo `15` para o lugar do `4` (filho esquerdo da raiz), **exatamente a fotografia do enunciado**! Falta apenas o 2.º passo do *sink-down* (`15` trocar com o seu menor filho `9`)!
  2. **(0,50v) Árvores antes e depois de `removeMin()`:**
     ```text
     Antes de removeMin() (7 nós):     Estado Intermédio (foto):     Após concluir removeMin():
                 2                                 4                             4
               /   \                             /   \                         /   \
              4     7                           15    7                       9     7
             / \   / \                         /  \  /                       / \   /
            9  18 11 15                       9  18 11                      15 18 11
     ```
     *(Nota de correção: aceita-se qualquer valor `< 4`, ex. `1`, `2` ou `3`, para a raiz original removida!).*

---

### Questão 3 (2,5 valores)
- **a) (0,75 val.)** Uma BST tradicional não faz rotações nem guarda alturas, mas no pior caso (inserção ordenada) degenera numa lista ligada com operações **`O(n)`**. Uma **Árvore AVL** guarda a altura/fator de equilíbrio em cada nó e executa rotações `O(1)` quando `|FE| == 2`, garantindo altura estrita `O(log n)` e complexidade **`O(log n)` no pior caso** para pesquisa, inserção e remoção.
- **b.1) (1,00 val.) Inserir `20` (`FE = h(dir) - h(esq)`):**
  - `20` entra à **direita de `18`**.
  - Fatores: `FE(18) = +1`; `FE(10) = 2 - 0 = +1`? Não: subárvore esq de `10` (`5`) tem `h = 0` (1 nível), subárvore dir de `10` (`18 -> 20`) tem `h = 1` (2 níveis) → `FE(10) = 1 - 0 = +1` (altura de `10` passa a `2`).
  - Na raiz **`25`**: subárvore esq (`10`) tem altura `2` (3 níveis), subárvore dir (`35`) tem altura `0` (1 nível) → **`FE(25) = 0 - 2 = -2` (desequilibrado!)**.
  - Como **`FE(25) = -2`** e **`FE(10) = +1`** (sinais opostos: Esquerda-Direita), aplica-se **Rotação Dupla Esquerda-Direita**:
    1. **Passo 1 — Rotação à Esquerda em `10`:** `18` sobe a filho esquerdo de `25`, `10` desce para a esquerda de `18` (com `5` à esquerda de `10`), e `20` fica à direita de `18`:
       ```text
             25 (-2)
            /  \
          18    35
         /  \
        10  20
       /
      5
       ```
    2. **Passo 2 — Rotação à Direita em `25`:** `18` sobe a nova raiz global, `25` desce para a direita de `18` e adota `20` como seu filho esquerdo!
       ```text
               18 (0)
             /    \
           10      25 (0)
          /       /  \
         5       20  35
       ```
- **b.2) (0,75 val.) Remover `35` da árvore original:**
  - Sem `35`, a raiz `25` fica sem filho direito e com subárvore esquerda `10` (filhos `5` e `18`) de altura `1` → **`FE(25) = -1 - 1 = -2`** (2 níveis à esq vs. 0 à dir), enquanto **`FE(10) = 0`** (`h(5)=0, h(18)=0`).
  - Como `FE(25) = -2` e `FE(10) <= 0` (`0`), basta uma **Rotação Simples à Direita em `25`**: `10` sobe a nova raiz, `5` mantém-se à esquerda de `10`, `25` desce para a direita de `10`, e **`18` (antigo filho direito de `10`) passa para filho esquerdo de `25`**:
    ```text
           10 (+1)
          /  \
         5    25 (-1)
             /
            18
    ```

---

### Questão 4 (2,5 valores)
- **a) (1,00 val.)**
  - **Matriz de Adjacências:** Espaço **`Θ(|V|²)`**; Travessia BFS/DFS **`Θ(|V|²)`** (para cada vértice visitado tem de varrer as `|V|` colunas da sua linha).
  - **Lista de Adjacências:** Espaço **`O(|V| + |E|)`** (`max(Θ(|V|), Θ(|E|))`); Travessia BFS/DFS **`O(|V| + |E|)`** (percorre apenas as arestas efetivamente existentes).
- **b) (1,50 val.)**
  1. **FALSA (0,75v):** A primeira metade é **verdadeira** (num array crescente, como `2i+1 > i` e `2i+2 > i`, tem-se sempre `A[i] < A[2i+1] < A[2i+2]`, logo é uma MinHeap válida), mas a **segunda metade é falsa**! Contraexemplo: `[2, 9, 5]` é uma MinHeap perfeitamente válida (`2 <= 9` e `2 <= 5`), mas o array **não** está ordenado por ordem crescente (`9 > 5`).
  2. **FALSA (0,75v):** Pesos individuais distintos não impedem que duas somas de caminhos diferentes empatem! Contraexemplo: arestas `A-B (6)`, `A-C (2)` e `C-B (4)` — os pesos `{2, 4, 6}` são todos positivos e distintos, mas tanto `A → B` (`6`) como `A → C → B` (`2 + 4 = 6`) são caminhos mais curtos de custo `6`!

---

### Questão 5 (2,5 valores)
- **a) (1,25 val.) Hash Duplo em `t = 11` (`f(k) = k mod 11`, `g(k) = 7 - (k mod 7)`):**
  1. **`22`:** `f(22) = 0` → livre → **`T[0] = 22`**
  2. **`33`:** `f(33) = 0` (colide!) → `g(33) = 7 - (33 mod 7) = 7 - 5 = 2` → `(0 + 1·2) mod 11 = 2` → livre → **`T[2] = 33`**
  3. **`15`:** `f(15) = 4` → livre → **`T[4] = 15`**
  4. **`26`:** `f(26) = 4` (colide!) → `g(26) = 7 - (26 mod 7) = 7 - 5 = 2` → `(4 + 1·2) mod 11 = 6` → livre → **`T[6] = 26`**
  5. **`44`:** `f(44) = 0` (colide em `0` [`22`]) → `g(44) = 7 - (44 mod 7) = 7 - 2 = 5`:
     - `i = 1`: `(0 + 5) mod 11 = 5` → livre! *(Note-se: se `44` tivesse `g = 2`, teria passado por `T[2]` [`33`] e ido para `T[4]`->`T[6]`->`T[8]`; aqui com `g(44)=5` vai direto para `T[5]`; se inseríssemos por ex. `55` com `f(55)=0, g(55)=7-6=1` iria para `T[1]`, ou uma chave `k=77` com `f(77)=0, g(77)=7-0=7` iria para `T[7]`; e uma chave como `k=99`: `f(99)=0, g(99)=7-1=6` -> `T[6]` ocupado -> `T[1]`)*. Logo **`T[5] = 44`**.
  - **Tabela Final:** **`[0: 22, 1: _, 2: 33, 3: _, 4: 15, 5: 44, 6: 26, 7: _, 8: _, 9: _, 10: _]`**.
- **b) (0,75 val.)** Para qualquer chave `X` cuja sequência de sondagem tenha colidido na célula de `33` (`T[2]`) antes de ser guardada mais à frente (por ex., uma chave com `f=0, g=2` que tenha batido em `T[0]=22`, batido em `T[2]=33`, `T[4]=15`, `T[6]=26` e ficado em `T[8]` — ou caso `44` tivesse passado por `T[2]` numa sondagem linear): se ao remover `33` puséssemos `T[2] = null`, uma pesquisa posterior encontraria `null` em `T[2]`, **interromperia prematuramente a sondagem** e responderia erradamente que a chave seguinte não existe! Com um ***tombstone* (`REMOVIDO`)**, a pesquisa ignora a marca `REMOVIDO` e continua a sondar até encontrar a chave ou um `null` verdadeiro (enquanto uma futura inserção pode reutilizar `T[2]`).
- **c) (0,50 val.)** Porque o índice de cada chave depende da operação `k mod t`: ao mudar `t` (ex.: de `11` para `23`), `k mod 23` dá um índice completamente diferente de `k mod 11`. Sem recalcular o hash (*rehashing*), as pesquisas futuras iriam procurar em `k mod 23` e nunca encontrariam as chaves deixadas nos índices antigos.

---

### Questão 6 (2,5 valores)
- **a) (0,75 val.)** *Type Erasure* apaga os parâmetros de tipo genérico durante a compilação (substituindo `T` por `Object` ou pelo seu limite superior e inserindo *casts*). Como em *runtime* um `ArrayList` não conhece o tipo `String` (ao contrário de `String[]`, que lança `ArrayStoreException`), o Java impõe **invariância** nos genéricos em tempo de compilação para impedir que `ArrayList<Object> b = listaStrings; b.add(123);` corrompa silenciosamente a lista.
- **b) (0,75 val.)** `java.util.Stack` herda de `Vector`, expondo métodos de acesso e alteração em posições arbitrárias (`get(i)`, `insertElementAt`, `remove(i)`), o que viola o encapsulamento estrito da política LIFO do ADT `Stack`.
- **c) (1,00 val.)** Usa-se `stackIn` (para `enqueue`: basta `stackIn.push(x)`, **`O(1)`**) e `stackOut` (para `dequeue`: se `stackOut` não estiver vazia faz `stackOut.pop()` em `O(1)`; apenas quando `stackOut` está vazia transfere todos os elementos de `stackIn` para `stackOut`, invertendo a ordem LIFO para FIFO). Assim, `dequeue` custa **`O(n)` no pior caso**, mas **`O(1)` amortizado** (cada elemento só muda de pilha uma vez).

---

## GRUPO II — Componente Prática / Código Java (6,0 valores)

### Questão 7 (2,0 valores)
- **a) (1,00 val.) Bugs identificados:**
  - **Método A (`LinkedStack.pop`):** `temp` e `top` apontam para o **mesmo nó**. Fazer `temp.setNext(null)` **antes** de `top = top.getNext()` apaga a referência para o 2.º nó, deixando `top = null` e perdendo toda a restante stack!
  - **Método B (`ArrayOrderedList.removerPrimeiroSeExistir`):**
    1. **Out-of-bounds:** O ciclo vai até `i = count - 1` e acede a `list[i + 1] = list[count]`, lançando **`ArrayIndexOutOfBoundsException`** sempre que o array está cheio (`count == list.length`)! Deve ir apenas até `i < count - 1`.
    2. ***Memory leak*:** Falta limpar a última posição duplicada `list[count - 1] = null;` antes/após decrementar `count`.
    3. **Quebra do *Fail-Fast*:** Esqueceu-se de incrementar **`modCount++`**, pelo que iteradores ativos não detetarão a remoção!
- **b) (1,00 val.) Código Java Corrigido:**
```java
// Método A corrigido
public T pop() throws EmptyCollectionException {
    if (isEmpty()) {
        throw new EmptyCollectionException("Stack vazia");
    }
    LinearNode<T> temp = top;
    top = top.getNext(); // 1.º avança top!
    temp.setNext(null);  // 2.º isola o nó removido
    count--;
    return temp.getElement();
}

// Método B corrigido
public void removerPrimeiroSeExistir() {
    if (count > 0) {
        for (int i = 0; i < count - 1; i++) {
            list[i] = list[i + 1];
        }
        list[count - 1] = null;
        count--;
        modCount++;
    }
}
```

---

### Questão 8 (2,0 valores)
```java
public static <T> boolean arvoresIguais(BinaryTreeNode<T> r1, BinaryTreeNode<T> r2) {
    // Caso base 1: ambas vazias -> iguais
    if (r1 == null && r2 == null) {
        return true;
    }
    // Caso base 2: apenas uma é vazia -> estrutura diferente
    if (r1 == null || r2 == null) {
        return false;
    }
    // Caso recursivo: elementos iguais na raiz + subárvores esq iguais + subárvores dir iguais
    return r1.getElement().equals(r2.getElement())
            && arvoresIguais(r1.getLeft(), r2.getLeft())
            && arvoresIguais(r1.getRight(), r2.getRight());
}
```
- **Complexidade Temporal:** **`O(n)`** no pior caso (onde `n = min(n₁, n₂)`, visitando cada par de nós correspondentes uma vez).
- **Complexidade Espacial:** **`O(h)`** na *Call Stack* (`O(log n)` equilibrada, `O(n)` no pior caso degenerada).

---

### Questão 9 (2,0 valores)
```java
public Iterator<T> caminhoMaisCurtoBFS(int startIndex, int targetIndex) {
    ArrayUnorderedList<T> path = new ArrayUnorderedList<>();

    if (startIndex < 0 || startIndex >= numVertices ||
        targetIndex < 0 || targetIndex >= numVertices) {
        return path.iterator();
    }

    if (startIndex == targetIndex) {
        path.addToRear(vertices[startIndex]);
        return path.iterator();
    }

    QueueADT<Integer> queue = new LinkedQueue<>();
    boolean[] visited = new boolean[numVertices];
    int[] predecessor = new int[numVertices];
    for (int i = 0; i < numVertices; i++) {
        predecessor[i] = -1;
    }

    visited[startIndex] = true;
    queue.enqueue(startIndex);
    boolean found = false;

    while (!queue.isEmpty() && !found) {
        try {
            int curr = queue.dequeue();
            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[curr][i] && !visited[i]) {
                    visited[i] = true;
                    predecessor[i] = curr;
                    queue.enqueue(i);
                    if (i == targetIndex) {
                        found = true;
                        break;
                    }
                }
            }
        } catch (EmptyCollectionException e) {
            // Não ocorre
        }
    }

    if (!found) {
        return path.iterator(); // Destino inalcançável -> iterador vazio
    }

    // Reconstruir caminho do destino até à origem inserindo à frente (addToFront)
    int step = targetIndex;
    while (step != -1) {
        path.addToFront(vertices[step]);
        step = predecessor[step];
    }

    return path.iterator();
}
```
