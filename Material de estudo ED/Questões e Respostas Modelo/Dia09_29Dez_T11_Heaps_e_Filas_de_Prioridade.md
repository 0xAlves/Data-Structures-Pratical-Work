# Dia 9 (29 dez) — Tema 11: Heaps e Filas de Prioridade

**Fontes do material:** `Apontamentos_ED_CAP14.pdf` (Cap. 14) | `2024.ED.Aula11.pdf` | `ED.FP11.pdf` | `HeapADT.java`, `ArrayHeap.java`, `LinkedHeap.java`, `PriorityQueueNode.java`, `ArrayPriorityQueue.java` | Exames `EN 11/12` Q2, `ER 11/12` Q1, `EE 13/14` Q8

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Perguntas Reais Repetidas de Exame — `EN 11/12` Q2, `ER 11/12` Q1 e `EE 13/14` Q8]**
a) **[`ER 11/12` Q1]** Defina **MinHeap** (e **MaxHeap**), indicando as **duas propriedades fundamentais** (estrutural e de ordenação) que uma árvore binária tem de respeitar para ser uma Heap válida.
b) **[`EN 11/12` Q2]** Qual a diferença entre uma **Heap** e uma **Árvore Binária de Pesquisa (BST)**? Compare-as em estrutura, tipo de ordenação (parcial vs. total), custo de encontrar o mínimo, custo de pesquisar um elemento arbitrário e aplicabilidade.
c) **[`EE 13/14` Q8 — Pergunta Clássica!]** *"Um array ordenado de forma ascendente é sempre uma MinHeap?"* E o inverso (*"O array de uma MinHeap está sempre ordenado de forma ascendente?"*)? Justifique matematicamente!

**Q2. [Implementação de Heaps: Array vs. Lista Ligada — Cap. 14.6 / Aula 11]**
a) Qual a grande vantagem de implementar uma `Heap` com um **Array** (`ArrayHeap`) em vez de uma **Lista Ligada** (`LinkedHeap`)?
b) Porque é que `HeapNode<T>` na implementação `LinkedHeap` precisa de um 3.º ponteiro adicional (`parent`) além de `left` e `right`, e para que serve a referência `lastNode`?

**Q3. [Traçagem Passo a Passo de Inserção e Remoção em MinHeap e MaxHeap — Cap. 14.4–14.5 / `Resumo_Nei`]**
a) Construa uma **MinHeap** inicialmente vazia inserindo um a um os elementos: `18, 12, 15, 6, 20, 4`. Desenhe a árvore após cada inserção (mostrando as trocas de *heapifyAdd / bubble-up*) e apresente também o array final correspondente.
b) Sobre a MinHeap final obtida em a), execute **duas operações consecutivas de `removeMin()`**, desenhando cada passo intermédio (substituição pela última folha + *heapifyRemove / sink-down*).

**Q4. [Filas de Prioridade (`PriorityQueue`) e `Heap Sort` — Cap. 14.1, 14.7 / Aula 11 / FP11]**
a) **[`EE 13/14` p.3 Q8]** O que entende por **Fila de Prioridade (`PriorityQueue`)**? Dê exemplos reais de utilização, explique porque é que uma `MinHeap` é muito superior a uma lista ordenada ou fila normal para a implementar, e como é garantido o **desempate FIFO** entre dois elementos com exatamente a mesma prioridade na classe `PriorityQueueNode`.
b) Explique resumidamente como funciona o algoritmo de ordenação **`Heap Sort`** e qual a sua complexidade temporal no pior caso.

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Deteção de Bug em `ArrayHeap.java` e Implementação Correta de `addElement` + `removeMin`]**
Na classe `ArrayHeap.java` do projeto `DataStructures/src`, `removeMin()` faz `tree[0] = tree[count - 1]; heapifyRemove(); count--;` **sem colocar `tree[count - 1] = null`** e sem verificar `left < count` ou `left < tree.length` em `heapifyRemove()`.
a) Explique os dois *bugs* graves que isso provoca em *runtime*.
b) Escreva em Java os métodos corretos `addElement(T obj)`, `heapifyAdd()`, `removeMin()` e `heapifyRemove()` para uma `ArrayHeap<T>` (MinHeap com array `T[] tree` e `int count`).

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a) Definição de Heap:** Uma Heap binária tem de satisfazer simultaneamente **duas propriedades**:
  1. **Propriedade Estrutural (Completude):** É obrigatoriamente uma **Árvore Binária Completa** (todos os níveis cheios exceto eventualmente o último, preenchido estritamente da esquerda para a direita sem falhas), o que garante altura exata `⌊log₂ n⌋`.
  2. **Propriedade de Ordenação de Heap (Ordem Parcial):**
     - Numa **MinHeap**, cada nó pai tem chave **menor ou igual (`<=`)** à dos seus filhos (logo o **menor elemento global está sempre na raiz**).
     - Numa **MaxHeap**, cada nó pai tem chave **maior ou igual (`>=`)** à dos seus filhos (logo o **maior elemento global está sempre na raiz**).
- **b) Comparação Heap vs. BST (`EN 11/12` Q2):**
  - **Ordenação:** A BST impõe uma **ordem total esquerda-direita** (`esq < nó <= dir`, travessia *in-order* dá todos os elementos ordenados); a Heap impõe apenas uma **ordem parcial vertical pai-filho** (não há qualquer relação de ordem entre o filho esquerdo e o filho direito!).
  - **Estrutura e Balanceamento:** Uma BST tradicional pode ficar desequilibrada/degenerada (altura `O(n)`); uma Heap é **sempre completa** por definição (altura garantida `O(log n)`).
  - **Eficiência das Operações:**
    - Consultar mínimo (`findMin` numa MinHeap): **`O(1)`** na Heap vs. **`O(log n)`** na BST equilibrada (`O(n)` no pior caso).
    - Inserir / Remover mínimo: **`O(log n)` garantido** na Heap vs. `O(log n)` médio / `O(n)` pior caso numa BST não balanceada.
    - Pesquisar um elemento arbitrário `x`: **`O(log n)`** na BST equilibrada vs. **`O(n)`** na Heap (pois não se pode descartar metade da árvore!).
- **c) Array ordenado ascendente vs. MinHeap (`EE 13/14` Q8):**
  - **"Um array ordenado de forma ascendente é sempre uma MinHeap?" → SIM!** Para qualquer nó no índice `i` (`i >= 0`), os seus filhos estão nos índices `2i + 1` e `2i + 2`. Como `2i + 2 > 2i + 1 > i` e o array está ordenado de forma crescente (`A[0] <= A[1] <= ...`), verifica-se sempre `A[i] <= A[2i + 1]` e `A[i] <= A[2i + 2]`, além de ocupar posições contíguas `0 .. n-1` (árvore completa).
  - **O inverso é FALSO:** Nem toda a MinHeap é um array ordenado! Contraexemplo simples: `[5, 15, 10]` é uma MinHeap válida (raiz `5 <= 15` e `5 <= 10`), mas o array `[5, 15, 10]` **não** está ordenado!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a) Vantagem de Array vs. Lista Ligada numa Heap:**
  1. Como uma Heap é **sempre uma árvore binária completa**, a representação computacional em array ocupa os índices `0 .. count - 1` **sem um único espaço `null` desperdiçado** entre elementos!
  2. Navegar para o pai `(i - 1) / 2` e para os filhos `2i + 1` e `2i + 2` faz-se com aritmética inteira instantânea **`O(1)`**, poupando a memória de **3 referências por nó** (`left`, `right`, `parent`) e evitando o algoritmo complexo `O(log n)` de procurar a próxima posição de folha (`getNextParentAdd` / `getNewLastNode`) necessário na `LinkedHeap`.
- **b)** Na `LinkedHeap`:
  - `HeapNode<T>` precisa do ponteiro **`parent`** porque o `heapifyAdd` insere o novo elemento numa folha no fundo da árvore e precisa de **subir em direção à raiz** comparando e trocando valores com o pai.
  - `lastNode` guarda uma referência para a última folha atualmente ocupada, permitindo no `removeMin()` encontrar rapidamente o valor que deve subir para a raiz e calcular onde está o novo último nó (`getNewLastNode`).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a) Inserções na MinHeap: `18, 12, 15, 6, 20, 4`:**
  1. Insere `18`: raiz `[18]`
  2. Insere `12` (esq de `18`) → `12 < 18`, troca com `18` → raiz `12`, esq `18` (`[12, 18]`)
  3. Insere `15` (dir de `12`) → `15 >= 12`, fica → `[12, 18, 15]`
  4. Insere `6` (esq de `18`) → `6 < 18` (troca com `18`) e `6 < 12` (troca com `12`) → `[6, 12, 15, 18]`
  5. Insere `20` (dir de `12`) → `20 >= 12`, fica → `[6, 12, 15, 18, 20]`
  6. Insere `4` (esq de `15`) → `4 < 15` (troca com `15`) e `4 < 6` (troca com `6`) → **Array final: `[4, 12, 6, 18, 20, 15]`**
     ```text
             4
           /   \
         12     6
        /  \   /
       18  20 15
     ```
- **b) Duas operações consecutivas de `removeMin()`:**
  - **1.º `removeMin()` (sai `4`):**
    - Move última folha (`15`) para a raiz: `[15, 12, 6, 18, 20]`.
    - *Sink-down* de `15`: filhos são `12` e `6` → menor filho é **`6`** (`6 < 15`), troca `15` com `6` → `[6, 12, 15, 18, 20]`. (`15` já não tem filhos, pára).
    ```text
            6
          /   \
        12     15
       /  \
      18  20
    ```
  - **2.º `removeMin()` (sai `6`):**
    - Move última folha (`20`) para a raiz: `[20, 12, 15, 18]`.
    - *Sink-down* de `20`: filhos são `12` e `15` → menor filho é **`12`** (`12 < 20`), troca `20` com `12` → `[12, 20, 15, 18]`.
    - Agora `20` (índice 1) tem filho único esquerdo `18` (`18 < 20`), troca `20` com `18` → **`[12, 18, 15, 20]`**:
    ```text
            12
          /    \
        18      15
       /
      20
    ```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a) Fila de Prioridade (`PriorityQueue`):**
  - É uma coleção onde cada elemento tem uma **prioridade** associada, saindo sempre primeiro o elemento de **maior prioridade** (ex.: menor valor inteiro em `MinHeap`), e em caso de empate de prioridades, saindo por ordem **FIFO** (quem chegou primeiro).
  - *Exemplos:* Escalonador de processos do sistema operativo, triagem hospitalar, fila de pacotes QoS num router, algoritmo de Dijkstra / Prim.
  - *Porquê Heap vs. Lista Ordenada / Fila Normal:* Numa lista ordenada inserir custa `O(n)` (e numa não ordenada remover o mais prioritário custa `O(n)`); numa **MinHeap**, consultar o próximo custa **`O(1)`** e tanto inserir como remover custam **`O(log n)`**!
  - *Desempate FIFO em `PriorityQueueNode`:* Mantém um contador estático `private static int nextorder = 0;` que atribui a cada nó criado um número sequencial `this.order = nextorder++;`. No `compareTo`, compara primeiro `this.priority` com `obj.priority`; se forem iguais, compara `this.order` com `obj.order` (menor `order` = chegou primeiro = maior prioridade na MinHeap!).
- **b) `Heap Sort`:** Consiste em construir uma Heap com os `n` elementos (`O(n log n)` inserindo um a um, ou `O(n)` *bottom-up* a partir do último nó interno `(n/2) - 1` até `0`) e depois executar `n` vezes `removeMin()` (ou `removeMax()` para ordenar *in-place* no fim do array), custando `n × O(log n)` = **`O(n log n)` garantido no pior caso**!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) Os 2 Bugs em `ArrayHeap.java` do projeto:**
  1. Como não faz `tree[count - 1] = null` e só decrementa `count` no fim, a cópia antiga da última folha continua no array; `heapifyRemove()` testa `tree[left] == null` em vez de `left < count`, tratando elementos "fantasma" já removidos como filhos válidos e corrompendo a heap!
  2. Quando `2 * node + 1 >= tree.length`, aceder a `tree[left]` sem testar `left < count` lança **`ArrayIndexOutOfBoundsException`**!
- **b) Implementação Correta de `ArrayHeap<T>`:**
```java
public void addElement(T obj) {
    if (count == tree.length) {
        expandCapacity();
    }
    tree[count] = obj;
    count++;
    if (count > 1) {
        heapifyAdd();
    }
}

@SuppressWarnings("unchecked")
private void heapifyAdd() {
    T temp;
    int next = count - 1;
    temp = tree[next];

    while ((next != 0) && (((Comparable<T>) temp).compareTo(tree[(next - 1) / 2]) < 0)) {
        tree[next] = tree[(next - 1) / 2];
        next = (next - 1) / 2;
    }
    tree[next] = temp;
}

public T removeMin() throws EmptyCollectionException {
    if (isEmpty()) {
        throw new EmptyCollectionException("A Heap está vazia.");
    }
    T minElement = tree[0];
    tree[0] = tree[count - 1];
    tree[count - 1] = null; // Limpa última folha!
    count--;                // Decrementa count ANTES de heapifyRemove!

    if (count > 1) {
        heapifyRemove();
    }
    return minElement;
}

@SuppressWarnings("unchecked")
private void heapifyRemove() {
    T temp = tree[0];
    int node = 0;
    int left = 1;
    int right = 2;
    int next;

    while (left < count) { // Verifica limites através de count!
        if (right >= count) {
            next = left; // Só tem filho esquerdo
        } else if (((Comparable<T>) tree[left]).compareTo(tree[right]) < 0) {
            next = left;
        } else {
            next = right;
        }

        if (((Comparable<T>) tree[next]).compareTo(temp) < 0) {
            tree[node] = tree[next];
            node = next;
            left = 2 * node + 1;
            right = 2 * node + 2;
        } else {
            break; // Propriedade de MinHeap restaurada!
        }
    }
    tree[node] = temp;
}
```
</details>
