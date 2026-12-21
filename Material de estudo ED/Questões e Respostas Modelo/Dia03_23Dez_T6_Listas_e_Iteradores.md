# Dia 3 (23 dez) — Tema 6: Listas e Padrão Iterator

**Fontes do material:** `Apontamentos_ED_CAP8.pdf` (Cap. 8) | `2024.ED.Aula06.pdf` | `ED.FP05.pdf` | `ListADT.java`, `OrderedListADT.java`, `UnorderedListADT.java`, `ArrayList.java`, `DoubleLinkedList.java` | Exames `EE 13/14` Q9, `EN 17/18` Q2

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica (foco 14 valores)

**Q1. [Hierarquia de Listas e Decisões de Desenho — Ficha FP05 Parte II Ex. 1 e 2 / Cap. 8]**
a) Distinga **Lista Ordenada**, **Lista Não Ordenada** e **Lista Indexada**.
b) Porque é que a interface base `ListADT<T>` **não possui** nenhum método `add(...)`, deixando a adição para `OrderedListADT<T>` e `UnorderedListADT<T>`?
c) Dada a enorme versatilidade das Listas (permitem inserir e remover no início, meio e fim), porque é que não usamos sempre Listas em vez de `Stacks` e `Queues`?

**Q2. [Perguntas Reais de Exame — `EN 17/18` Q2 e `EE 13/14` Q9]**
a) O que é um **Iterador** (`Iterator<T>`), que problema de engenharia de software resolve o padrão *Iterator*, e porque é essencial para programação genérica sobre coleções?
b) Podemos usar **mais do que um iterador em simultâneo** sobre a mesma coleção? Que problemas podem surgir se a coleção for alterada durante a iteração (modificação concorrente) e como é que o mecanismo ***fail-fast*** (`modCount` e `expectedModCount`) os deteta?

**Q3. [Comparação Array vs. Lista Duplamente Ligada em Listas Ordenadas e Iteradores — Cap. 8 / `Resumo_Nei.md`]**
a) Compare `ArrayOrderedList<T>` e `DoubleLinkedOrderedList<T>` na operação `add(T element)`: porque é que ambas têm complexidade `O(n)` no pior caso, apesar de a inserção local numa lista ligada ser `O(1)`? E se na `ArrayOrderedList` usarmos Pesquisa Binária para achar a posição de inserção, `add(T)` passa a ser `O(log n)`? Justifique!
b) Na implementação do método opcional `Iterator.remove()`, qual das duas estruturas (`ArrayList` vs. `DoubleLinkedList`) é mais eficiente e para que serve a variável booleana `okToRemove`?

**Q4. [Inversão de uma `DoubleLinkedOrderedList` — Ficha FP05 Parte II Ex. 3 e Parte I Ex. 3]**
a) O que acontece se tentarmos adicionar a uma `ArrayOrderedList<T>` ou `DoubleLinkedOrderedList<T>` um objeto cuja classe **não** implementa a interface `Comparable`?
b) Se quisermos adicionar a `DoubleLinkedOrderedList<T>` um método `inverter()` que devolva todos os elementos por ordem inversa, porque é que o tipo de retorno **não pode** ser uma `OrderedListADT<T>` com a mesma relação de ordem? Que ADT deve devolver?

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Implementação Completa de um Iterador *Fail-Fast* com `remove()` — Cap. 8.7 / Aula 06]**
Na classe abstrata `ArrayList<T>` do projeto `DataStructures/src`, o método `BasicIterator.remove()` ficou por implementar (`UnsupportedOperationException`), e `ArrayOrderedList.add()` esqueceu-se de incrementar `modCount`.
Escreva a classe interna completa `private class BasicIterator implements Iterator<T>` para `ArrayList<T>` (usando `count`, `list`, `modCount`), incluindo controlo *fail-fast* (`ConcurrentModificationException`) e o método `remove()` coordenado pela flag `okToRemove` (`IllegalStateException`).

**Q6. [Inserção em `ArrayOrderedList<T>` — Cap. 8.5 / `ArrayOrderedList.java`]**
Escreva em Java o método `public void add(T element)` da classe `ArrayOrderedList<T>` (herdando `T[] list`, `int count`, `int modCount` e `expandCapacity()`), sem esquecer a verificação `Comparable` e a atualização de `modCount`.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)**
  - **Lista Ordenada (`OrderedListADT`):** Os elementos são mantidos automaticamente ordenados segundo uma característica intrínseca deles próprios (`Comparable.compareTo`). O cliente apenas chama `add(elem)` e a lista decide a posição.
  - **Lista Não Ordenada (`UnorderedListADT`):** Os elementos não têm ordem intrínseca imposta pela lista; é o cliente quem escolhe a posição relativa ao inserir (`addToFront`, `addToRear`, `addAfter(elem, target)`).
  - **Lista Indexada:** Os elementos são referenciados por uma posição numérica inteira (`0 .. size-1`), deslocando-se os índices quando há inserções/remoções intermédias.
- **b)** Porque **a semântica e a assinatura da inserção são incompatíveis entre os subtipos de lista**: numa lista ordenada `add(T)` determina sozinho o local; numa lista não ordenada é preciso especificar onde (`addToFront`, `addToRear`, `addAfter(elem, target)`); numa indexada pode passar-se um índice `add(int index, T elem)`. Se `ListADT` obrigasse a um `add(T)` genérico único, violaria as regras das subclasses.
- **c)** Pelo princípio da **abstração, segurança e menor privilégio**: usar `StackADT` ou `QueueADT` documenta claramente a intenção do algoritmo (LIFO ou FIFO) e **impede em tempo de compilação** que um programador remova ou insira acidentalmente elementos a meio da estrutura, evitando *bugs* difíceis de rastrear.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a)** Um `Iterator<T>` é um objeto cursor (`hasNext()`, `next()`, `remove()`) que permite percorrer sequencialmente todos os elementos de uma coleção **sem expor a sua representação interna** (seja array, lista ligada, árvore ou grafo). É indispensável para programação genérica (ex.: ciclo `for (T x : colecao)` via `Iterable<T>`) porque permite escrever algoritmos únicos que percorrem qualquer estrutura de dados através da mesma interface uniforme.
- **b)**
  - **Vários iteradores em simultâneo:** **Sim**, desde que todos apenas **leiam** a coleção (`hasNext()`/`next()`), pois cada instância de `Iterator` mantém o seu próprio cursor independente (`current`).
  - **Problema de modificação concorrente:** Se a estrutura for alterada estruturalmente durante a iteração (por outro iterador, outra *thread* ou diretamente na coleção com `lista.remove(...)` / `lista.add(...)`), os cursores dos iteradores ativos ficam dessincronizados (podendo saltar elementos, repetir elementos ou lançar erros de índices/ponteiros inválidos).
  - **Mecanismo *Fail-Fast*:** A coleção mantém um contador inteiro `modCount` incrementado em todas as operações que alteram a estrutura (`add`, `remove`). Ao ser criado, o iterador copia `expectedModCount = modCount`. Antes de cada `next()` ou `remove()`, o iterador verifica `if (modCount != expectedModCount)` e, caso difiram, falha imediatamente de forma limpa lançando **`ConcurrentModificationException`** (e quando a remoção é feita pelo próprio `iterator.remove()`, este atualiza `expectedModCount = modCount` para continuar válido).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a)**
  - Na `DoubleLinkedOrderedList`, inserir o nó após encontrar o local custa `O(1)`, mas **encontrar a posição ordenada** exige percorrer os ponteiros sequencialmente (`O(n)`). Total: `O(n) + O(1) = O(n)`.
  - Na `ArrayOrderedList`, mesmo que usássemos **Pesquisa Binária** para descobrir o índice de inserção em **`O(log n)`** comparações, **`add(T)` continuaria a ser `O(n)`**, porque após descobrir o índice é obrigatório **deslocar (*shift*) todos os elementos maiores uma posição para a direita** no array (`O(n)` cópias)!
- **b)**
  - Em `Iterator.remove()`, a **`DoubleLinkedList` é mais eficiente (`O(1)`)** do que a `ArrayList` (`O(n)`): como o iterador já tem referência direta para o nó acabado de devolver por `next()`, na lista duplamente ligada basta religar os vizinhos (`prev.next = next` e `next.prev = prev`) em `O(1)`, ao passo que na `ArrayList` é preciso puxar todos os elementos seguintes uma casa para a esquerda (`O(n)`).
  - A flag booleana **`okToRemove`** garante o contrato do Java segundo o qual `iterator.remove()` **só pode ser chamado uma única vez por cada chamada a `next()`** (`okToRemove` nasce `false`, passa a `true` em `next()` e volta a `false` em `remove()`, lançando `IllegalStateException` se `remove()` for chamado antes do primeiro `next()` ou duas vezes seguidas).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a)** Se a assinatura da classe não restringir `<T extends Comparable<T>>` em tempo de compilação (como acontece na hierarquia `OrderedListADT<T> extends ListADT<T>`), o método `add(T element)` verifica `instanceof Comparable` ou faz o *cast* `(Comparable<T>) element`, lançando em tempo de execução uma **`ClassCastException`** (ou `IllegalArgumentException` / `NonComparableElementException` se validado explicitamente).
- **b)** Porque uma `OrderedListADT` mantém o invariante de que os seus elementos estão sempre ordenados por `compareTo` crescente — se inseríssemos os elementos do fim para o início numa nova `OrderedList`, o método `add()` voltaria a reordená-los pela ordem original! Por isso, o método `inverter()` deve devolver uma **`UnorderedListADT<T>`** (ex.: `DoubleLinkedUnorderedList<T>` percorrendo de `rear` até `front` com `previous` e fazendo `addToRear`, em `O(n)`), ou um array `T[]` / `Stack`.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

```java
private class BasicIterator implements Iterator<T> {
    private int current = 0;
    private int expectedModCount = modCount;
    private boolean okToRemove = false;

    @Override
    public boolean hasNext() {
        return current < count;
    }

    @Override
    public T next() {
        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        okToRemove = true;
        return list[current++];
    }

    @Override
    public void remove() {
        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        if (!okToRemove) {
            throw new IllegalStateException("next() ainda não foi chamado ou remove() já foi executado.");
        }
        // O elemento a remover está em (current - 1)
        int removeIdx = current - 1;
        for (int i = removeIdx; i < count - 1; i++) {
            list[i] = list[i + 1];
        }
        list[count - 1] = null;
        count--;
        current--; // recua cursor pois os elementos seguintes recuaram 1 posição!
        modCount++;
        expectedModCount = modCount;
        okToRemove = false;
    }
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

```java
@Override
@SuppressWarnings("unchecked")
public void add(T element) {
    if (!(element instanceof Comparable)) {
        throw new IllegalArgumentException("O elemento não é Comparable.");
    }
    if (count == list.length) {
        expandCapacity();
    }

    Comparable<T> compElem = (Comparable<T>) element;

    // Encontrar índice de inserção
    int scan = 0;
    while (scan < count && compElem.compareTo(list[scan]) > 0) {
        scan++;
    }

    // Deslocar elementos maiores uma posição para a direita
    for (int shift = count; shift > scan; shift--) {
        list[shift] = list[shift - 1];
    }

    list[scan] = element;
    count++;
    modCount++; // Essencial para os iteradores fail-fast!
}
```
</details>
