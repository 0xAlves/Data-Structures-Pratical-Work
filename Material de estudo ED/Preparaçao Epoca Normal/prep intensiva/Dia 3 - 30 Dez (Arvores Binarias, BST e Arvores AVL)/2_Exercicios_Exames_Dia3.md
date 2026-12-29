# Dia 3 (30 Dez) — Todos os Exercícios Reais de Exame (Árvores Binárias, BST e Árvores AVL)

> **Instrução:** Resolve primeiro os exercícios da **Secção A** desenhando todas as árvores numa folha antes de veres a **Secção B (Resoluções Passo a Passo)**.

---

## Secção A — Enunciados dos Exames Anteriores e Exame Modelo Oficial

### 1. `[Exames EN 11/12 Q5, EN 12/13 Q5 e ER 11/12 Q4–Q5]`
a) O que entende por **árvore binária cheia**?
b) O que entende por **árvore binária completa**?
c) Quais são as principais propriedades das árvores binárias?

### 2. `[Exame EN 22/23 Q4 — 2,0 valores]`
Como sabe, numa árvore binária um nó pode ter 0, 1 ou 2 filhos. Nas questões a seguir sobre árvores binárias, a altura de uma árvore é o comprimento (número de arestas) do caminho mais longo. Uma árvore que consiste em apenas um nó tem altura `0`.
a) Qual é o número máximo de nós numa árvore binária de altura `d`?
b) Qual é o número mínimo de nós numa árvore binária de altura `d`?
c) Qual é a altura máxima de uma árvore binária com `n` nós?
d) Qual é a altura mínima de uma árvore binária com `n` nós?

### 3. `[Exames EN 22/23 Q3 (3v) e ER 23/24 Q3 (3v)]`
a) **`[ER 23/24 Q3]`** Vamos supor que pretende implementar o índice para um livro didático. O livro é composto por capítulos, os capítulos são compostos por secções e as secções compostas por subsecções. De todos os ADTs que estudámos ao longo do semestre qual seria o mais apropriado? Justifique.
b) **`[EN 22/23 Q3]`** Vamos supor que pretende implementar uma aplicação para a gestão de contactos em que as entradas estão ordenadas pelo apelido. De todos os ADTs que estudámos ao longo do semestre qual seria o mais apropriado? Justifique.

### 4. `[Exames EN 11/12 Q6 (6v), ER 11/12 Q6 (2v), EN 22/23 Q5 (3v) e ER 23/24 Q5 (3v)]`
Apresente as travessias **pré-ordem**, **em-ordem** e **pós-ordem** (e **nível-ordem** para a Árvore I) de cada uma das 3 árvores de exame seguintes:

```text
Árvore I (EN 11/12 e ER 11/12):      Árvore II (EN 22/23 Q5):         Árvore III (ER 23/24 Q5):
          A                                    A                                J
        /   \                                /   \                            /   \
       B     D                              B     C                          F     P
        \   / \                            / \     \                        / \     \
         C E   H                          D   E     F                      C   G     X
          / \ /                          /   / \   /                      / \       /
         F  G I                         G   H   I J                      A   D     S
```

### 5. `[Exame EN 23/24 Q5 (3v) e EN 17/18 Q6 (2v)]`
a) **`[EN 23/24 Q5]`** Desenhe uma árvore binária com os seus nós corretamente identificados de forma a que tenha as duas seguintes travessias:
   - **Pré-ordem:** `A G T C H W U Z Y`
   - **Em-ordem:** `G A H C W T U Z Y`
b) **`[EN 17/18 Q6]`** Apresente uma árvore binária correspondente à travessia pós-ordem: `D -> H -> I -> E -> B -> F -> G -> C -> A`.

### 6. `[Exame ER 15/16 Q4 — 2,0 valores]`
Durante as aulas práticas foi implementada a travessia *in-order* na `LinkedBinaryTree` através do código:
```java
public Iterator<T> iteratorInOrder() {
    ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
    inorder(root, tempList);
    return tempList.iterator();
}
```
Porquê que fazemos uso de um `ArrayUnorderedList`?

### 7. `[Exames EN 24/25 Q3 (2v), ER 24/25 Q3 (2v) e ER 24/25 Q8 (2,5v)]`
a) **`[EN 24/25 Q3]`** Para uma Árvore Binária de Pesquisa (BST):
   1. Desenhe a árvore após inserir: `15, 7, 23, 3, 9, 31, 8`.
   2. Mostre o resultado das travessias pré-ordem, em-ordem e pós-ordem.
   3. Se removermos o nó `7`, qual seria o processo e a árvore resultante?
b) **`[ER 24/25 Q3]`** Desenhe a árvore após inserir `25, 10, 35, 5, 15, 30, 40`, compare as suas travessias nível-ordem e pós-ordem e explique como a completude afeta as operações.
c) **`[ER 24/25 Q8]`** Compare uma BST normal com uma AVL em termos de balanceamento, demonstre uma rotação simples à direita e explique quando é necessária uma rotação dupla em vez de simples.

### 8. `[Exames EN 22/23 Q8 (3v) e EN 23/24 Q8 (3v) — Saíram Iguais nos Dois Anos!]`
Digamos que a árvore apresentada de seguida foi obtida ao inserir o elemento **`42`** numa **árvore AVL**:
```text
          56
         /  \
        9    63
       / \
      6   10
            \
             42
```
Sabendo que a árvore resultante não está balanceada, explique o que é necessário fazer e apresente todos os passos até à árvore resultante.

### 9. `[Exame ER 23/24 Q8 — 3,0 valores]`
Considere a seguinte **árvore AVL**:
```text
          6
         / \
        3   8
       / \
      2   5
```
Agora suponha que inserimos um novo nó contendo **`4`** nesta árvore.
a) Desenhe a árvore resultante com o novo nó `4` antes de qualquer rotação ser feita para reequilibrar a árvore.
b) Apresente **todos os passos das rotações** que seriam realizadas para restaurar a propriedade AVL, desenhando os diagramas que mostrem os resultados sucessivos das rotações realizadas.

### 10. `[Exame Modelo Oficial 2026/2027 — PARTE 1 Q2 (2/3 valores)]`
Considere a seguinte árvore binária de pesquisa que resultou da inserção do elemento **`45`** numa **árvore AVL**:
```text
        20
       /  \
     10    30
          /  \
        25    40
                \
                 45 (inserido)
```
Sabendo que a árvore resultante não está balanceada, calcule os fatores de balanceamento, identifique o nó desbalanceado e o tipo de rotação necessária, explique o processo de rebalanceamento e desenhe a árvore resultante, confirmando que satisfaz a propriedade AVL.

---

## Secção B — Resoluções Passo a Passo

### Resolução 1 (`EN 11/12 Q5`, `ER 11/12 Q4–Q5`)
- **a) Árvore Binária Cheia:** Árvore binária em que todos os nós internos possuem exatamente 2 filhos e todas as folhas se encontram exatamente ao mesmo nível (possui o nº máximo de nós `2^(d+1) - 1` para a sua altura `d`).
- **b) Árvore Binária Completa:** Árvore binária onde todos os níveis estão totalmente preenchidos exceto possivelmente o último nível, sendo esse último nível preenchido estritamente da esquerda para a direita sem espaços vazios.
- **c) Propriedades:** Possui uma única raiz (nível 0); cada nó tem 0, 1 ou 2 filhos; cada nó exceto a raiz tem exatamente um pai (existe um caminho único da raiz a qualquer nó); uma árvore cheia de `n` nós tem altura logarítmica `O(log₂ n)`.

### Resolução 2 (`EN 22/23 Q4`)
- **a) Nº máximo de nós de altura `d`:** **`2^(d + 1) - 1`**
- **b) Nº mínimo de nós de altura `d`:** **`d + 1`**
- **c) Altura máxima com `n` nós:** **`n - 1`**
- **d) Altura mínima com `n` nós:** **`⌊log₂(n)⌋`** *(ou `⌈log₂(n + 1)⌉ - 1`)*

### Resolução 3 (`ER 23/24 Q3` e `EN 22/23 Q3`)
- **a) Índice de livro didático (`ER 23/24 Q3`):** **Árvore Geral (*General Tree* / árvore `n`-ária)**, porque modela diretamente uma hierarquia com vários níveis (Livro → Capítulos → Secções → Subsecções) onde cada nó pai pode ter um número arbitrário e variável de filhos mantendo a sua ordem.
- **b) Contactos ordenados por apelido (`EN 22/23 Q3`):** **Árvore Binária de Pesquisa Auto-Balanceada (`Árvore AVL`)**, porque mantém as entradas permanentemente ordenadas pelo apelido (permitindo listagem alfabética *in-order* em `O(n)`) enquanto garante inserção, remoção e pesquisa por apelido em **`O(log n)` no pior caso** (evitando o `O(n)` de inserção/remoção numa `OrderedList` e a possível degeneração `O(n)` de uma BST simples).

### Resolução 4 (Travessias das 3 Árvores de Exame)
- **Árvore I (`EN 11/12` e `ER 11/12`):**
  - Pré-ordem: **`A, B, C, D, E, F, G, H, I`**
  - Em-ordem: **`B, C, A, F, E, G, D, I, H`**
  - Pós-ordem: **`C, B, F, G, E, I, H, D, A`**
  - Nível-ordem: **`A, B, D, C, E, H, F, G, I`**
- **Árvore II (`EN 22/23 Q5`):**
  - Pré-ordem: **`A, B, D, G, E, H, I, C, F, J`**
  - Em-ordem: **`G, D, B, H, E, I, A, C, J, F`**
  - Pós-ordem: **`G, D, H, I, E, B, J, F, C, A`**
- **Árvore III (`ER 23/24 Q5`):**
  - Pré-ordem: **`J, F, C, A, D, G, P, X, S`**
  - Em-ordem: **`A, C, D, F, G, J, P, S, X`**
  - Pós-ordem: **`A, D, C, G, F, S, X, P, J`**

### Resolução 5 (`EN 23/24 Q5` e `EN 17/18 Q6`)
- **a) Reconstrução `EN 23/24 Q5` (Pré: `A G T C H W U Z Y` | Em: `G A H C W T U Z Y`):**
  1. 1.º da Pré = **`A`** (Raiz). Na Em-ordem: esquerda de `A` = **`G`**; direita de `A` = `H C W T U Z Y`.
  2. Direita de `A` tem Pré `T C H W U Z Y` → raiz é **`T`**! Na Em-ordem (`H C W | T | U Z Y`): esquerda de `T` = `H C W` (Pré `C H W` → raiz **`C`**, esq **`H`**, dir **`W`**); direita de `T` = `U Z Y` (Pré `U Z Y`, Em `U Z Y` → raiz **`U`** sem esq e com dir `Z Y`; Pré `Z Y`, Em `Z Y` → **`Z`** sem esq e com dir **`Y`**!):
     ```text
             A
            / \
           G   T
              / \
             C   U
            / \   \
           H   W   Z
                    \
                     Y
     ```
- **b) `EN 17/18 Q6` (`D -> H -> I -> E -> B -> F -> G -> C -> A`):** Raiz `A`; filho esq `B` (com esq `D` e dir `E` [filhos `H` e `I`]); filho dir `C` (com filhos `F` e `G`).

### Resolução 6 (`ER 15/16 Q4`)
Porque durante a chamada recursiva `inorder(root, tempList)`, os elementos visitados precisam de ser guardados sequencialmente pela ordem exata da visita numa coleção auxiliar que implemente `Iterable`/`Iterator`. A `ArrayUnorderedList` permite adicionar cada nó no fim (`addToRear`) em tempo constante `O(1)` amortizado, devolvendo depois `tempList.iterator()`.

### Resolução 7 (`EN 24/25 Q3`, `ER 24/25 Q3` e `Q8`)
- **a) `EN 24/25 Q3` (`15, 7, 23, 3, 9, 31, 8`):** Raiz `15`; esq `7` (`3` e `9` [com esq `8`]); dir `23` (com dir `31`).
  - Pré: `15, 7, 3, 9, 8, 23, 31` | Em: `3, 7, 8, 9, 15, 23, 31` | Pós: `3, 8, 9, 7, 31, 23, 15`.
  - **Remover `7` (2 filhos):** Procura-se o **sucessor em-ordem** de `7` (menor da subárvore direita `9` → **`8`**). `8` sobe para o lugar de `7` (ficando com esq `3` e dir `9`, e `9` passa a folha!).
- **b) `ER 24/25 Q3` (`25, 10, 35, 5, 15, 30, 40`):** Forma uma árvore binária cheia/completa perfeita de 3 níveis! Nível-ordem: `25, 10, 35, 5, 15, 30, 40` (topo para base); Pós-ordem: `5, 15, 10, 30, 40, 35, 25` (folhas antes dos pais). A completude garante altura mínima `⌊log₂ n⌋` (`O(log n)`) e armazenamento contíguo em array sem buracos.
- **c) `ER 24/25 Q8`:** Uma BST normal não reequilibra os ramos (pior caso `O(n)`), enquanto uma AVL mantém `|FB| <= 1` com rotações (`O(log n)` garantido). Usa-se **rotação simples** quando o nó desbalanceado e o filho mais pesado pendem para o mesmo lado (`-2/-1` ou `+2/+1`), e **rotação dupla** quando pendem para lados opostos em ziguezague (`-2/+1` ou `+2/-1`).

### Resolução 8 (`EN 22/23 Q8` e `EN 23/24 Q8` — Inserção de `42` na AVL!)
- Com `FB = h(dir) - h(esq)`: `FB(10) = +1` (dir `42`), `FB(9) = 2 - 0 = +1`? Não: esq de `9` (`6`) tem altura `0` (1 nível), dir de `9` (`10 -> 42`) tem altura `1` (2 níveis) → **`FB(9) = +1`** (altura de `9` é `2`). Na raiz **`56`**: esq (`9`) tem altura `2` (3 níveis), dir (`63`) tem altura `0` (1 nível) → **`FB(56) = 0 - 2 = -2` (desbalanceado!)**.
- Como `FB(56) = -2` e o seu filho esquerdo `9` tem sinal oposto `FB(9) = +1` (ziguezague **Esquerda-Direita**), é necessária uma **Rotação Dupla Esquerda-Direita**:
  1. **Passo 1 — Rotação Simples à Esquerda no filho esquerdo (`9`):** (`10` sobe a filho esq de `56`, `9 -> 6` desce para a esq de `10`, `42` fica à dir de `10`):
     ```text
             56
            /  \
          10    63
         /  \
        9    42
       /
      6
     ```
  2. **Passo 2 — Rotação Simples à Direita na raiz (`56`):** (`10` sobe a nova raiz global; `56` desce para a dir de `10` e **adota `42` como filho esquerdo de `56`**!):
     ```text
               10
             /    \
            9      56
           /      /  \
          6      42   63
     ```

### Resolução 9 (`ER 23/24 Q8` — Inserção de `4` na AVL!)
- **a) Antes de rotações:** `4 < 6`, `4 > 3`, `4 < 5` → **`4` entra como filho esquerdo de `5`**!
  ```text
          6
         / \
        3   8
       / \
      2   5
         /
        4
  ```
- **b) Rotações:** `FB(5) = -1`, `FB(3) = +1`, e **`FB(6) = 0 - 2 = -2`**! Como `FB(6) = -2` e `FB(3) = +1` (ziguezague **Esquerda-Direita**), aplica-se **Rotação Dupla Esquerda-Direita**:
  1. **Passo 1 — Rotação Simples à Esquerda no filho esquerdo (`3`):** `5` sobe a filho esq de `6`; `3` desce para a esq de `5`, e **`4` (que era filho esq de `5`) passa a filho direito de `3`**!
     ```text
             6
            / \
           5   8
          /
         3
        / \
       2   4
     ```
  2. **Passo 2 — Rotação Simples à Direita na raiz (`6`):** `5` sobe a nova raiz global e `6` desce para a direita de `5`!
     ```text
               5
             /   \
            3     6
           / \     \
          2   4     8
     ```

### Resolução 10 (`Exame Modelo Oficial 2026/27 — Parte 1 Q2` — Inserção de `45`)
- Fatores (`FB = h(dir) - h(esq)`): `FB(45)=0`, `FB(40)=+1`, `FB(25)=0`, `FB(30)=+1`, `FB(10)=0`, **`FB(20) = +2` (desbalanceado)**.
- Como `FB(20) = +2` e `FB(30) = +1` (mesmo sinal — **Direita-Direita**), aplica-se **Rotação Simples à Esquerda em `20`**: `30` sobe a nova raiz, `20` desce para filho esq de `30` e adota `25` como filho dir de `20`:
  ```text
            30 (FB=0)
          /    \
   (0)  20      40 (+1)
       /  \       \
     10    25      45 (0)
  ```
  Todos os nós têm `FB ∈ {-1, 0, +1}` e ordem BST `10 < 20 < 25 < 30 < 40 < 45` intacta!
