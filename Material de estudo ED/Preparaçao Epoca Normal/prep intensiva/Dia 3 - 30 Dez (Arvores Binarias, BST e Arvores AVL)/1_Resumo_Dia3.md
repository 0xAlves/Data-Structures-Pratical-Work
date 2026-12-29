# Dia 3 (30 Dez) — Resumo Completo: Árvores Binárias, BST e Árvores AVL

> **Objetivo de hoje:** Este é o bloco que **dá mais valores certos na Parte 1 (~5 a 6 valores!)**. No fim de hoje tens de saber de olhos fechados: as 4 fórmulas matemáticas, as 4 travessias, reconstruir uma árvore a partir de 2 travessias, remover um nó numa BST e **fazer as 4 rotações AVL passo a passo**!

---

## 1. Árvores Gerais e Árvores Binárias: Conceitos e Fórmulas (Cap. 12)

- **Árvore Geral (*General Tree*):** Estrutura hierárquica sem ciclos com um nó **raiz** no topo (único sem pai), onde cada nó pode ter **qualquer número de filhos (`0, 1, 2, ..., k`)**.
  - *Quando escolher nos problemas "Qual o ADT mais apropriado?":* **Índice de um livro** (Capítulos → Secções → Subsecções, `ER 23/24 Q3`!), sistema de pastas/diretorias ou organogramas!
- **Árvore Binária:** Cada nó tem **no máximo 2 filhos** (esquerdo e direito). *Nota: numa árvore binária simples NÃO há ordem `< / >` entre valores!*
- **Terminologia e As 4 Fórmulas de Exame (`EN 22/23 Q4`!):**
  - **Folha:** nó com `0` filhos | **Nó interno:** nó com `>= 1` filho | **Nível da raiz:** `0`.
  - **Altura `d` (em nº de arestas do maior caminho raiz–folha: 1 único nó tem altura `0`; árvore vazia `-1`):**
    1. **Nº máximo de nós de altura `d`:** **`2^(d + 1) - 1`** *(árvore cheia)*
    2. **Nº mínimo de nós de altura `d`:** **`d + 1`** *(1 nó por nível — árvore degenerada)*
    3. **Altura máxima com `n` nós:** **`n - 1`** *(degenerada)*
    4. **Altura mínima com `n` nós:** **`⌊log₂(n)⌋`** *(completa/cheia)*
- **Cheia vs. Completa vs. Degenerada:**
  - **Cheia:** Todos os nós internos têm 2 filhos **e** todas as folhas estão no mesmo nível.
  - **Completa:** Cheia até ao penúltimo nível, e o último nível é preenchido **da esquerda para a direita sem buracos**!
  - **Degenerada:** Cada nó tem só 1 filho (vira uma lista ligada, degradando operações para **`O(n)`**).
- **Array Computacional vs. Lista Ligada:**
  - Array (raiz em `0`): Filho esq = **`2i + 1`**, Filho dir = **`2i + 2`**, Pai = **`(i - 1) / 2`**. Excelente para árvores completas (`Heaps`), mas desperdiça imensa memória (`null`s) se a árvore for torta/degenerada.
  - Ligada (`BinaryTreeNode`): `element, left, right` — flexível, sem desperdício em árvores tortas.

---

## 2. As 4 Travessias e Como Reconstruir uma Árvore (`O(n)`)

1. **Pré-ordem (`Pre-Order`):** **`Raiz → Esquerda → Direita`** *(a Raiz aparece sempre em **1.º lugar**!)*
2. **Em-ordem (`In-Order`):** **`Esquerda → Raiz → Direita`** *(a Raiz parte a sequência em `[Esquerda | Raiz | Direita]`!)*
3. **Pós-ordem (`Post-Order`):** **`Esquerda → Direita → Raiz`** *(a Raiz aparece sempre em **último lugar**!)*
4. **Nível-ordem (`Level-Order`):** Nível a nível da esquerda para a direita (usa uma **`Queue`**!).

- **Receita Infalível para Reconstruir Árvore dadas `Pré-ordem` + `Em-ordem` (`EN 23/24 Q5`!):**
  1. Pega na **1.ª letra da Pré-ordem**: essa é a **Raiz**!
  2. Procura essa letra na **Em-ordem**: tudo o que está à **esquerda** dela na Em-ordem pertence à subárvore esquerda; tudo o que está à **direita** pertence à subárvore direita!
  3. Repete o passo 1 e 2 para o bloco da esquerda e para o bloco da direita até ficares com letras isoladas!

---

## 3. Árvores Binárias de Pesquisa — BST (Cap. 13)

- **Regra de Ouro da BST:** Para qualquer nó `X`, **todos** os nós na subárvore esquerda são **`< X`** e **todos** na subárvore direita são **`>= X`**.
  - *Bónus:* Uma travessia **Em-ordem** numa BST dá **sempre os elementos ordenados por ordem crescente**!
- **Como Remover um Nó `X` numa BST (Os 3 Casos):**
  1. **`X` é folha (0 filhos):** Apaga-se (`null`).
  2. **`X` tem 1 só filho:** Esse filho sobe para o lugar de `X`.
  3. **`X` tem 2 filhos (Sai sempre!):** Substitui-se `X` pelo seu **Sucessor Em-Ordem (*In-Order Successor*)** = **vai 1 passo para a DIREITA de `X` e depois desce SEMPRE para a ESQUERDA até não haver mais `left`!** Esse menor valor da subárvore direita sobe para o lugar de `X`!
- **Complexidade da BST normal:** Se estiver equilibrada, `find`, `add`, `remove` são **`O(log n)`**; se inserires números já ordenados (`1, 2, 3, 4...`), fica degenerada e cai para **`O(n)`**!

---

## 4. Árvores AVL e As 4 Rotações Passo a Passo (Sai em 100% dos Exames!)

- **O que é uma AVL:** Uma BST auto-balanceada onde **nenhum nó** pode ter diferença de alturas entre direita e esquerda maior que `1`!
  - *Quando escolher nos problemas "Qual o ADT mais apropriado?":* **Gestão de contactos ordenados por apelido** (`EN 22/23 Q3`!) ou qualquer sistema dinâmico que precise de manter dados ordenados com inserção/remoção/pesquisa garantidas em **`O(log n)`**!
- **Como calcular o Fator de Balanceamento (`FB`):**
  - `FB(nó) = altura(subárvore direita) - altura(subárvore esquerda)` *(onde vazio = `-1`, folha = `0`, ou simplesmente conta níveis da subárvore dir menos níveis da subárvore esq: dá exatamente o mesmo número!)*.
  - Se `FB` for `-1, 0, +1` → OK! Se aparecer **`-2` ou `+2`** (olha sempre para o nó desbalanceado **mais baixo / mais perto do nó inserido**!), tens de rodar:

### As 4 Rotações (Olha para o sinal do Nó `±2` e do seu Filho mais pesado!)

1. **`FB(Pai) = -2` e `FB(Filho Esq) = -1` (Linha reta à Esquerda `\`):**
   - **Rotação Simples à Direita** no Pai: o Filho Esq sobe, o Pai desce para a direita dele (e se o Filho Esq tinha um filho direito, esse passa a filho esquerdo do Pai!).
2. **`FB(Pai) = +2` e `FB(Filho Dir) = +1` (Linha reta à Direita `/`):**
   - **Rotação Simples à Esquerda** no Pai: o Filho Dir sobe, o Pai desce para a esquerda dele (e se o Filho Dir tinha um filho esquerdo, esse passa a filho direito do Pai!).
3. **`FB(Pai) = -2` e `FB(Filho Esq) = +1` (Ziguezague Esquerda-Direita `<` — O MAIS FREQUENTE EM EXAME!):**
   - **Rotação Dupla Esquerda-Direita (2 passos obrigatórios no desenho!):**
     - **Passo 1:** Faz **Rotação Simples à Esquerda** apenas no **Filho Esquerdo** (transforma o `<` numa linha reta `\`)!
     - **Passo 2:** Faz **Rotação Simples à Direita** no **Pai**!
4. **`FB(Pai) = +2` e `FB(Filho Dir) = -1` (Ziguezague Direita-Esquerda `>`):**
   - **Rotação Dupla Direita-Esquerda (2 passos obrigatórios no desenho!):**
     - **Passo 1:** Faz **Rotação Simples à Direita** apenas no **Filho Direito** (transforma o `>` numa linha reta `/`)!
     - **Passo 2:** Faz **Rotação Simples à Esquerda** no **Pai**!

---

## 5. Sintaxe Java de Árvores para a Parte 2

```java
// BinaryTreeADT<T>
arvore.getRoot();             // devolve elemento da raiz
arvore.contains(x);           // true se existir
arvore.size(); arvore.isEmpty();
Iterator<T> it = arvore.iteratorInOrder(); // Em-ordem (numa BST/AVL lista ORDENADO em O(n)!)
// Também existem: iteratorPreOrder(), iteratorPostOrder(), iteratorLevelOrder()

// BinarySearchTreeADT<T> extends BinaryTreeADT<T>
bst.addElement(x);            // insere mantendo ordem BST
bst.removeElement(x);         // remove x
bst.findMin(); bst.findMax(); // menor e maior elemento
bst.removeMin(); bst.removeMax();
```
