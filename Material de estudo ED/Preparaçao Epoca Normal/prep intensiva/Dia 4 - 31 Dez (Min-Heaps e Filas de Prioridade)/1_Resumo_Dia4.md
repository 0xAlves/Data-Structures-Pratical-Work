# Dia 4 (31 Dez) — Resumo Completo: `Min-Heaps`, `Max-Heaps` e Filas de Prioridade ⭐

> **Objetivo de hoje (Dia curto de Ano Novo, mas CRUCIAL!):** O professor mencionou explicitamente as **`Min-Heaps`** para a Parte 1! Hoje ficas a dominar inserção, remoção, diagnóstico de uma Heap "a meio de uma operação" (`ER 23/24 Q4`!), comparação `Heap vs. BST` e a sintaxe `HeapADT` para a Parte 2.

---

## 1. O Que É uma `Heap`? As 2 Regras Obrigatórias (Cap. 14)

Para uma árvore binária ser uma **Heap válida**, tem de cumprir **SIMULTANEAMENTE duas regras**:
1. **Regra Estrutural (Completude):** Tem **obrigatoriamente** de ser uma **Árvore Binária Completa** (todos os níveis cheios exceto o último, e no último nível os nós estão todos encostados **à esquerda sem buracos**!). Isto garante que a altura é **sempre `⌊log₂ n⌋` (`O(log n)`)**!
2. **Regra de Ordenação Parcial (Pai vs. Filhos):**
   - Numa **`Min-Heap`:** Cada nó **Pai é `<=` aos seus Filhos** → o **MENOR elemento está sempre na raiz (`O(1)`)**!
   - Numa **`Max-Heap`:** Cada nó **Pai é `>=` aos seus Filhos** → o **MAIOR elemento está sempre na raiz (`O(1)`)**!
   - *Atenção:* **Não há ordem nenhuma entre o filho esquerdo e o filho direito!** (O esquerdo pode ser maior ou menor que o direito).

---

## 2. Como Inserir e Como Remover Passo a Passo (Desenha Sempre Todos os Passos!)

### 2.1. Inserir um elemento (`addElement` — `O(log n)`)
1. **Onde entra?** Entra **sempre** na **próxima folha livre** do último nível (da esquerda para a direita) para manter a árvore completa!
2. ***Bubble-Up* (`heapifyAdd` — sobe):** Compara o novo nó com o seu **Pai**:
   - Na `Min-Heap`, enquanto `novo < pai`, **troca com o pai** e continua a subir até `novo >= pai` ou chegar à raiz!
   - *(Na `Max-Heap`, troca enquanto `novo > pai`).*

### 2.2. Remover o topo (`removeMin` / `removeMax` — `O(log n)`)
1. Tira o elemento da **raiz** e mete no lugar da raiz a **ÚLTIMA FOLHA** (a folha mais à direita do último nível, apagando essa última folha lá de baixo!).
2. ***Sink-Down* (`heapifyRemove` — desce):** Compara esse nó que está no topo com os seus **dois filhos**:
   - Na `Min-Heap`, olha para os dois filhos e escolhe **o MENOR dos dois filhos**! Se esse menor filho for `< pai`, **troca com esse menor filho** e repete até ser `<=` a ambos os filhos ou chegar a uma folha!
   - *(Na `Max-Heap`, troca com o **MAIOR dos dois filhos** enquanto for menor que ele!).*

---

## 3. Como Resolver a Pergunta da "Heap a Meio de uma Operação Inconsistente" (`ER 23/24 Q4`!)

Se o exame te mostrar uma árvore completa dizendo *"esta Heap está fotografada a meio de uma operação ainda não concluída — qual é a operação (`addElement` ou `removeMin`/`removeMax`)?"*, usa este detetive de 2 passos:
1. **Encontra o único par `(Pai, Filho)` que viola a regra da Heap.**
2. **Vê onde está essa violação:**
   - Durante um **`addElement`**, o elemento novo começa na **última folha** (canto inferior direito dos nós existentes) e só pode subir pelos ancestrais diretos dessa última folha!
   - Se a violação estiver num nó perto do topo/esquerda que **não pertence ao caminho da última folha** (ou se um valor grande/pequeno estiver a descer desde a raiz), então a operação é **`removeMin()` / `removeMax()`** (a última folha já subiu para a raiz, já fez 1 troca para baixo e falta-lhe fazer mais 1 troca com o filho abaixo!) — ou, no caso de um valor novo acabado de colocar numa folha (ou a subir desde essa última folha), é **`addElement()`**!

---

## 4. Perguntas Teóricas Clássicas sobre Heaps

- **Porquê implementar uma Heap num Array e NÃO numa Lista Ligada?**
  1. Como a Heap é **sempre completa**, no array ocupa `0 .. count-1` **sem um único buraco `null` desperdiçado**!
  2. Acha o pai `(i - 1) / 2`, filho esq `2i + 1` e filho dir `2i + 2` e a última folha `tree[count - 1]` instantaneamente em **`O(1)`**, sem gastar memória com **3 ponteiros por nó** (`left, right, parent`) como exige a `LinkedHeap`.
- **`Heap` vs. `Árvore Binária de Pesquisa (BST)` (Pergunta Repetida 3 Vezes!):**
  - **Ordenação:** `BST` tem **ordem total** (`esq < nó <= dir`, travessia *in-order* dá lista ordenada); `Heap` tem **ordem parcial** (`pai <= filhos`, irmãos sem ordem).
  - **Balanceamento:** `BST` simples pode degenerar para `O(n)`; `Heap` é **sempre completa (`O(log n)` garantido)**.
  - **Pesquisa vs. Topo:** Achar o mínimo na `Min-Heap` é **`O(1)`** (mas procurar um valor qualquer é **`O(n)`**); na `BST` equilibrada procurar qualquer valor (ou o mínimo) é **`O(log n)`**.
- **"Um array ordenado de forma ascendente é sempre uma `Min-Heap`?" → SIM!** Porque para qualquer índice `i`, os filhos `2i+1` e `2i+2` estão à frente de `i`, logo num array crescente `A[i] <= A[2i+1]` e `A[i] <= A[2i+2]` sempre! *(Mas o inverso é FALSO: `[2, 9, 5]` é uma `Min-Heap` válida e não está ordenado!).*
- **Fila de Prioridade (`PriorityQueue`):** É o ADT onde sai sempre primeiro o elemento mais prioritário (implementado sobre uma `Min-Heap` onde prioridades iguais desempatam por ordem de chegada **FIFO** graças a um contador sequencial `order`).

---

## 5. Sintaxe Java de `HeapADT` para a Parte 2

```java
// HeapADT<T> extends BinaryTreeADT<T> (Min-Heap!)
heap.addElement(x);      // insere em O(log n)
T min = heap.findMin();  // VÊ o mínimo na raiz em O(1) SEM remover! (USA ANTES DE VALIDAR!)
T saiu = heap.removeMin();// REMOVE e devolve o mínimo em O(log n)
heap.isEmpty(); heap.size();
```
