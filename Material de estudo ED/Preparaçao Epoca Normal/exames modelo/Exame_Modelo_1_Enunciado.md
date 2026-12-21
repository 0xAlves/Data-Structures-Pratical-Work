# Exame Modelo 1 — Estruturas de Dados (2026/2027)

- **Unidade Curricular:** Estruturas de Dados (LEI / LSIRC — ESTG / P.Porto)
- **Duração:** 1h 30m | **Observações:** Sem consulta
- **Cotação Total:** 20,0 valores (**Grupo I — Teórica: 14,0 valores** | **Grupo II — Prática / Java: 6,0 valores**)

---

## GRUPO I — Componente Teórica e Traçagem (14,0 valores)

### 1. (2,0 valores) Tipos de Dados Abstratos (ADTs) e Seleção de Estruturas
a) **(0,75 val.)** Explique o conceito de **Tipo de Dados Abstrato (ADT)** e de que forma o **encapsulamento** protege a implementação de uma estrutura de dados e beneficia o desenvolvimento de software.
b) **(1,25 val.)** Suponha que pretende implementar o escalonador de tarefas de uma impressora empresarial onde cada documento submetido tem um nível de urgência inteiro (`1` = máxima urgência a `10` = mínima urgência), devendo documentos com a mesma urgência ser impressos por ordem de chegada. De todos os ADTs estudados na UC, qual seria o mais apropriado e como deve ser implementado internamente? Justifique comparando a complexidade das operações principais com uma `OrderedList`.

---

### 2. (2,0 valores) Estruturas Lineares e Complexidade das Operações
a) **(1,25 val.)** Copie e preencha a seguinte tabela com a complexidade temporal assintótica (`Big-O`) no **pior caso** (assumindo que nos arrays existe capacidade livre sem redimensionamento, e que na remoção de um nó dado `p` numa lista ligada já possuímos a referência para `p`):

| Operação | `ArrayStack` | `CircularArrayQueue` | Lista Simplesmente Ligada (`head` + `tail`, não ordenada) | Lista Duplamente Ligada Circular (`head`, ordenada crescente) |
|---|---|---|---|---|
| Inserir elemento (`push` / `enqueue` / `addToRear` / `add`) | | | | |
| Consultar o menor / próximo elemento a sair | | | *(n/a)* | |
| Consultar o maior elemento (na lista ordenada) | *(n/a)* | *(n/a)* | *(n/a)* | |
| Remover no fim (`removeLast`) | *(n/a)* | *(n/a)* | | |
| Remover um nó arbitrário `p` já localizado | *(n/a)* | *(n/a)* | | |

b) **(0,75 val.)** Explique porque é que o método `expandCapacity()` numa `CircularArrayQueue` não pode copiar linearmente índice a índice (`novo[i] = antigo[i]`) mantendo os mesmos valores de `front` e `rear`.

---

### 3. (2,0 valores) Análise Assintótica, Pesquisa e Ordenação
a) **(0,50 val.)** Dado `f(n) = 4n² + 18n log₂(n) + 75`, determine a sua complexidade assintótica `Big-O`, justificando.
b) **(0,75 val.)** Compare os algoritmos **`Selection Sort`** e **`Insertion Sort`** quanto ao comportamento no melhor caso e no pior caso, indicando em que tipo de dados um supera claramente o outro.
c) **(0,75 val.)** Explique porque é que não é eficiente aplicar o algoritmo de **Pesquisa Binária** sobre uma lista ligada ordenada, indicando qual seria a complexidade resultante.

---

### 4. (2,0 valores) Árvores Binárias e Travessias
Uma determinada árvore binária possui simultaneamente as seguintes travessias:
- **Pré-ordem (`Pre-Order`):** `P, F, B, H, G, K, T, R, Z`
- **Em-ordem (`In-Order`):** `B, F, G, H, K, P, R, T, Z`

a) **(1,00 val.)** Reconstrua e desenhe a árvore binária correspondente.
b) **(0,50 val.)** Apresente o resultado das travessias **Pós-ordem (`Post-Order`)** e **Nível-ordem (`Level-Order`)** dessa árvore.
c) **(0,50 val.)** Diga, justificando, se a árvore desenhada é uma **Árvore Binária Cheia**, uma **Árvore Binária Completa** e/ou uma **Árvore Binária de Pesquisa (BST)** (considerando a ordem alfabética `A < B < ... < Z`).

---

### 5. (2,0 valores) Árvores AVL e Rotações
Considere a seguinte **Árvore AVL** equilibrada antes de uma nova inserção:
```text
        30
       /  \
     15    45
          /  \
        38    60
```
Suponha que inserimos o elemento **`36`** nesta árvore.
a) **(0,50 val.)** Desenhe a árvore imediatamente após a inserção do `36` (antes de qualquer rotação) e indique o **fator de equilíbrio** de cada nó (especificando a fórmula que adotou).
b) **(1,50 val.)** Explique porque é que uma rotação simples não resolve o desequilíbrio gerado, identifique a rotação correta e desenhe **todos os passos intermédios** até obter a árvore AVL final balanceada.

---

### 6. (2,0 valores) Grafos: Representações e Travessias
Considere a seguinte **Lista de Adjacências** de um **grafo direcionado**:
- `A -> B, C, E`
- `B -> D`
- `C -> B, F`
- `D -> F`
- `E -> C`
- `F -> (vazio)`

a) **(0,75 val.)** Desenhe o grafo direcionado correspondente e represente-o através de uma **Matriz de Adjacências**.
b) **(1,25 val.)** Indique a ordem exata em que os vértices são visitados a partir do vértice **`A`** (desempatando sempre por ordem alfabética) numa:
   1. **Travessia em Largura (`BFS`)**;
   2. **Travessia em Profundidade (`DFS`)**.

---

### 7. (2,0 valores) Tabelas de Hash
a) **(1,00 val.)** Defina **fator de carga (`λ`)**, explique porque se escolhem **números primos** para o tamanho da tabela no método da divisão (`h(k) = k mod t`), e distinga **Encadeamento** de **Endereçamento Aberto**.
b) **(1,00 val.)** Numa tabela de hash de tamanho **`t = 7`** (índices `0 .. 6`) inicialmente vazia com função `h(k) = k mod 7` e **Endereçamento Aberto por Sondagem Linear**, mostre passo a passo a inserção das chaves `14, 23, 7, 30, 21` e identifique onde se manifesta o fenómeno de **agrupamento primário (*primary clustering*)**.

---

## GRUPO II — Componente Prática / Código Java (6,0 valores)

### 8. (2,0 valores) Remoção de Todas as Ocorrências numa Lista Simplesmente Ligada
Considere uma classe de lista simplesmente ligada não ordenada com os atributos `private LinearNode<T> front;` e `private int count;`, utilizando a classe `LinearNode<T>` (`getElement()`, `getNext()`, `setNext(...)`).

Escreva em Java o método:
```java
public int removerTodasOcorrencias(T target)
```
que percorre a lista **numa única passagem (`O(n)`)**, remove **todos** os nós cujo elemento seja igual a `target` (`target.equals(...)`), atualiza `front` e `count` corretamente (mesmo que existam várias ocorrências seguidas no início, no meio ou no fim da lista) e devolve o número total de elementos removidos (`0` se a lista estiver vazia ou se `target` não existir).

---

### 9. (2,0 valores) Avaliador de Expressões Postfix com `StackADT`
Assumindo que dispõe da interface `StackADT<T>` (`push`, `pop`, `peek`, `isEmpty`, `size`) e da classe `LinkedStack<T>`, escreva em Java um método estático:
```java
public static int avaliarPostfix(String expr) throws EmptyCollectionException
```
que recebe uma expressão Postfix válida ou inválida com números inteiros e operadores `+`, `-`, `*`, `/` separados por espaços (ex.: `"8 2 3 * + 7 / 1 -"`), utiliza uma `StackADT<Integer>` para a avaliar e devolve o resultado inteiro, lançando `IllegalArgumentException` caso faltem operandos para um operador ou sobrem valores a mais na pilha no final.

---

### 10. (2,0 valores) Métodos sobre Árvores Binárias e BST (`LinkedBinarySearchTree`)
Na hierarquia das aulas, `LinkedBinarySearchTree<T>` herda de `LinkedBinaryTree<T>` o atributo `protected BinaryTreeNode<T> root;` (onde `BinaryTreeNode<T>` dispõe de `getElement()`, `getLeft()`, `getRight()`).
a) **(1,25 val.)** Escreva em Java o método `public int altura()` (e o respetivo método auxiliar privado recursivo) que calcula a altura da árvore medida em número de arestas (devolvendo `-1` se a árvore estiver vazia e `0` se tiver apenas a raiz).
b) **(0,75 val.)** Escreva em Java o método iterativo `public T findMax() throws EmptyCollectionException` de `LinkedBinarySearchTree<T>` tirando partido da propriedade de ordenação da BST, e indique a sua complexidade `Big-O` numa árvore equilibrada e numa árvore degenerada.
