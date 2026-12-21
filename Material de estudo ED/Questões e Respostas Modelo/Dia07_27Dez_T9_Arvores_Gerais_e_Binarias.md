# Dia 7 (27 dez) — Tema 9: Árvores Gerais e Árvores Binárias

**Fontes do material:** `Apontamentos_ED_CAP12.pdf` (Cap. 12) | `2024.ED.Aula09.pdf` | `ED.FP09.pdf` | `BinaryTreeADT.java`, `BinaryTreeNode.java`, `LinkedBinaryTree.java`, `ArrayBinaryTree.java` | Exames `EN 11/12` Q5–Q6, `ER 11/12` Q4–Q6, `ER 15/16` Q4, `EN 17/18` Q6

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Perguntas Reais Repetidas de Exame — `EN 11/12` Q5 e `ER 11/12` Q4–Q5]**
a) Defina **Árvore Geral** e **Árvore Binária**, indicando o significado de: *raiz*, *nó interno*, *folha*, *nível de um nó* e *altura da árvore*. *(Atenção: corrija o erro de `Resumo_Nei.md` que dizia que numa árvore binária qualquer o filho esquerdo é sempre menor que a raiz!).*
b) Distinga rigorosamente **Árvore Binária Cheia**, **Árvore Binária Completa** e **Árvore Binária Degenerada**. Toda a árvore cheia é completa? E toda a árvore completa é cheia?

**Q2. [Propriedades Matemáticas de Árvores Binárias — Cap. 12.5 / Aula 09]**
Considere a convenção padrão de `Cap. 12` (pág. 3), onde a **altura `h` é o comprimento (nº de arestas) do caminho mais longo da raiz a uma folha** (árvore com 1 único nó tem altura `h = 0`; árvore vazia tem altura `-1`):
a) Qual o **número máximo de nós** numa árvore binária de altura `h`?
b) Qual o **número mínimo de nós** numa árvore binária de altura `h`?
c) Dada uma árvore binária com `n` nós (`n >= 1`), qual é a sua **altura máxima** e qual é a sua **altura mínima**?
*(Nota: indique também como fica a fórmula da alínea a) caso um enunciado conte a altura pelo número de níveis `H = h + 1`, onde 1 nó tem `H = 1`).*

**Q3. [Representação em Array Computacional vs. Ligada e Desenho de `BinaryTreeADT` — Cap. 12.4–12.10 / FP09 Parte II]**
a) Na representação em array computacional (`ArrayBinaryTree`) com raiz no índice `0`, quais são as fórmulas do índice do **filho esquerdo**, do **filho direito** e do **pai** de um nó no índice `i`? Em que tipo de árvores esta representação é ótima e em que tipo desperdiça imensa memória?
b) Porque é que a interface `BinaryTreeADT<T>` **não inclui nenhum método `add` / `insert`** e porque é que disponibiliza **4 iteradores diferentes** (`InOrder`, `PreOrder`, `PostOrder`, `LevelOrder`) ao contrário das estruturas lineares?

**Q4. [Pergunta Real de Exame — `EN 11/12` Q6 e `ER 11/12` Q6: As 4 Travessias]**
Considere a árvore binária dos exames `EN 11/12` e `ER 11/12`:
- Raiz `A` tem filho esquerdo `B` e filho direito `D`;
- `B` não tem filho esquerdo e tem filho direito `C`;
- `D` tem filho esquerdo `E` e filho direito `H`;
- `E` tem filho esquerdo `F` e filho direito `G`;
- `H` tem filho esquerdo `I` (e não tem filho direito).
Apresente a sequência exata de nós visitados pelas 4 travessias:
a) **Pré-ordem (`Pre-Order`)**
b) **Em-ordem (`In-Order`)**
c) **Pós-ordem (`Post-Order`)**
d) **Nível-ordem (`Level-Order`)**

**Q5. [Reconstrução de Árvores Binárias a partir das Travessias — Cap. 12 / `EN 17/18` Q6]**
a) Reconstrua e desenhe passo a passo a única árvore binária que possui simultaneamente:
   - **Pré-ordem:** `M, E, B, K, R, P, D, W`
   - **Em-ordem:** `B, E, K, M, D, P, R, W`
b) **[`EN 17/18` Q6]** É possível reconstruir de forma **única** uma árvore binária arbitrária conhecendo **apenas** a sua travessia em Pós-ordem (`D -> H -> I -> E -> B -> F -> G -> C -> A`)? E se soubermos adicionalmente que é uma Árvore Binária de Pesquisa (ou que cada nó interno segue a estrutura alfabética esquerda-direita)? Apresente uma árvore válida para essa pós-ordem.

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q6. [Pergunta Real de Exame — `ER 15/16` Q4 + Implementação de `iteratorLevelOrder`]**
a) **[`ER 15/16` Q4]** Na classe `LinkedBinaryTree<T>`, a travessia *in-order* foi implementada assim:
```java
public Iterator<T> iteratorInOrder() {
    ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
    inorder(root, tempList);
    return tempList.iterator();
}
```
Explique porque fazemos uso de uma `ArrayUnorderedList<T>` auxiliar (`tempList`), escreva o método recursivo `protected void inorder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList)` e indique uma alternativa não recursiva que evite copiar todos os `n` elementos de uma vez antes de começar a iterar.
b) Escreva em Java o método `public Iterator<T> iteratorLevelOrder()` de `LinkedBinaryTree<T>` usando uma `LinkedQueue<BinaryTreeNode<T>>`, tratando corretamente o caso de **árvore vazia (`root == null`)** *(corrigindo o bug existente em `LinkedBinaryTree.java` do projeto!)*.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)**
  - **Árvore Geral:** Estrutura não linear hierárquica acíclica constituída por um nó **raiz** (sem pai) e zero ou mais subárvores disjuntas cujas raízes são filhas da raiz.
  - **Árvore Binária:** Árvore em que cada nó tem **no máximo 2 filhos** distintos: filho esquerdo e filho direito (**atenção:** numa árvore binária geral **não existe qualquer exigência de ordenação** entre os valores dos filhos e da raiz — isso só acontece numa *Árvore Binária de Pesquisa*!).
  - *Terminologia:* **Raiz** = nó de topo no nível `0`; **Nó interno** = nó com pelo menos 1 filho; **Folha** = nó sem filhos (`0` filhos); **Nível de um nó** = comprimento (nº de arestas) do caminho da raiz até esse nó (raiz = `0`); **Altura da árvore** = comprimento máximo de um caminho da raiz até uma folha.
- **b)**
  - **Árvore Binária Cheia** *(definição de Cap. 12.5 / Slides Aula 09)*: Todos os nós internos têm exatamente 2 filhos **e** todas as folhas estão exatamente ao **mesmo nível** (contém o nº máximo possível de nós para a sua altura).
  - **Árvore Binária Completa:** Todos os níveis estão completamente preenchidos exceto possivelmente o último nível, e no último nível todos os nós estão encostados **o mais à esquerda possível** sem buracos intermédios.
  - **Árvore Binária Degenerada:** Cada nó interno tem apenas 1 único filho, comportando-se estruturalmente como uma lista ligada (altura máxima `n - 1`).
  - **Relação:** **Toda a árvore cheia é completa**, mas **nem toda a árvore completa é cheia** (basta faltar uma folha à direita no último nível para ser completa mas não cheia).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

Com altura `h` definida pelo **número de arestas** (1 nó → `h = 0`, 2 níveis → `h = 1`):
- **a) Nº máximo de nós de altura `h`:** `1 + 2 + 4 + ... + 2ʰ` = **`2^(h + 1) - 1`** *(caso o enunciado defina altura por nº de níveis `H = h + 1`, onde 1 nó tem `H = 1`, a fórmula escreve-se **`2^H - 1`**, como nos slides da Aula 09)*.
- **b) Nº mínimo de nós de altura `h`:** **`h + 1`** (árvore degenerada: 1 nó por nível desde o nível `0` até ao nível `h`).
- **c) Para uma árvore com `n` nós (`n >= 1`):**
  - **Altura máxima:** **`n - 1`** (árvore degenerada; ou `n` se medida em nº de níveis).
  - **Altura mínima:** **`⌊log₂(n)⌋`** (ou equivalentemente `⌈log₂(n + 1)⌉ - 1`, atingida quando a árvore é completa/cheia).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a) Fórmulas em `ArrayBinaryTree` (raiz em `0`):**
  - **Filho esquerdo de `i`:** **`2 * i + 1`**
  - **Filho direito de `i`:** **`2 * i + 2`** (ou `2 * (i + 1)`)
  - **Pai de `i` (`i > 0`):** **`(i - 1) / 2`** (divisão inteira)
  - É **ótima em árvores binárias completas** (como as **Heaps**!), pois ocupa os índices `0 .. n-1` com **zero posições `null` desperdiçadas**. É **péssima em árvores desequilibradas/degeneradas**, pois uma árvore degenerada à direita com `n` nós exige um array de tamanho **`2ⁿ - 1`** quase todo preenchido com `null`!
- **b)**
  - **Sem método `add` em `BinaryTreeADT`:** Porque numa árvore binária genérica não há uma regra universal sobre *onde* um novo elemento deve ser colocado — a regra de inserção depende da especialização concreta (`BST` insere por ordem `< / >=`, `Heap` insere na próxima folha completa e faz *heapify*, árvore de expressão constrói-se juntando subárvores nos construtores).
  - **4 iteradores:** Numa estrutura linear há uma ordem natural única do início ao fim; numa estrutura hierárquica bidimensional há várias ordens úteis conforme o problema (ex.: `InOrder` lista uma BST ordenada; `PostOrder` avalia expressões/liberta filhos antes do pai; `PreOrder` clona/serializa a estrutura de cima para baixo; `LevelOrder` explora por proximidade à raiz).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

Estrutura visual da árvore:
```text
        A
      /   \
     B     D
      \   / \
       C E   H
        / \ /
       F  G I
```
- **a) Pré-ordem (`Raiz -> Esq -> Dir`):** **`A, B, C, D, E, F, G, H, I`**
- **b) Em-ordem (`Esq -> Raiz -> Dir`):** **`B, C, A, F, E, G, D, I, H`** *(nota: `C` é filho direito de `B`, logo visita `B` e depois `C`; `I` é filho esquerdo de `H`, logo visita `I` e depois `H`!)*
- **c) Pós-ordem (`Esq -> Dir -> Raiz`):** **`C, B, F, G, E, I, H, D, A`**
- **d) Nível-ordem (por níveis da esquerda para a direita):** **`A, B, D, C, E, H, F, G, I`**
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) Reconstrução a partir de Pré-ordem (`M, E, B, K, R, P, D, W`) + Em-ordem (`B, E, K, M, D, P, R, W`):**
  1. O 1.º elemento da Pré-ordem é sempre a **raiz**: **`M`**.
  2. Na Em-ordem, tudo à esquerda de `M` (`B, E, K`) é a subárvore esquerda de `M`, e tudo à direita (`D, P, R, W`) é a subárvore direita de `M`.
  3. Subárvore esquerda — Pré: `E, B, K` | Em: `B, E, K` → raiz **`E`**, filho esq **`B`**, filho dir **`K`**.
  4. Subárvore direita — Pré: `R, P, D, W` | Em: `D, P, R, W` → raiz **`R`**; à esquerda de `R` na Em-ordem estão `D, P` (com Pré `P, D` → raiz **`P`** com filho esq **`D`** e sem filho dir); à direita de `R` está **`W`** (filho dir de `R`).
  - **Árvore resultante:**
    ```text
            M
          /   \
         E     R
        / \   / \
       B   K P   W
            /
           D
    ```
- **b) [`EN 17/18` Q6] Pós-ordem isolada (`D -> H -> I -> E -> B -> F -> G -> C -> A`):**
  - Uma travessia única (só Pré-ordem ou só Pós-ordem) **não determina univocamente** uma árvore binária arbitrária (por exemplo, um filho único pode ser esquerdo ou direito mantendo a mesma pós-ordem; para unicidade geral precisa-se da **Em-ordem** + Pré ou Pós-ordem).
  - Contudo, na pós-ordem sabemos que o **último elemento (`A`) é obrigatoriamente a raiz**, e pela organização canónica dos blocos `(D, H, I, E, B)` à esquerda e `(F, G, C)` à direita de `A`:
    - Raiz **`A`**: filho esq **`B`**, filho dir **`C`**;
    - Em `B` (`D, H, I, E, B`): filho esq **`D`**, filho dir **`E`** (com filhos esq **`H`** e dir **`I`**);
    - Em `C` (`F, G, C`): filho esq **`F`**, filho dir **`G`**.
    - Verificação pós-ordem: `D, H, I, E, B, F, G, C, A` ✔!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

- **a) Porquê `ArrayUnorderedList<T> tempList` em `iteratorInOrder()` (`ER 15/16` Q4):**
  - Durante a travessia recursiva `inorder(root, tempList)`, precisamos de acumular os elementos exatamente pela ordem em que são visitados numa estrutura linear que já saiba produzir um `Iterator<T>`. A `ArrayUnorderedList` permite inserir cada elemento visitado no fim (`addToRear`) em tempo **`O(1)` amortizado** preservando a ordem exata da visita, devolvendo no fim `tempList.iterator()` (toda a travessia fica pronta em `O(n)`).
  - *Alternativa mais poupada em memória:* Implementar uma classe `Iterator` própria **não recursiva usando uma `Stack<BinaryTreeNode<T>>`**, que só avança nó a nó à medida que `next()` é chamado (gastando `O(h)` espaço em vez de copiar todos os `n` elementos logo no início!).
  ```java
  protected void inorder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
      if (node != null) {
          inorder(node.getLeft(), tempList);
          tempList.addToRear(node.getElement());
          inorder(node.getRight(), tempList);
      }
  }
  ```
- **b) `iteratorLevelOrder()` sem crash em árvore vazia:**
```java
public Iterator<T> iteratorLevelOrder() {
    ArrayUnorderedList<T> results = new ArrayUnorderedList<>();
    if (root == null) {
        return results.iterator(); // Evita enfileirar null em árvore vazia!
    }

    QueueADT<BinaryTreeNode<T>> nodes = new LinkedQueue<>();
    nodes.enqueue(root);

    while (!nodes.isEmpty()) {
        try {
            BinaryTreeNode<T> current = nodes.dequeue();
            results.addToRear(current.getElement());

            if (current.getLeft() != null) {
                nodes.enqueue(current.getLeft());
            }
            if (current.getRight() != null) {
                nodes.enqueue(current.getRight());
            }
        } catch (EmptyCollectionException e) {
            // Não ocorre pois verificamos !nodes.isEmpty()
        }
    }

    return results.iterator();
}
```
</details>
