# Dia 4 (24 dez) — Revisão Leve (1h): Consolidação do Bloco Linear e Recursivo (T1 a T7)

**Objetivo deste ficheiro:** Mini-prova rápida de **1 hora** respeitando a proporção oficial **14 valores Teórico + 6 valores Prático**, focada em consolidar toda a primeira metade da UC antes do Natal.

---

## Parte 1 — Mini-Prova de Revisão (T1 a T7) — 20 Valores

### Grupo I — Componente Teórica (14 valores)

**Q1. (3,0 valores) [Tabela Comparativa de Complexidades Big-O]**
Preencha a complexidade temporal assintótica no **pior caso** para cada operação (assumindo que **não** ocorre redimensionamento nos arrays, isto é, há espaço livre disponível, e que as listas ligadas não têm nós sentinela):

| Estrutura | Inserir no início | Inserir no fim | Remover primeiro | Remover último | Pesquisar elemento `x` |
|---|---|---|---|---|---|
| `ArrayUnorderedList` | ? | ? | ? | ? | ? |
| `ArrayOrderedList` *(add ordenado)* | *(n/a — `add(x)`: ?)* | *(n/a)* | ? | ? | ? *(com Pesquisa Binária)* |
| Lista Simplesmente Ligada (`front` + `rear`) | ? | ? | ? | ? | ? |
| `DoubleLinkedUnorderedList` (`front` + `rear`) | ? | ? | ? | ? | ? |

**Q2. (3,5 valores) [Escolha Justificada de ADT]**
Indique e justifique qual o ADT (e implementação concreta: Array/Circular vs. Lista Ligada) mais adequado para cada situação:
a) Buffer de pacotes de rede com capacidade máxima fixa conhecida à partida (`1024` pacotes), onde os pacotes saem estritamente pela ordem de chegada em tempo `O(1)` sem alocações dinâmicas de objetos nó.
b) Histórico de navegação (*Back* / *Forward*) de um browser web onde apenas se empilham e desempilham páginas visitadas sem limite máximo previsível.
c) Lista de inscritos numa corrida onde os atletas vão chegando e têm de ficar imediatamente ordenados pelo seu tempo de qualificação, sendo frequente remover atletas a meio da tabela através de um `Iterator`.

**Q3. (4,0 valores) [Questões Rápidas de Conceitos Críticos]**
a) Explique como um `Iterator` deteta modificações concorrentes na coleção e que exceção lança.
b) Na expressão Postfix `10 4 2 - / 3 +`, qual o valor final e qual a altura máxima atingida pela `Stack` durante a avaliação?
c) Porque é que `ArrayList<Integer>` não pode ser atribuído a uma variável `ArrayList<Number>`, embora `Integer[]` possa ser atribuído a `Number[]`?
d) Qual o número exato de movimentos nas Torres de Hanói para `N = 5` discos e porque dizemos que o algoritmo não escala para `N = 64`?

**Q4. (3,5 valores) [Análise Assintótica]**
Determine e justifique a complexidade `Big-O` de:
a) `f(n) = 12n² log₂(n) + 99n² + 500n`
b) Percorrer com um ciclo `for-each` (via `Iterator`) todos os `n` elementos de uma `DoubleLinkedList` e, para cada um, chamar `outraListaArray.addToFront(elem)` numa `ArrayUnorderedList` que acaba por acumular esses `n` elementos.

---

### Grupo II — Componente Prática / Código Java (6 valores)

**Q5. (3,0 valores) [Manipulação de Ponteiros em Lista Duplamente Ligada]**
Considere uma lista duplamente ligada com atributos `DoubleLinearNode<T> front`, `DoubleLinearNode<T> rear` e `int count` (sem nós sentinela). Escreva em Java o método `public T removeLast() throws EmptyCollectionException` tratando corretamente os casos de lista vazia, lista com 1 único elemento e lista com 2 ou mais elementos.

**Q6. (3,0 valores) [Método Recursivo sobre Lista Simplesmente Ligada]**
Usando `LinearNode<Integer>` (`getElement()`, `getNext()`), escreva um método recursivo `public int contarPares()` (com auxiliar privado recursivo) que devolve quantos números pares existem na lista, sem ciclos `for`/`while`, e indique a sua complexidade temporal e espacial.

---

## Parte 2 — Respostas Modelo e Cotação

<details>
<summary><strong>Ver Resposta Modelo — Q1 (3,0 valores)</strong></summary>

| Estrutura | Inserir no início | Inserir no fim | Remover primeiro | Remover último | Pesquisar `x` |
|---|---|---|---|---|---|
| `ArrayUnorderedList` | `O(n)` *(shift dir.)* | `O(1)` | `O(n)` *(shift esq.)* | `O(1)` | `O(n)` |
| `ArrayOrderedList` | `add(x)`: `O(n)` *(shift)* | — | `O(n)` *(shift esq.)* | `O(1)` | `O(log n)` *(binária)* |
| Simplesmente Ligada (`front`+`rear`) | `O(1)` | `O(1)` | `O(1)` | **`O(n)`** *(achar penúltimo)* | `O(n)` |
| `DoubleLinkedUnorderedList` (`front`+`rear`) | `O(1)` | `O(1)` | `O(1)` | **`O(1)`** *(via `rear.prev`)* | `O(n)` |
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2 (3,5 valores)</strong></summary>

- **a)** **`QueueADT` implementada com `CircularArrayQueue`:** Política FIFO obrigatória, `enqueue` e `dequeue` em `O(1)`, e como a capacidade máxima `1024` é fixa e conhecida, o array circular pré-alocado evita completamente *shifts*, redimensionamentos e a sobrecarga de criar/libertar objetos `LinearNode` no *Garbage Collector*.
- **b)** **Duas `StackADT` implementadas com `LinkedStack`** (uma pilha *Back* e uma pilha *Forward*): Política LIFO natural (`O(1)` estrito em `push`/`pop`), crescendo e encolhendo dinamicamente sem desperdiçar capacidade pré-alocada nem sofrer pausas de `expandCapacity()`.
- **c)** **`OrderedListADT` implementada com `DoubleLinkedOrderedList`:** Mantém automaticamente a ordenação intrínseca pelos tempos (`Comparable`), e permite remoções a meio via `Iterator.remove()` em **`O(1)`** (sem os deslocamentos `O(n)` de um array).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3 (4,0 valores)</strong></summary>

- **a)** A coleção mantém o contador `modCount` (incrementado em cada alteração estrutural) e o iterador guarda `expectedModCount = modCount` quando é instanciado. Se antes de `next()`/`remove()` verificar `modCount != expectedModCount`, lança **`ConcurrentModificationException`**.
- **b)** Traçagem de `10 4 2 - / 3 +`:
  - `push(10)` `[10]` → `push(4)` `[10, 4]` → `push(2)` `[10, 4, 2]` (**altura máxima = 3 elementos**)
  - `-`: `4 - 2 = 2` → `[10, 2]`
  - `/`: `10 / 2 = 5` → `[5]`
  - `push(3)` → `[5, 3]`
  - `+`: `5 + 3 = 8` → `[8]`. **Resultado = `8`**, altura máxima = **`3`**.
- **c)** Porque em Java os **arrays são covariantes** (verificando o tipo real em *runtime* e lançando `ArrayStoreException` se violado), enquanto os **genéricos são invariantes** para garantir segurança total de tipos em **tempo de compilação** (visto que o *Type Erasure* apaga os parâmetros genéricos em *runtime*).
- **d)** `2⁵ - 1 = 31` movimentos. Para `N = 64`, seriam `2⁶⁴ - 1 ≈ 1,84 × 10¹⁹` movimentos (crescimento exponencial `O(2ⁿ)`), o que levaria centenas de milhares de milhões de anos mesmo a milhares de movimentos por segundo.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4 (3,5 valores)</strong></summary>

- **a)** Como `n² log₂(n)` domina `n²` e `n` quando `n → ∞`, a complexidade é **`O(n² log n)`**.
- **b)** O iterador avança em `O(1)` por cada um dos `n` elementos da `DoubleLinkedList`, mas em cada passo `i` (`0 .. n-1`) a chamada `outraListaArray.addToFront(elem)` tem de deslocar todos os `i` elementos já presentes no array uma posição para a direita (`0 + 1 + 2 + ... + (n-1) = n(n-1)/2` deslocamentos). Logo, a complexidade total é **`O(n²)`**! *(Se usasse `addToRear`, seria `O(n)`).*
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5 (3,0 valores)</strong></summary>

```java
public T removeLast() throws EmptyCollectionException {
    if (isEmpty()) { // count == 0 ou rear == null
        throw new EmptyCollectionException("A lista está vazia.");
    }

    T result = rear.getElement();

    if (count == 1) { // ou front == rear
        front = null;
        rear = null;
    } else {
        DoubleLinearNode<T> newRear = rear.getPrevious();
        newRear.setNext(null);
        rear.setPrevious(null); // isola nó removido para GC
        rear = newRear;
    }

    count--;
    modCount++;
    return result;
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6 (3,0 valores)</strong></summary>

```java
public int contarPares() {
    return contarParesRec(this.front);
}

private int contarParesRec(LinearNode<Integer> atual) {
    if (atual == null) {
        return 0; // Caso base
    }
    int somaAtual = (atual.getElement() % 2 == 0) ? 1 : 0;
    return somaAtual + contarParesRec(atual.getNext());
}
```
- **Complexidade Temporal:** **`O(n)`** (visita cada nó exatamente uma vez).
- **Complexidade Espacial:** **`O(n)`** na *Call Stack* (devido aos `n + 1` *stack frames* empilhados até atingir `null`).
</details>
