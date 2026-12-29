# Dia 1 (28 Dez) — Todos os Exercícios Reais de Exame (Fundamentos, `Big-O`, Estruturas Lineares e Parte 2)

> **Instrução:** Tenta resolver todos os exercícios da **Secção A** numa folha antes de passares para a **Secção B (Resoluções Passo a Passo)**.

---

## Secção A — Enunciados dos Exames Anteriores e Exame Modelo Oficial

### 1. `[Exames EN 11/12 Q1 e EN 12/13 Q1 — 2 valores]`
O que são estruturas lineares e não lineares? Indique e descreva sucintamente as que conhece.

### 2. `[Exames EN 22/23 Q1 (1,5v), EN 17/18 Q3 (1,5v) e EN 24/25 Q9 (1,5v)]`
a) O que entende por Tipo de Dados Abstrato (ADT)?
b) As interfaces `ListADT`, `StackADT` e `QueueADT` são ADTs. Como é que o encapsulamento beneficia a implementação e utilização de ADTs?

### 3. `[Exame EN 22/23 Q2 — 2,5 valores]`
Considere uma **lista ordenada duplamente ligada e circular** em que o elemento à cabeça aponta para o menor elemento da lista.
a) Qual é a complexidade assintótica de encontrar o menor elemento da lista?
b) Qual é a complexidade assintótica de encontrar o maior elemento da lista?
c) Qual é a complexidade assintótica de determinar se um dado elemento `e` aparece na lista?
d) Qual é a complexidade assintótica de encontrar o elemento mediano na lista?
e) Qual é a complexidade assintótica de excluir um determinado elemento `e` na lista (sem incluir o custo de encontrá-lo)?

### 4. `[Exame EN 23/24 Q1 — 1,5 valores]`
Preencha a seguinte tabela de complexidades assintóticas para cada uma das estruturas e operações fornecidas:

| Operação | Lista simplesmente ligada ordenada | `ArrayList` ordenado | Lista duplamente ligada ordenada |
|---|---|---|---|
| encontrar o menor elemento | | | |
| encontrar o maior elemento | | | |
| pesquisar por um determinado elemento | | | |
| remover um determinado elemento *(sem custo de o encontrar)* | | | |
| encontrar o elemento a meio | | | |

*Na lista simplesmente ligada ordenada assumir que os elementos estão ordenados do mais pequeno para o maior e não existe nenhuma referência para a cauda (`tail`).*

### 5. `[Exame ER 23/24 Q1 (1,5v), EN 24/25 Q2a/c e ER 24/25 Q2a/c]`
a) Determine por análise assintótica a complexidade de `f(n) = 8n² + 5n + 12` e de `g(n) = 3n³ + n² + 5n + 2`, explicando porque a análise do caso médio é geralmente mais relevante que o pior caso (e quando o pior caso é indispensável).
b) **`[ER 23/24 Q1]`** Qual a complexidade assintótica para o fragmento de código apresentado de seguida? **Apresentar uma justificação.**
```java
int count = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        if ((j % 2) == 0) {
            for (int k = 1; k < n; k++)
                count++;
        } else {
            for (int l = 0; l < j; l++)
                count++;
        }
    }
}
```

### 6. `[Exame EN 24/25 Q1 — 2,0 valores]`
Considere a implementação de uma lista duplamente ligada:
a) Compare-a com uma lista simplesmente ligada em termos de memória e operações.
b) Explique a utilidade dos nós sentinela neste tipo de estrutura.
c) Em que situações seria mais vantajoso usar uma lista duplamente ligada versus uma simplesmente ligada?

### 7. `[Exames EN 14/15 Q1 (3v), EN 15/16 Q2 (3v) e EN 17/18 Q1 (2v)]`
Considere uma estrutura linear simplesmente ligada cujo primeiro nó é `front`, admitindo que existe a classe `LinearNode<T>` (`getElement()`, `getNext()`, `setNext(...)`):
a) **`[EN 15/16 Q2a]`** Escreva o código Java necessário para adicionar um elemento mantendo a **lista ordenada** crescente.
b) **`[EN 14/15 Q1a]`** Escreva o código Java necessário para remover um elemento específico `target` da lista.
c) **`[EN 17/18 Q1]`** Admitindo que a lista está ordenada crescente, escreva o código Java para verificar se um elemento `target` existe ou não na lista.

### 8. `[Exame EN 17/18 Q4 — 2,0 valores]`
Dadas duas listas ordenadas `A = [1, 3, 5, 7, 9]` e `B = [2, 4, 6, 8, 10]`:
a) Apresente um algoritmo para juntar (*merge*) duas listas ordenadas numa única lista ordenada.
b) Realize a traçagem do algoritmo para `A` e `B`.

### 9. `[Exames EN 14/15 Q3 (2v), ER 24/25 Q1 (2v) e ER 24/25 Q5 (2v)]`
a) Compare `LinkedStack` (com nós simplesmente ligados vs. duplamente ligados) e `ArrayStack` em eficiência, memória e processo de redimensionamento.
b) Explique como uma `Stack` avalia expressões Postfix e demonstre passo a passo para: `'8 2 3 * + 7 / 1 -'`.
c) Explique como usar uma `Stack` para validar parênteses em `'((2+3)*(4-1))'`, tratando parênteses vazios `'()'` e expressões incompletas.

### 10. `[Exame Modelo Oficial 2026/2027 — PARTE 1 Q1 (2v) e EN 24/25 Q5 (2v)]`
Considere uma **fila (`Queue` — FIFO)** implementada como um **array circular** de capacidade fixa `N`, com índices de início e de fim.
a) Porque é que uma implementação circular é preferível a um array linear simples numa `Queue`?
b) Determine e justifique a complexidade assintótica das seguintes operações:
   1. Inserir um elemento no fim da fila (`enqueue`), estando a fila não cheia;
   2. Remover o elemento do início da fila (`dequeue`);
   3. Consultar o elemento do início sem o remover;
   4. Verificar se um determinado elemento existe na fila;
   5. Duplicar a capacidade do array quando a fila fica cheia.

### 11. `[Exames EE 13/14 Q9 (2v), EN 17/18 Q2 (1,5v) e ER 24/25 Q9 (1,5v)]`
a) Para que serve um `Iterator` e como resolve o problema de percorrer diferentes estruturas de dados em programação genérica?
b) Podemos usar mais do que um iterador em simultâneo sobre a mesma coleção? Explique o conceito de **modificação concorrente** e como é detetado.

### 12. `[Exame Modelo Oficial do Professor 2026/2027 — PARTE 2 Completa (6 valores)]`
As interfaces das ADT da UC podem ser estendidas, mas não alteradas.
```java
public interface Recurso {
    String getTipo(); // "AGUA", "CORDA", "KIT"
    int getValor();   // agua=2, corda=3, kit=5 (pontos no fim se não for usado)
    boolean podeUsar(Jogo j);
    void usar(Jogo j);
}
public class Jogo {
    private Local localAtual;
    private double tempoRestante;
    private StackADT<Recurso> mochila;              // toString lista do topo para a base
    private UnorderedListADT<Recurso> recursosUsados;
    public int valorRecursosNaoUsados() { /* soma getValor() dos recursos na mochila */ }
}
```
- `agua`: dá `+3` unidades de tempo, pode ser sempre usada, vale `2` pontos se não usada;
- `kit`: só pode ser usado se houver sobrevivente disponível no `localAtual`, vale `5` pontos se não usado.
- **Regra:** O último recurso apanhado é o primeiro a poder ser usado. **Se o recurso do topo não puder ser usado, a ação é inválida: nada muda** e devolve `false`.

Considere a implementação:
```java
public boolean usarRecurso() throws EmptyCollectionException {
    Recurso r = mochila.pop();
    if (!r.podeUsar(this)) { return false; }
    r.usar(this);
    recursosUsados.addToRear(r);
    return true;
}
```
**12.1 (2 val.)** O jogador está na `Floresta` (onde **não há sobreviventes**), com `tempoRestante = 2`, mochila vazia:
```java
mochila.push(agua);
mochila.push(kit);
boolean ok1 = usarRecurso();          // (1)
boolean ok2 = usarRecurso();          // (2)
int valor = valorRecursosNaoUsados(); // (3)
```
a) Indique o valor devolvido em `(1)`, `(2)` e `(3)`, o `toString` da mochila e o tempo restante depois de cada um.
b) Explique o que está errado e que regra do enunciado foi violada.
c) Apresente uma correção para `usarRecurso()`.
d) Com a implementação corrigida, o que devolveriam `(1)`, `(2)` e `(3)`? O que teria o jogador de fazer para conseguir usar a água?

**12.2 (2 val.)** Duas abordagens para listar a mochila e somar o seu valor:
- **A.** `MochilaADT extends StackADT<Recurso>` acrescenta `UnorderedListADT<Recurso> listar()` e `int valorTotal()`, implementados apenas com `push`, `pop` e uma estrutura auxiliar.
- **B.** `Mochila implements StackADT<Recurso>, Iterable<Recurso>` guarda os recursos numa `DoubleUnorderedList`: `push` é `addToFront`, `pop` é `removeFirst`, `peek` é `first`. Listar e somar usam o iterador.

a) Descreva o algoritmo de `listar` na abordagem **A** e indique que estrutura auxiliar tem de usar.
b) Mostre o que aconteceria à mochila `[kit, agua]` se a estrutura auxiliar fosse uma **fila (`Queue`)**, e que consequência isso teria nas regras do jogo.
c) Indique a complexidade temporal, no pior caso, de apanhar, usar, mostrar o estado e calcular o valor final, em cada abordagem.
d) Sabendo que o estado é mostrado em todos os turnos, qual das abordagens escolheria? Justifique.

---

## Secção B — Resoluções Passo a Passo

### Resolução 1 (`EN 11/12 Q1` / `EN 12/13 Q1`)
- **Estruturas Lineares:** Armazenam dados sequencialmente (cada elemento tem um único antecessor e sucessor): **Listas** (acesso e manipulação em qualquer posição, ordenadas ou não), **Stacks / Pilhas** (LIFO — inserção e remoção apenas no topo) e **Queues / Filas** (FIFO — inserção na traseira `rear` e remoção na frente `front`).
- **Estruturas Não Lineares:** Armazenam dados sem sequência linear única: **Árvores Gerais e Binárias** (hierarquia pai-filhos a partir de uma raiz), **BST / AVL** (árvores binárias ordenadas para pesquisa rápida), **Heaps** (árvores completas com ordem parcial pai-filho para prioridades), **Grafos** (vértices ligados por arestas em rede) e **Tabelas de Hash** (acesso direto `O(1)` via função de hash).

### Resolução 2 (`EN 22/23 Q1` / `EN 17/18 Q3` / `EN 24/25 Q9`)
- **a)** Um **ADT** é um modelo conceptual/matemático de dados definido apenas pelo **conjunto de operações** e pelo seu comportamento (*o que faz*), independentemente da representação interna (*como faz*).
- **b)** O **encapsulamento** oculta a estrutura física (`private`), impedindo que código externo corrompa os dados (ex.: remover do meio de uma `Stack`) e permitindo substituir uma implementação por outra (ex.: `ArrayStack` por `LinkedStack`) sem alterar o programa cliente.

### Resolução 3 (`EN 22/23 Q2`)
- **a) Menor elemento:** **`O(1)`** (`head` aponta diretamente para o menor).
- **b) Maior elemento:** **`O(1)`** (por ser duplamente ligada e circular, `head.previous` é o último/maior!).
- **c) Verificar se `e` aparece:** **`O(n)`** (sem acesso indexado direto ao meio, percorre ponteiros sequencialmente).
- **d) Elemento mediano:** **`O(n)`** (percorre `n/2` ponteiros desde `head`).
- **e) Excluir `e` (sem custo de o encontrar):** **`O(1)`** (religa `no.previous.next = no.next` e `no.next.previous = no.previous`).

### Resolução 4 (`EN 23/24 Q1`)

| Operação | Lista simplesmente ligada ordenada *(sem `tail`)* | `ArrayList` ordenado | Lista duplamente ligada ordenada |
|---|---|---|---|
| **encontrar o menor elemento** | **`O(1)`** | **`O(1)`** | **`O(1)`** |
| **encontrar o maior elemento** | **`O(n)`** | **`O(1)`** | **`O(1)`** |
| **pesquisar um elemento** | **`O(n)`** | **`O(log n)`** *(pesquisa binária)* | **`O(n)`** |
| **remover (sem custo de achar)** | **`O(n)`** *(achar anterior!)* | **`O(n)`** *(deslocamentos)* | **`O(1)`** *(religar `prev`/`next`)* |
| **encontrar elemento a meio** | **`O(n)`** | **`O(1)`** *(`list[count/2]`)* | **`O(n)`** |

### Resolução 5 (`ER 23/24 Q1` / `EN 24/25 Q2` / `ER 24/25 Q2`)
- **a)** `f(n) = 8n² + 5n + 12` → **`O(n²)`**; `g(n) = 3n³ + n² + 5n + 2` → **`O(n³)`** (retém-se o termo dominante e ignoram-se constantes). O **caso médio** representa o comportamento realista na utilização normal, enquanto o **pior caso** é obrigatório em sistemas críticos de tempo real onde nenhum atraso acima do limite é tolerado.
- **b) Código de `ER 23/24 Q1`:**
  - O ciclo externo `i` corre **`n` vezes**.
  - Dentro de cada `i`, `j` vai de `0` a `n - 1`:
    - Para os **`n / 2` valores pares de `j`**: o ciclo `k` executa `n - 1` vezes → `(n / 2) × (n - 1) ≈ n² / 2` operações.
    - Para os **`n / 2` valores ímpares de `j`** (`j = 1, 3, 5, ..., n-1`): o ciclo `l` executa `j` vezes → soma `1 + 3 + 5 + ... ≈ n² / 4` operações.
  - Logo, por cada iteração de `i`, o bloco interno executa `n²/2 + n²/4 = (3/4)n² = Θ(n²)` operações.
  - Multiplicando pelas `n` iterações do ciclo externo `i`: `n × Θ(n²) = (3/4)n³` → Complexidade **`O(n³)`**!

### Resolução 6 (`EN 24/25 Q1`)
- **a)** A duplamente ligada gasta mais memória por nó (**2 referências**: `next` e `previous`, contra 1 na simples), mas permite travessia nos dois sentidos e remoção em `O(1)` no fim (`removeLast`) ou de um nó já localizado.
- **b)** **Nós sentinela** (*dummy nodes* fixos no início e fim sem dados válidos) eliminam casos especiais de fronteira (lista vazia, inserção/remoção no 1.º ou último nó), simplificando o código e prevenindo `NullPointerException`.
- **c)** É mais vantajosa quando precisamos de percorrer para a frente e para trás (histórico/editor), fazer `removeLast()` em `O(1)` ou `Iterator.remove()` em `O(1)`. *(Nota: para uma `Queue` simples basta lista simplesmente ligada com `front` e `rear`!).*

### Resolução 7 (`EN 15/16 Q2a`, `EN 14/15 Q1a`, `EN 17/18 Q1`)
```java
// a) Adicionar em lista simplesmente ligada ordenada crescente
public void addOrdenado(T elem) {
    Comparable<T> comp = (Comparable<T>) elem;
    LinearNode<T> novo = new LinearNode<>(elem);
    if (front == null || comp.compareTo(front.getElement()) <= 0) {
        novo.setNext(front);
        front = novo;
    } else {
        LinearNode<T> prev = front;
        LinearNode<T> curr = front.getNext();
        while (curr != null && comp.compareTo(curr.getElement()) > 0) {
            prev = curr;
            curr = curr.getNext();
        }
        novo.setNext(curr);
        prev.setNext(novo);
    }
    count++;
}

// b) Remover elemento específico target
public T remover(T target) throws EmptyCollectionException, ElementNotFoundException {
    if (front == null) throw new EmptyCollectionException();
    LinearNode<T> prev = null, curr = front;
    while (curr != null && !target.equals(curr.getElement())) {
        prev = curr;
        curr = curr.getNext();
    }
    if (curr == null) throw new ElementNotFoundException();
    if (curr == front) front = front.getNext();
    else prev.setNext(curr.getNext());
    curr.setNext(null);
    count--;
    return curr.getElement();
}

// c) Verificar se target existe tirando partido da ordenação crescente
public boolean existeOrdenado(T target) {
    Comparable<T> comp = (Comparable<T>) target;
    LinearNode<T> curr = front;
    while (curr != null) {
        int c = comp.compareTo(curr.getElement());
        if (c == 0) return true;
        if (c < 0) return false; // Paragem antecipada: já passou o valor!
        curr = curr.getNext();
    }
    return false;
}
```

### Resolução 8 (`EN 17/18 Q4`)
- **a) Algoritmo:** Manter dois índices `i = 0` (em `A`) e `j = 0` (em `B`). Enquanto `i < A.length && j < B.length`, comparar `A[i]` com `B[j]`, copiar o menor para a lista `C` e avançar o respetivo índice. No fim, copiar os elementos sobrantes da lista que ainda não terminou (`O(n + m)`).
- **b) Traçagem `A=[1,3,5,7,9]`, `B=[2,4,6,8,10]`:**
  `1<2 → [1]` | `3>2 → [1,2]` | `3<4 → [1,2,3]` | `5>4 → [1,2,3,4]` | `5<6 → [1,2,3,4,5]` | `7>6 → [1,2,3,4,5,6]` | `7<8 → [1,2,3,4,5,6,7]` | `9>8 → [1,2,3,4,5,6,7,8]` | `9<10 → [1,2,3,4,5,6,7,8,9]` | sobra `10` de `B` → **`[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]`**.

### Resolução 9 (`EN 14/15 Q3`, `ER 24/25 Q1` e `Q5`)
- **a)** `ArrayStack`: `O(1)` amortizado, sem ponteiros, mas pode desperdiçar espaço livre e quando enche aloca novo array `2×` maior copiando os `n` elementos (`O(n)`). `LinkedStack` simples: `O(1)` estrito sem redimensionamento, gasta 1 referência `next` por nó (a melhor escolha dinâmica; usar nós duplamente ligados numa `Stack` não traz qualquer vantagem e desperdiça memória!).
- **b) Postfix `'8 2 3 * + 7 / 1 -'`:** `[8]` → `[8,2]` → `[8,2,3]` → `*` (`2*3=6`): `[8,6]` → `+` (`8+6=14`): `[14]` → `[14,7]` → `/` (`14/7=2`): `[2]` → `[2,1]` → `-` (`2-1=1`): **`[1]`** (resultado = **`1`**).
- **c) Validar parênteses:** Ao ler `'('` faz `push('(')`; ao ler `')'` falha logo se `stack.isEmpty()` (fecho a mais) ou faz `pop()`. Expressões incompletas `'((2+3)'` são detetadas no fim verificando `stack.isEmpty() == false`. Parênteses vazios `'()'` detetam-se rejeitando `')'` quando o carácter imediatamente anterior na string era `'('`.

### Resolução 10 (`Exame Modelo Oficial 2026/27 Parte 1 Q1` / `EN 24/25 Q5`)
- **a)** Num array linear simples, `dequeue` obriga a deslocar todos os elementos (`O(n)`) ou desperdiça posições no início; o array circular reutiliza o início com `% N` mantendo `O(1)`.
- **b)** **1. `enqueue` (não cheia):** **`O(1)`** (acesso direto `queue[rear]` e `(rear+1)%N`); **2. `dequeue`:** **`O(1)`** (lê `queue[front]` e `(front+1)%N` sem deslocamentos); **3. Consultar início:** **`O(1)`** (`queue[front]`); **4. Verificar se existe:** **`O(n)`** (pesquisa sequencial nos `n` elementos); **5. Duplicar capacidade:** **`O(N)`** (aloca array `2N` e copia todos os `N` elementos pela ordem modular a partir de `front`).

### Resolução 11 (`EE 13/14 Q9` / `EN 17/18 Q2` / `ER 24/25 Q9`)
- **a)** O `Iterator` fornece uma interface única (`hasNext()`, `next()`) para percorrer qualquer coleção sem expor a sua estrutura interna (array, nós ligados ou árvore).
- **b)** Sim, vários iteradores podem ler a mesma coleção em simultâneo (cada um tem o seu cursor). Se a coleção for alterada estruturalmente durante a iteração (**modificação concorrente**), `modCount` passa a diferir do `expectedModCount` guardado no iterador, que lança imediatamente **`ConcurrentModificationException`** (*fail-fast*).

### Resolução 12 (`Exame Modelo Oficial 2026/27 — PARTE 2`)
- **12.1 a)** Após `push(agua); push(kit);` mochila = `[kit, agua]`, tempo = `2`:
  - **`(1)`:** `pop()` tira `kit`, `podeUsar` é `false` → devolve **`false`**, mochila **`[agua]`** (`kit` perdido!), tempo **`2`**.
  - **`(2)`:** `pop()` tira `agua`, usa `agua` (`+3`) → devolve **`true`**, mochila **`[]`**, tempo **`5`**.
  - **`(3)`:** mochila está vazia → devolve **`0`**, mochila **`[]`**, tempo **`5`**.
- **12.1 b)** Faz `mochila.pop()` **antes** de testar `r.podeUsar(this)`, perdendo o recurso do topo e violando *"se não puder ser usado, nada muda"*.
- **12.1 c)** Trocar a 1.ª linha por `Recurso r = mochila.peek(); if (!r.podeUsar(this)) { return false; } mochila.pop();` (mantendo o resto igual).
- **12.1 d)** Com a correção: **`(1)` = `false`**, **`(2)` = `false`**, **`(3)` = `7`** (`5 + 2`). Para usar a `agua`, o jogador tem de mover-se para um local com sobrevivente disponível e usar primeiro o `kit` do topo!
- **12.2 a)** Tem de usar uma **`StackADT<Recurso>` auxiliar**: faz `pop()` de cada recurso da mochila adicionando-o à lista (`addToRear`) e fazendo `push` na `Stack` auxiliar; depois faz `pop` de tudo da `Stack` auxiliar e `push` de volta na mochila (dupla inversão LIFO restaura a ordem original!).
- **12.2 b)** Com uma **Fila (`Queue`)** auxiliar, `kit` entrava 1.º na fila e voltava 1.º para o **fundo** da mochila, ficando a mochila **invertida `[agua, kit]`** e quebrando a regra LIFO do jogo!
- **12.2 c)** Em ambas: apanhar = **`O(1)`** (`O(n)` se `ArrayStack` expandir em A), usar = **`O(1)`** (na mochila), mostrar estado = **`O(n)`**, valor final = **`O(n)`**.
- **12.2 d)** **Abordagem B**, porque mostrar o estado em todos os turnos com um `Iterator` faz apenas 1 leitura `O(n)` com espaço extra `O(1)` sem destruir e reconstruir a pilha (`4n` operações) a cada turno.
