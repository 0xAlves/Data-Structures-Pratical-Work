# Dia 4 (31 Dez) — Todos os Exercícios Reais de Exame (`Min-Heaps`, `Max-Heaps` e Filas de Prioridade)

> **Instrução:** Resolve primeiro todos os exercícios da **Secção A** desenhando cada passo intermédio antes de veres a **Secção B (Resoluções Passo a Passo)**.

---

## Secção A — Enunciados dos Exames Anteriores

### 1. `[Exames EN 11/12 Q2 (3v), EN 12/13 Q2 (3v) e EN 24/25 Q10 (2v)]`
a) Qual a diferença entre uma **Heap** e uma **Árvore Binária de Pesquisa (BST)** em termos de estrutura e ordenação?
b) Em que situações uma seria preferível à outra?
c) Como é que o balanceamento afeta o desempenho de cada uma destas estruturas?

### 2. `[Exames ER 11/12 Q1 (2v) e EE 13/14 Q8 (2v)]`
a) Explique o funcionamento de uma **`MinHeap`** (inserção e remoção) e o que entende por **`PriorityQueue`** (apresentando um exemplo prático).
b) **`[EE 13/14 Q8]`** Um array ordenado de forma ascendente é sempre uma `minheap`? Justifique.

### 3. `[Exame EN 22/23 Q7 — 2,0 valores]`
Dada a seguinte **`minHeap`**, desenhe a heap que resultaria após a **remoção do elemento mínimo**:
```text
              5
           /     \
          9       13
         / \     /  \
       11   10  29  24
      /  \
    35   42
```

### 4. `[Exame EN 24/25 Q4 — 2,5 valores]`
Dada a seguinte estrutura heap:
```text
          10
        /    \
      15      20
     /  \    /
   25   30  35
```
a) É uma `MinHeap` ou `MaxHeap`? Justifique.
b) Mostre passo a passo o processo de inserção do elemento **`12`**.
c) Sobre a heap original (ou após b — indique qual usou), execute e demonstre uma operação de **`removeMin()`**.
d) Qual a vantagem de implementar uma heap com **array** versus **lista ligada**?

### 5. `[Exame ER 24/25 Q4 — 2,5 valores]`
Dada a seguinte `MinHeap`:
```text
          5
        /   \
       8     12
      / \   /
    20  15 18
```
a) Demonstre que esta estrutura é efetivamente uma `MinHeap` válida.
b) Mostre passo a passo o resultado da inserção do elemento **`7`**.
c) A partir da heap original, execute e demonstre **duas operações consecutivas de `removeMin()`**.
d) Explique como a estrutura mantém a propriedade de `MinHeap` durante estas operações.

### 6. `[Exame EN 23/24 Q4 — 3,0 valores]`
Considere a seguinte lista de elementos:
`7, 2, 1, 9, 12, 3, 14`
a) Segundo a ordem apresentada, construa uma **`maxHeap`** *(e, como treino extra para este ano, construa também uma **`minHeap`**!)*. Desenhe cada passo completo da inserção de um elemento.
b) Remova os dois maiores elementos da `maxHeap` *(e os dois menores da `minHeap`)*. Desenhe todos os passos.

### 7. `[Exame ER 23/24 Q4 — 3,0 valores]`
Considere a seguinte árvore binária completa:
```text
          76
         /  \
        6    63
       / \
     10   9
```
a) A árvore representa uma *heap* que implementa uma fila de prioridade, mas a *heap* está num **estado intermédio inconsistente**: está a ser executada no momento uma operação da fila de prioridade, mas a operação ainda não foi concluída. Qual é essa operação?
b) Desenhe a árvore original antes do início da operação e a árvore final após a conclusão da operação. Se existirem várias possibilidades, basta escolher uma.

---

## Secção B — Resoluções Passo a Passo

### Resolução 1 (`EN 11/12 Q2`, `EN 12/13 Q2`, `EN 24/25 Q10`)
- **a)** Uma **BST** impõe uma **ordem total esquerda-direita** (`esq < nó <= dir`, travessia *in-order* produz todos os elementos ordenados) sem obrigar a árvore a ser completa; uma **Heap** é obrigatoriamente uma **árvore binária completa** com apenas uma **ordem parcial vertical pai-filho** (`pai <= filhos` na `MinHeap`, `pai >= filhos` na `MaxHeap`, sem relação de ordem entre irmãos).
- **b)** **BST (equilibrada/AVL)** é preferível quando precisamos de pesquisar qualquer elemento rapidamente (`O(log n)`) ou listar os elementos ordenados (`O(n)`). **Heap** é preferível para implementar **Filas de Prioridade**, onde apenas interessa consultar em `O(1)` e extrair/inserir em `O(log n)` o elemento mais prioritário.
- **c)** Numa **BST**, o balanceamento é crítico: sem ele pode degenerar numa lista (`O(n)`). Uma **Heap** está sempre perfeitamente equilibrada em altura por definição (é sempre completa), garantindo **`O(log n)` no pior caso** em qualquer sequência de inserções e remoções.

### Resolução 2 (`ER 11/12 Q1` e `EE 13/14 Q8`)
- **a)** Numa `MinHeap`, a raiz guarda o menor valor; inserir coloca na próxima folha completa à esquerda e sobe (*bubble-up*) trocando com o pai enquanto menor; remover tira a raiz, coloca lá a última folha e desce (*sink-down*) trocando com o menor dos filhos. Uma **`PriorityQueue`** atende sempre o item de maior prioridade primeiro (ex.: triagem de urgência hospitalar ou escalonador de processos do SO).
- **b) Array ordenado ascendente é sempre uma `MinHeap`? SIM!** Para qualquer nó no índice `i`, os seus filhos estão nos índices `2i + 1` e `2i + 2`. Como `2i + 2 > 2i + 1 > i` e o array é crescente (`A[0] <= A[1] <= ...`), tem-se sempre `A[i] <= A[2i + 1]` e `A[i] <= A[2i + 2]`, além de não ter buracos (árvore completa).

### Resolução 3 (`EN 22/23 Q7` — `removeMin` na `minHeap`)
1. Remove a raiz `5` e sobe a última folha **`42`** (filho direito de `11`) para a raiz.
2. *Sink-down* de `42`: filhos são `9` e `13` → menor é **`9`** (`9 < 42`), troca `42` com `9`.
3. Agora `42` está à esquerda com filhos `11` e `10` → menor é **`10`** (`10 < 42`), troca `42` com `10` (`10` não tinha filhos, logo `42` fica folha e pára!):
```text
              9
           /     \
         10       13
         / \     /  \
       11   42  29  24
      /
    35
```

### Resolução 4 (`EN 24/25 Q4`)
- **a) `MinHeap`**, pois é completa e todo o pai é menor que os seus filhos (`10 < 15, 20`; `15 < 25, 30`; `20 < 35`).
- **b) Inserir `12`:** Entra na próxima folha livre (filho direito de `20`): `12 < 20` → troca com `20`! Compara com a raiz `10`: `12 >= 10`, pára! (Fica raiz `10`; esq `15` [`25, 30`]; dir `12` [`35, 20`]).
- **c) `removeMin()`** *(sobre a árvore após b)*: Sai `10`, última folha `20` sobe à raiz → filhos são `15` e `12` (menor é `12`), troca `20` com `12` → filhos de `20` são `35` (`35 >= 20`), pára! *(Se feito sobre a árvore original sem o `12`: sai `10`, última folha `35` sobe à raiz → troca com menor filho `15` → filhos de `35` são `25, 30`, troca com menor `25` → raiz `15`, esq `25` [`35, 30`], dir `20`)*.
- **d)** Por ser árvore completa, o array não tem posições vazias (`null`) desperdiçadas, acede a pai `(i-1)/2`, filhos `2i+1, 2i+2` e último elemento em `O(1)` e poupa a memória de 3 referências por nó (`left, right, parent`) da lista ligada.

### Resolução 5 (`ER 24/25 Q4`)
- **a)** É árvore binária completa (níveis 0 e 1 cheios, nível 2 encostado à esquerda) e `5 <= 8, 12`, `8 <= 20, 15`, `12 <= 18`.
- **b) Inserir `7`:** Entra como filho direito de `12` → `7 < 12` (troca com `12`), `7 >= 5` (pára): Raiz `5`; esq `8` (`20, 15`); dir `7` (`18, 12`).
- **c) Duas operações `removeMin()` sobre a original `[5, 8, 12, 20, 15, 18]`:**
  1. **1.ª (sai `5`):** Última folha `18` sobe à raiz `[18, 8, 12, 20, 15]` → troca com menor filho `8` `[8, 18, 12, 20, 15]` → filhos de `18` são `20` e `15`, troca com menor `15` → **`[8, 15, 12, 20, 18]`**.
  2. **2.ª (sai `8`):** Última folha `18` sobe à raiz `[18, 15, 12, 20]` → filhos são `15` e `12`, troca com menor **`12`** → **`[12, 15, 18, 20]`** (`18` já não tem filhos!).
- **d)** Mantém a completude inserindo/removendo sempre na última folha física, e restaura a ordem parcial através de *bubble-up* na inserção e *sink-down* (trocando sempre com o menor filho) na remoção.

### Resolução 6 (`EN 23/24 Q4` — `7, 2, 1, 9, 12, 3, 14`)
- **Versão Oficial do Enunciado (`maxHeap`):**
  - **a) Inserções:** `[7]` → `[7, 2]` → `[7, 2, 1]` → `9` entra à esq de `2`, sobe por `2` e `7`: `[9, 7, 1, 2]` → `12` entra à dir de `7`, sobe por `7` e `9`: `[12, 9, 1, 2, 7]` → `3` entra à esq de `1`, troca com `1`: `[12, 9, 3, 2, 7, 1]` → `14` entra à dir de `3`, sobe por `3` e `12`: **`[14, 9, 12, 2, 7, 1, 3]`**.
  - **b) Remover 2 maiores:** 1.º sai `14` (sobe `3`, troca com maior filho `12` → `[12, 9, 3, 2, 7, 1]`); 2.º sai `12` (sobe `1`, troca com maior filho `9`, depois com maior filho `7` → **`[9, 7, 3, 2, 1]`**).
- **Treino Extra em `minHeap` (mesmos números `7, 2, 1, 9, 12, 3, 14`):**
  - **a) Inserções:** `[7]` → `[2, 7]` → `[1, 7, 2]` → `[1, 7, 2, 9]` → `[1, 7, 2, 9, 12]` → `3` entra à esq de `2` (`3>=2`): `[1, 7, 2, 9, 12, 3]` → `14` entra à dir de `2`: **`[1, 7, 2, 9, 12, 3, 14]`**.
  - **b) Remover 2 menores:** 1.º sai `1` (sobe `14`, troca com `2`, depois com `3` → `[2, 7, 3, 9, 12, 14]`); 2.º sai `2` (sobe `14`, troca com `3` → **`[3, 7, 14, 9, 12]`**).

### Resolução 7 (`ER 23/24 Q4` — Estado Intermédio Inconsistente `76 -> 6, 63; 6 -> 10, 9`)
- Repare nos valores: `76 > 63` e `76 > 6` (a raiz `76` é a maior!), mas à esquerda **`6 < 10` e `6 < 9`**! Ou seja, todos os nós exceto o `6` respeitam uma **`Max-Heap`** (`76 > 63`, e se `10` estivesse acima seria `76 > 10 > 9`) — **OU** será uma `Max-Heap` a meio de uma operação (ou uma `Min-Heap`? Se fosse `Min-Heap`, `76` na raiz violaria ambos os filhos `6` e `63`!). Vejamos **ambas as interpretações válidas** (o enunciado diz *"Se existirem várias possibilidades, basta escolher uma"*!):
  - **Possibilidade 1 (Mais limpa — `Max-Heap` a meio de `addElement(10)`? Não: `9` é a última folha; logo em `Max-Heap` se inserimos `9` não viola `6 < 9` E `6 < 10` ao mesmo tempo! E se for uma `Min-Heap` logo no INÍCIO de `removeMin()`?!):**
    - **OLHA QUE BRILHANTE (`Min-Heap` a meio de `removeMin()`!):**
      - Na árvore original tínhamos uma **`Min-Heap` com 6 nós**: raiz **`2`** (qualquer valor `< 6`), filho esq **`6`** (com filhos `10` e `9`) e filho dir **`63`** (com filho esq **`76`**, que era a última folha!). Verifica: `2 < 6, 63`; `6 < 10, 9`; `63 < 76` → **100% `Min-Heap` válida!**
      - Iniciou-se **`removeMin()`**: removeu-se o mínimo `2` da raiz e **substituiu-se a raiz pela última folha `76`**, antes de começar a descer (*sink-down*)! Isso dá **EXATAMENTE** a árvore do enunciado (`76` no topo, `6` [`10, 9`] à esq, `63` à dir)!
      - **Árvore final após concluir `removeMin()`:** `76` desce trocando com o menor filho **`6`**, e depois com o menor filho **`9`** → Raiz **`6`**, esq **`9`** (filhos `10` e `76`), dir **`63`**!
    ```text
    Original (Min-Heap, 6 nós):    Estado Intermédio (foto):    Final após removeMin():
                2                             76                          6
              /   \                          /  \                        / \
             6     63                       6    63                     9   63
            / \   /                        / \                         / \
          10   9 76                      10   9                      10   76
    ```
