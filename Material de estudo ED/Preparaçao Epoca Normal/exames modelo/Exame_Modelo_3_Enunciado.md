# Exame Modelo 3 — Estruturas de Dados (2026/2027)

- **Unidade Curricular:** Estruturas de Dados (LEI / LSIRC — ESTG / P.Porto)
- **Duração:** 1h 30m | **Observações:** Sem consulta
- **Cotação Total:** 20,0 valores (**Grupo I — Teórica: 14,0 valores** | **Grupo II — Prática / Java: 6,0 valores**)

---

## GRUPO I — Componente Teórica e Traçagem (14,0 valores)

### 1. (2,0 valores) Escolha Crítica de Estruturas de Dados
De entre os ADTs estudados ao longo do semestre, indique e justifique qual escolheria para cada um dos 3 cenários seguintes:
a) **(0,65 val.)** Representar a árvore de diretorias e subdiretorias de um sistema operativo, onde cada pasta pode conter um número arbitrário (`0, 1, 2, ..., k`) de subpastas e ficheiros.
b) **(0,65 val.)** Validar em tempo linear se todas as etiquetas de abertura `<tag>` e fecho `</tag>` num documento XHTML estão devidamente aninhadas pela ordem correta.
c) **(0,70 val.)** Guardar os contribuintes de um país pesquisando-os quase exclusivamente pelo NIF exato **versus** guardar contactos numa agenda onde é obrigatório listar rapidamente todos os contactos por ordem alfabética de apelido. Compare as duas escolhas!

---

### 2. (2,0 valores) Propriedades de Árvores Binárias e Diagnóstico de uma Heap
a) **(1,00 val.)** Assumindo que uma árvore constituída apenas pela raiz tem altura `0` (altura = número de arestas do maior caminho raiz-folha), indique em função de `h` ou de `n`:
   1. O número máximo e o número mínimo de nós numa árvore binária de altura `h`;
   2. A altura máxima e a altura mínima de uma árvore binária com `n` nós (`n >= 1`).
b) **(1,00 val.)** Considere a seguinte árvore binária completa que implementa uma **`MinHeap`**, mas foi fotografada **a meio de uma operação**, encontrando-se temporariamente num estado inconsistente:
```text
          4
        /   \
      15     7
     /  \   /
    9   18 11
```
   1. Identifique qual o par pai-filho que viola a propriedade de `MinHeap` e diga qual das operações (`addElement` ou `removeMin`) está a decorrer. Justifique!
   2. Desenhe a árvore original antes do início dessa operação e a árvore final após a operação terminar.

---

### 3. (2,5 valores) Árvores AVL: Inserção e Remoção com Rebalanceamento
a) **(0,75 val.)** Compare uma **BST tradicional** com uma **Árvore AVL** quanto ao custo de manutenção nas inserções/remoções e às garantias de complexidade no pior caso.
b) **(1,75 val.)** Considere a seguinte **Árvore AVL**:
```text
          25
         /  \
       10    35
      /  \
     5   18
```
   1. **(1,00 val.)** Insira o elemento **`20`** na árvore acima: mostre os fatores de equilíbrio resultantes, identifique a rotação necessária e desenhe **todos os passos intermédios** até à árvore AVL reequilibrada.
   2. **(0,75 val.)** Partindo agora da árvore **original** do enunciado (antes de inserir `20`), suponha que **removemos o nó `35`**: mostre que a raiz `25` fica desequilibrada e desenhe a árvore AVL após a rotação que restaura o equilíbrio.

---

### 4. (2,5 valores) Grafos: Complexidades, Travessias e Análise Crítica
a) **(1,00 val.)** Compare a complexidade **espacial** e a complexidade **temporal de uma travessia BFS/DFS** num grafo com `|V|` vértices e `|E|` arestas quando representado por **Matriz de Adjacências** vs. **Lista de Adjacências**.
b) **(1,50 val.)** Diga se cada uma das duas afirmações seguintes é **Verdadeira** ou **Falsa**, justificando rigorosamente (ou apresentando um contraexemplo):
   1. *"Qualquer array de números ordenado por ordem estritamente crescente representa sempre uma `MinHeap` válida, e qualquer array interno de uma `MinHeap` válida está sempre ordenado por ordem crescente."*
   2. *"Num grafo pesado conexo onde todas as arestas têm pesos positivos e todos distintos entre si, o caminho mais curto entre dois vértices `A` e `B` é sempre único."*

---

### 5. (2,5 valores) Tabelas de Hash: Hash Duplo e Remoção com *Tombstones*
Considere uma Tabela de Hash de tamanho **`t = 11`** (índices `0 .. 10`) inicialmente vazia, utilizando **Endereçamento Aberto com Hash Duplo**:
- Função primária: `f(k) = k mod 11`
- Função secundária (passo): `g(k) = 7 - (k mod 7)`

a) **(1,25 val.)** Insira sequencialmente as chaves **`22, 33, 15, 26, 44`**, mostrando o cálculo de `f(k)`, `g(k)` e os índices sondados em cada colisão, bem como o estado final da tabela.
b) **(0,75 val.)** Suponha que após a alínea a) **removemos a chave `33`** e logo a seguir **pesquisamos a chave `44`**. Explique passo a passo o que aconteceria se a remoção de `33` colocasse simplesmente `null` nessa célula, e como o mecanismo de ***tombstone* (*lazy deletion*)** resolve o problema.
c) **(0,50 val.)** Explique porque é que ao duplicar o tamanho de uma tabela de hash (*redimensionamento dinâmico*) é obrigatório fazer ***rehashing*** de todas as chaves em vez de copiar diretamente o array antigo para o início do novo.

---

### 6. (2,5 valores) Genéricos, Stacks e Queues
a) **(0,75 val.)** Explique o que é o ***Type Erasure*** em Java e porque é que `ArrayList<String>` não é subtipo de `ArrayList<Object>`, ao contrário de `String[]` que é subtipo de `Object[]`.
b) **(0,75 val.)** Que crítica de desenho orientado a objetos é feita nas aulas à classe `java.util.Stack` da biblioteca padrão do Java?
c) **(1,00 val.)** Explique como se implementa uma `QueueADT<T>` usando apenas **duas `Stacks`**, indicando a complexidade temporal de `enqueue` e `dequeue` no pior caso e em termos amortizados.

---

## GRUPO II — Componente Prática / Código Java (6,0 valores)

### 7. (2,0 valores) Auditoria e Correção de *Bugs* em Código Java
Analise os dois métodos abaixo retirados de implementações com erros:

```java
// Método A — em LinkedStack<T> (atributos: LinearNode<T> top, int count)
public T pop() throws EmptyCollectionException {
    if (isEmpty()) throw new EmptyCollectionException("Stack vazia");
    LinearNode<T> temp = top;
    temp.setNext(null);
    top = top.getNext();
    count--;
    return temp.getElement();
}

// Método B — em ArrayOrderedList<T> (herdando T[] list, int count, int modCount)
public void removerPrimeiro SeExistir() {
    if (count > 0) {
        for (int i = 0; i < count; i++) {
            list[i] = list[i + 1];
        }
        count--;
    }
}
```
*(Nota: no Método B considere a assinatura `public void removerPrimeiroSeExistir()`).*
a) **(1,00 val.)** Identifique todos os **erros graves** presentes no **Método A** e no **Método B** (incluindo o que acontece quando `count == list.length`, limpeza de memória e impacto nos iteradores!).
b) **(1,00 val.)** Reescreva ambos os métodos corretamente em Java.

---

### 8. (2,0 valores) Comparação Estrutural Recursiva de Duas Árvores Binárias
Considere a classe `BinaryTreeNode<T>` (`getElement()`, `getLeft()`, `getRight()`). Escreva em Java um método recursivo:
```java
public static <T> boolean arvoresIguais(BinaryTreeNode<T> r1, BinaryTreeNode<T> r2)
```
que devolve `true` se e só se as duas árvores binárias de raízes `r1` e `r2` tiverem **exatamente a mesma forma estrutural** e **elementos iguais (`equals`) em todas as posições correspondentes** (duas árvores vazias `null` são consideradas iguais). Indique a complexidade temporal e espacial no pior caso.

---

### 9. (2,0 valores) Caminho Mais Curto (Menor Nº de Arestas) via BFS num Grafo
Considere uma classe `Graph<T>` representada por matriz de adjacências (`int numVertices`, `T[] vertices`, `boolean[][] adjMatrix`).

Escreva em Java o método:
```java
public Iterator<T> caminhoMaisCurtoBFS(int startIndex, int targetIndex)
```
que utiliza uma `LinkedQueue<Integer>`, um array `boolean[] visited` e um array `int[] predecessor` para encontrar o caminho com **menor número de arestas** entre `startIndex` e `targetIndex`, devolvendo um `Iterator<T>` com os vértices do caminho pela ordem correta desde a origem até ao destino (ou um iterador vazio caso não exista caminho ou os índices sejam inválidos). *(Sugestão: pode usar `addToFront` numa `ArrayUnorderedList<T>` ou uma `LinkedStack<T>` ao reconstruir o caminho a partir de `predecessor[]`).*
