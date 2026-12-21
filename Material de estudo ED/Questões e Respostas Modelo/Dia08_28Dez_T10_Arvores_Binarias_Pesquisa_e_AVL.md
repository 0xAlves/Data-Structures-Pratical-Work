# Dia 8 (28 dez) — Tema 10: Árvores Binárias de Pesquisa (BST) e Árvores AVL

**Fontes do material:** `Apontamentos_ED_CAP13.pdf` (Cap. 13) | `2024.ED.Aula10.pdf` | `ED.FP10.pdf` | `LinkedBinarySearchTree.java`, `ArrayBinarySearchTree.java`, `LinkedAvlTree.java` | Exames `ER 15/16` Q3/Q6, `EN 17/18` Q7

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Propriedade BST, Balanceamento e Degeneração — Cap. 13.1, 13.6 / FP10 Parte II / `ER 15/16` Q3]**
a) Defina rigorosamente uma **Árvore Binária de Pesquisa (BST)** (incluindo onde são colocados elementos duplicados na implementação das aulas) e explique o que produz uma travessia **Em-ordem (`In-Order`)** sobre qualquer BST.
b) **[`ER 15/16` Q3]** Porque é fundamental manter uma BST **balanceada**? Dê um exemplo de sequência de inserções que transforma uma BST normal numa **árvore degenerada**, comparando a complexidade `Big-O` de pesquisa, inserção e remoção numa BST equilibrada vs. degenerada.
c) Descreva o método de **balanceamento por força bruta** de uma BST (estudado na Aula 10 / Cap. 13.6) e explique porque é preferível usar árvores auto-balanceadas persistentes (como **AVL** ou **Red-Black**, usadas em `TreeSet`/`TreeMap` do Java).

**Q2. [Traçagem Completa de Inserção e os 3 Casos de Remoção em BST — Cap. 13.4]**
a) Desenhe a BST resultante de inserir sequencialmente numa árvore vazia os elementos:
   `40, 20, 60, 10, 30, 50, 70, 25, 35`
b) Explique os **3 casos possíveis na remoção de um nó** numa BST (e a regra do **sucessor *in-order*** usada pelo método `replacement()` de `LinkedBinarySearchTree`).
c) Sobre a árvore da alínea a), mostre passo a passo a árvore resultante após:
   1. Remover `10` (folha);
   2. Remover `20` (nó com 2 filhos, usando o **sucessor *in-order***!).

**Q3. [Árvores AVL: Fator de Equilíbrio e Quando Usar Rotação Simples vs. Dupla — Cap. 13.7–13.8 / Aula 10]**
a) O que é uma **Árvore AVL** e como é definido o **Fator de Equilíbrio (`FE`)** de cada nó? *(Indique explicitamente a convenção usada nos Apontamentos/Slides: `FE = h(direita) - h(esquerda)`).*
b) Explique exatamente em que condições de sinais do Fator de Equilíbrio se aplica cada uma das **4 rotações AVL**:
   1. **Rotação Simples à Direita**
   2. **Rotação Simples à Esquerda**
   3. **Rotação Dupla Esquerda-Direita**
   4. **Rotação Dupla Direita-Esquerda**
   Em suma: quando é obrigatória uma **rotação dupla** em vez de uma simples?

**Q4. [Treino Intensivo de Exame: Traçagem das 4 Rotações AVL Passo a Passo]**
Construa uma **Árvore AVL** inicialmente vazia inserindo um a um os elementos:
`30, 20, 10, 40, 50, 25, 45`
Em cada inserção que provoque desequilíbrio (`|FE| == 2`), identifique o nó desequilibrado (o ancestral mais próximo da folha inserida), indique o tipo de rotação e desenhe os diagramas intermédios (no caso de rotação dupla) e a árvore reequilibrada!

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Implementação da Rotação Simples à Direita e `replacement()` em Java — Cap. 13.4 / `LinkedAvlTree.java`]**
a) Escreva em Java o método `protected BinaryTreeNode<T> replacement(BinaryTreeNode<T> node)` de `LinkedBinarySearchTree<T>` que devolve o nó substituto quando `node` está a ser removido (tratando 0 filhos, 1 filho e 2 filhos pelo **sucessor *in-order***).
b) Escreva em Java o método `private AvlTreeNode<T> rotateRight(AvlTreeNode<T> y)` de uma árvore AVL ligada (`getLeft()`, `getRight()`, `setLeft(...)`, `setRight(...)`, `updateHeight(...)`), devolvendo a nova raiz da subárvore rodada.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)** Uma **Árvore Binária de Pesquisa (BST)** é uma árvore binária onde, para **qualquer nó `N`**:
  - Todos os elementos na **subárvore esquerda** de `N` são estritamente **menores** que `N` (`esq < N`);
  - Todos os elementos na **subárvore direita** de `N` são **maiores ou iguais** a `N` (`dir >= N`, convenção de `LinkedBinarySearchTree` das aulas; em árvores sem duplicados como conjuntos/AVL, `dir > N`).
  - Uma travessia **Em-ordem (`Left -> Root -> Right`)** visita sempre todos os elementos da BST **ordenados por ordem crescente** em tempo `O(n)`.
- **b)** Como o custo de `find`, `addElement` e `removeElement` é proporcional à **altura `h`** da árvore:
  - **BST Balanceada:** `h = O(log₂ n)` → pesquisa, inserção e remoção custam **`O(log n)`**.
  - **BST Degenerada:** Ocorre se inserirmos elementos **já ordenados** (crescentes, ex.: `5, 10, 15, 20, 25`, ou decrescentes). Cada nó fica apenas com 1 filho, formando uma lista ligada de altura `h = n - 1`, degradando pesquisa, inserção e remoção para **`O(n)`**!
- **c)** **Força bruta:** Fazer uma travessia *in-order* copiando os `n` elementos ordenados para um array (`O(n)`), e reconstruir a árvore recursivamente escolhendo sempre o **elemento mediano** de cada subarray como raiz (`O(n)`). É inviável executar isto após cada inserção/remoção (`O(n)` por operação); as árvores **AVL** e **Red-Black** mantêm o equilíbrio localmente através de rotações `O(1)` ao longo do caminho de inserção/remoção, garantindo **`O(log n)` no pior caso** em todas as operações.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a) Árvore após inserir `40, 20, 60, 10, 30, 50, 70, 25, 35`:**
  ```text
            40
          /    \
        20      60
       /  \    /  \
     10   30  50  70
         /  \
        25  35
  ```
- **b) Os 3 casos de remoção de um nó `X` numa BST:**
  1. **`X` é uma folha (0 filhos):** Substitui-se a ligação do pai para `X` por `null`.
  2. **`X` tem apenas 1 filho (esquerdo ou direito):** O único filho sobe diretamente para ocupar o lugar de `X`.
  3. **`X` tem 2 filhos:** Substitui-se `X` pelo seu **sucessor *in-order*** — isto é, o **menor elemento da sua subárvore direita** (encontrado dando 1 passo para a direita e descendo sempre à esquerda até `left == null`; se esse sucessor tiver um filho direito, o pai do sucessor passa a apontar à esquerda para esse filho direito). *(Nota: alternativamente, algumas implementações como `LinkedAvlTree` usam de forma simétrica o antecessor in-order = maior da subárvore esquerda).*
- **c) Remoções sobre a árvore de a):**
  1. **Remover `10` (folha):** `20.left` passa a `null`.
  2. **Remover `20`:** Após remover `10`, `20` teria apenas 1 filho (`30`); **mas se removermos `20` tendo ainda `10` e `30` (2 filhos)**: vamos à subárvore direita de `20` (raiz `30`) e descemos à esquerda até ao menor elemento → sucessor *in-order* = **`25`**. O `25` sobe para o lugar do `20` (ficando com filho esquerdo `10` e filho direito `30`, onde `30` fica com `left = null` e `right = 35`)!
     ```text
     (Se remover 10 e depois 20):     (Se remover 20 diretamente da árvore original):
               40                                   40
             /    \                               /    \
           30      60                           25      60
          /  \    /  \                         /  \    /  \
         25  35  50  70                      10   30  50  70
                                                    \
                                                    35
     ```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a)** Uma **Árvore AVL** é uma Árvore Binária de Pesquisa auto-balanceada onde, para **todos os nós**, a diferença de alturas entre as suas subárvores direita e esquerda pertence a **`{-1, 0, +1}`**.
  - Pela convenção dos `Apontamentos` / `Slides`: **`FE(nó) = altura(subárvore direita) - altura(subárvore esquerda)`** (se `|FE| >= 2`, o nó está desequilibrado; nota: se usar `altura(esq) - altura(dir)`, basta inverter os sinais `+` e `-`, indicando sempre a fórmula no exame!).
- **b) As 4 Rotações AVL (com `FE = h(dir) - h(esq)`):**
  1. **Caso Esquerda-Esquerda (`FE(raiz) = -2` e `FE(filhoEsq) = -1` [ou `0` na remoção]):** Mesmo sinal (linha reta à esquerda) → **Rotação Simples à Direita** sobre a raiz desequilibrada.
  2. **Caso Direita-Direita (`FE(raiz) = +2` e `FE(filhoDir) = +1` [ou `0` na remoção]):** Mesmo sinal (linha reta à direita) → **Rotação Simples à Esquerda** sobre a raiz desequilibrada.
  3. **Caso Esquerda-Direita (`FE(raiz) = -2` e `FE(filhoEsq) = +1`):** Sinais opostos ("joelho/ziguezague": esquerda e depois direita) → **Rotação Dupla Esquerda-Direita**: 1.º Rotação Simples à **Esquerda** sobre o `filhoEsq`; 2.º Rotação Simples à **Direita** sobre a `raiz`.
  4. **Caso Direita-Esquerda (`FE(raiz) = +2` e `FE(filhoDir) = -1`):** Sinais opostos ("joelho/ziguezague": direita e depois esquerda) → **Rotação Dupla Direita-Esquerda**: 1.º Rotação Simples à **Direita** sobre o `filhoDir`; 2.º Rotação Simples à **Esquerda** sobre a `raiz`.
  - **Regra de ouro:** Uma **rotação simples** basta quando o nó desequilibrado e o seu filho mais pesado pendem para o **mesmo lado** (mesmo sinal de `FE`); uma **rotação dupla** é obrigatória sempre que formam um **ziguezague / sinais opostos** (porque uma rotação simples isolada apenas espelharia o ziguezague para o outro lado sem reduzir a altura!).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

*(Convenção `FE = h(dir) - h(esq)`)*
1. **Inserir `30`, `20`, `10`:**
   - Após `10`: `30` fica com `FE = -2` e filho esq `20` com `FE = -1` (Esquerda-Esquerda) → **Rotação Simples à Direita em `30`**:
   ```text
       30 (-2)            20 (0)
      /        ==RD==>   /  \
    20 (-1)            10    30
    /
   10
   ```
2. **Inserir `40`, depois `50`:**
   - `40` entra à direita de `30` (equilibrada).
   - `50` entra à direita de `40`: o ancestral mais próximo desequilibrado é **`30` (`FE = +2`)** com filho dir **`40` (`FE = +1`)** (Direita-Direita) → **Rotação Simples à Esquerda em `30`**:
   ```text
      20                  20 (+1)
     /  \                /  \
   10   30 (+2) ==RE==> 10   40 (0)
          \                 /  \
          40 (+1)          30   50
            \
            50
   ```
3. **Inserir `25`:**
   - `25` entra à esquerda de `30`! Agora alturas em `20`: esq (`10`) tem altura 0 (1 nível), dir (`40 -> 30 -> 25`) tem altura 2 (3 níveis) → **`20` fica com `FE = +2`** e o seu filho dir **`40` tem `FE = -1`** (ziguezague Direita-Esquerda: `20 -> dir 40 -> esq 30`)!
   - **Rotação Dupla Direita-Esquerda em `20`:**
     - **Passo 1 — Rotação à Direita no filho direito (`40`):** `30` sobe, `25` fica à esq de `30`, `40` desce para a dir de `30` (com `50` à dir de `40`):
       ```text
          20 (+2)
         /  \
       10    30 (+1)
            /  \
           25   40 (+1)
                  \
                  50
       ```
     - **Passo 2 — Rotação à Esquerda na raiz (`20`):** `30` sobe a nova raiz global, `20` desce para a esq de `30` e adota `25` como seu filho direito!
       ```text
               30 (0)
             /    \
           20      40
          /  \       \
        10   25      50
       ```
4. **Inserir `45`:**
   - `45` entra à esquerda de `50`! O ancestral mais próximo desequilibrado é **`40` (`FE = +2`)** com filho dir **`50` (`FE = -1`)** (outro ziguezague Direita-Esquerda `40 -> dir 50 -> esq 45`! — *se quiséssemos testar Esquerda-Direita bastaria inserir `27` ou `15 -> 18`*):
   - **Passo 1:** Rotação à Direita em `50` (`45` sobe com `50` à direita);
   - **Passo 2:** Rotação à Esquerda em `40` (`45` sobe a filho direito de `30`, com `40` à esquerda e `50` à direita):
     ```text
             30 (0)
           /    \
         20      45 (0)
        /  \    /  \
      10   25  40   50
     ```
   - Árvore perfeitamente cheia e equilibrada (`FE = 0` em todos os nós)!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

```java
// a) Método replacement() de LinkedBinarySearchTree<T> (Cap. 13.4 / Aula 10)
protected BinaryTreeNode<T> replacement(BinaryTreeNode<T> node) {
    BinaryTreeNode<T> result = null;

    if ((node.getLeft() == null) && (node.getRight() == null)) {
        result = null; // Caso 1: Folha
    } else if ((node.getLeft() != null) && (node.getRight() == null)) {
        result = node.getLeft(); // Caso 2a: Só filho esquerdo
    } else if ((node.getLeft() == null) && (node.getRight() != null)) {
        result = node.getRight(); // Caso 2b: Só filho direito
    } else {
        // Caso 3: Dois filhos -> procurar Sucessor In-Order (menor da subárvore direita)
        BinaryTreeNode<T> current = node.getRight();
        BinaryTreeNode<T> parent = node;

        while (current.getLeft() != null) {
            parent = current;
            current = current.getLeft();
        }

        if (node.getRight() == current) {
            // O filho direito imediato já é o sucessor
            current.setLeft(node.getLeft());
        } else {
            parent.setLeft(current.getRight());
            current.setRight(node.getRight());
            current.setLeft(node.getLeft());
        }
        result = current;
    }

    return result;
}

// b) Rotação Simples à Direita numa Árvore AVL (O(1))
private AvlTreeNode<T> rotateRight(AvlTreeNode<T> y) {
    AvlTreeNode<T> x = y.getLeft();      // x sobe a nova raiz da subárvore
    AvlTreeNode<T> T2 = x.getRight();    // subárvore intermédia (x < T2 < y)

    // Realizar rotação
    x.setRight(y);
    y.setLeft(T2);

    // Atualizar alturas (primeiro y que ficou em baixo, depois x em cima!)
    updateHeight(y);
    updateHeight(x);

    return x;
}
```
</details>
