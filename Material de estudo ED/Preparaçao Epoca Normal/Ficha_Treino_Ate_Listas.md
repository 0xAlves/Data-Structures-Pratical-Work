# Ficha de Treino — Capítulos 3 a 8 + Pesquisas (SEM Recursividade)

> **Âmbito:** Estruturas de Dados e ADTs (Cap. 3), Análise de Eficiência / Big-O (Cap. 4), Estruturas Ligadas (Cap. 5), Stacks (Cap. 6), Queues e Array Circular (Cap. 7), Listas e Padrão `Iterator` (Cap. 8), Pesquisa Linear vs. Binária (Cap. 10) e **Parte 2 (6 valores)** com `StackADT`, `QueueADT`, `ListADT` e `Iterator`.
> **Fontes:** Exclusivamente Exames Anteriores da ESTG, Exame Modelo Oficial 2026/27, Exames Modelo e Apontamentos Oficiais.
> **Como usar:** Responde primeiro a um bloco inteiro (podes escrever diretamente abaixo de cada pergunta). **As resoluções passo a passo estão todas no final do ficheiro** — não espreites antes de tentar!

---

## BLOCO 1 — Conceitos Base, ADTs e Análise Big-O (Cap. 3 e 4)

### 1.1 `[Exames EN 11/12 Q1 e EN 12/13 Q1 — 2,0 val.]`
O que distingue uma **estrutura de dados linear** de uma **estrutura de dados não linear**? Dá 3 exemplos de cada categoria explicando sucintamente a diferença entre eles.

> **A tua resposta:**
>

---

### 1.2 `[Exames EN 22/23 Q1, EN 17/18 Q3 e EN 24/25 Q9 — 1,5 val.]`
a) O que é um **Tipo de Dados Abstrato (ADT)** e qual é a diferença para uma **Estrutura de Dados (ED)**?
b) Como é que o **encapsulamento** beneficia a implementação e utilização de `StackADT`, `QueueADT` e `ListADT`?

> **A tua resposta:**
>

---

### 1.3 `[Exame EN 24/25 Q2 e Apontamentos Cap. 4 — 1,5 val.]`
a) Determina a complexidade Big-O de cada função de crescimento:
   1. `f(n) = 8n² + 5n + 12`
   2. `g(n) = 3n³ + 100n² + 5n + 2`
   3. `h(n) = 12n log n + 50n`
   4. `p(n) = 2ⁿ + 18n² + 3n`
b) Explica porque é que o **caso médio** é o mais usado na maioria dos programas, e dá um exemplo concreto onde garantir o **pior caso** é obrigatório.

> **A tua resposta:**
>

---

### 1.4 `[Estilo Exames EN 23/24 e ER 23/24 — Análise de Ciclos Java]`
Determina a complexidade Big-O de cada excerto de código e **justifica em 1–2 linhas**:

**Código A:**
```java
int s = 0;
for (int i = 0; i < n; i++) {
    s += i;
}
for (int j = 0; j < n; j++) {
    for (int k = j; k < n; k++) {
        s++;
    }
}
```

**Código B:**
```java
int x = 0;
for (int i = 1; i < n; i = i * 2) {
    for (int j = 0; j < n; j++) {
        x++;
    }
}
```

**Código C (`[Exame ER 23/24 Q1 — 1,5 val.]`):**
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

> **A tua resposta (A, B e C):**
>

---

## BLOCO 2 — Estruturas Ligadas e Tabelas de Complexidades (Cap. 5 e 8)

### 2.1 `[Exame EN 24/25 Q1 — 2,0 val.]`
Considere a implementação de uma **lista duplamente ligada**:
a) Compara-a com uma **lista simplesmente ligada** em termos de memória e de operações.
b) Explica para que servem os **nós sentinela** numa lista duplamente ligada.
c) Dá um exemplo de situação em que vale a pena usar lista duplamente ligada em vez de simplesmente ligada, e uma situação em que a simplesmente ligada basta.

> **A tua resposta:**
>

---

### 2.2 `[Apontamentos Cap. 4 Ex. 5 e Cap. 5]`
Comenta a seguinte afirmação: ***"É possível concatenar (juntar) duas listas simplesmente ligadas com uma eficiência de `O(1)`."***
Em que condição é verdadeira e em que condição passa a ser `O(n)`?

> **A tua resposta:**
>

---

### 2.3 `[Exame EN 22/23 Q2 — 2,5 val.]`
Considere uma **lista ordenada, duplamente ligada e circular** onde `head` aponta para o menor elemento. Indica o Big-O de:
a) Encontrar o menor elemento;
b) Encontrar o maior elemento;
c) Determinar se um dado elemento `e` existe na lista;
d) Encontrar o elemento mediano (do meio);
e) Remover um dado elemento `e` *(sem incluir o custo de o encontrar)*.

> **A tua resposta:**
>

---

### 2.4 `[Exame EN 23/24 Q1 — 1,5 val.]`
Preenche a tabela de complexidades Big-O *(assume que a lista simplesmente ligada está ordenada crescente e **não tem** referência `tail`)*:

| Operação | Lista simplesmente ligada ordenada *(sem `tail`)* | `ArrayList` ordenado | Lista duplamente ligada ordenada |
| :--- | :---: | :---: | :---: |
| Encontrar o menor elemento | | | |
| Encontrar o maior elemento | | | |
| Pesquisar por um elemento | | | |
| Remover *(sem custo de o achar)* | | | |
| Encontrar o elemento do meio | | | |

---

### 2.5 `[Exames EN 14/15 Q1 e EN 17/18 Q1 — Código em Lista Simplesmente Ligada]`
Considere uma lista simplesmente ligada ordenada crescente cuja cabeça é `front` (nós do tipo `LinearNode<T>` com `getElement()`, `getNext()` e `setNext(...)`).
a) Escreve o código Java do método `boolean containsOrdenado(T target)` aproveitando o facto de a lista estar **ordenada** para parar mais cedo caso `target` não exista.
b) Ao inserir um novo nó `novo` logo a seguir a um nó `current` numa lista simplesmente ligada, porque é que a ordem:
```java
current.setNext(novo);
novo.setNext(current.getNext());
```
está **ERRADA**? Escreve a ordem correta.

> **A tua resposta:**
>

---

## BLOCO 3 — Stacks e Queues (Cap. 6 e 7)

### 3.1 `[Exames EN 14/15 Q3 e ER 24/25 Q1 — 2,0 val.]`
a) Compara `ArrayStack<T>` e `LinkedStack<T>` em termos de complexidade de `push`/`pop`, uso de memória e redimensionamento.
b) Porque é que numa `ArrayStack` o topo cresce para os índices maiores (`top`) em vez de ficar fixo no índice `[0]`?
c) Porque é que numa `LinkedStack` o topo fica na **cabeça** da lista ligada e **não** na cauda? E vale a pena usar lista duplamente ligada numa `LinkedStack`?

> **A tua resposta:**
>

---

### 3.2 `[Exame ER 24/25 Q5 e Apontamentos Cap. 6 — 2,0 val.]`
a) Faz a traçagem passo a passo (mostrando a Stack em cada passo) da expressão *Postfix*:
   `7  4  -3  *  1  5  +  /  *`
b) Explica como usar uma `Stack` para validar se os parênteses de `'((2+3)*(4-1))'` estão corretos, indicando como detetar:
   1. Um fecho `')'` a mais (ex.: `'(2+3))'`);
   2. Um parêntese por fechar (ex.: `'((2+3)'`);
   3. Parênteses vazios `'()'`.

> **A tua resposta:**
>

---

### 3.3 `[Exame Modelo Oficial 2026/27 Parte 1 Q1 e EN 24/25 Q5 — 2,0 val.]`
Considere uma **Queue (FIFO)** implementada com um **array circular** de capacidade `N` (`front`, `rear`, `count`):
a) Porque é que o array circular é preferível a um array linear normal?
b) Indica e justifica o Big-O de: (1) `enqueue` sem expansão, (2) `dequeue`, (3) `first`, (4) `contains(x)`, (5) `expandCapacity()`.
c) Porque é que no `expandCapacity()` de uma `CircularArrayQueue` **não podemos** simplesmente fazer `for (i = 0; i < queue.length; i++) larger[i] = queue[i];`? Como deve ser feita a cópia?

> **A tua resposta:**
>

---

### 3.4 `[Apontamentos Cap. 7 — LinkedQueue e Cifra de César]`
a) Numa `LinkedQueue<T>` com lista simplesmente ligada, qual extremidade tem de apontar para a **cabeça** da lista (`front` ou `rear`) e qual tem de apontar para a **cauda**? O que aconteceria ao Big-O se trocasses?
b) Explica em 3 linhas como uma `Queue` permite aplicar uma **chave de repetição** (ex.: `3, 1, 7, 4, 2, 5`) na Cifra de César sem a chave nunca se esgotar.

> **A tua resposta:**
>

---

## BLOCO 4 — Listas, Padrão `Iterator` e Pesquisas (Cap. 8 e 10)

### 4.1 `[Apontamentos Cap. 8 — Interfaces de Listas]`
a) Qual é a diferença entre uma **Lista Ordenada (`OrderedListADT`)** e uma **Lista Não Ordenada (`UnorderedListADT`)**?
b) Porque é que a interface `ListADT<T>` **não** define um método `add(T element)`?
c) Se uma lista é muito mais versátil, porque é que não usamos sempre uma Lista em vez de uma `Stack` ou `Queue`?

> **A tua resposta:**
>

---

### 4.2 `[Exames EE 13/14 Q9, EN 17/18 Q2 e ER 24/25 Q9 — 1,5 val.]`
a) Qual é o problema que o padrão de software **`Iterator`** resolve?
b) Podem existir dois iteradores ativos ao mesmo tempo sobre a mesma lista?
c) O que é uma **modificação concorrente**? Explica o papel das variáveis **`modCount`**, **`expectedModCount`** e da flag **`okToRemove`** num `BasicIterator`.

> **A tua resposta:**
>

---

### 4.3 `[Apontamentos Cap. 10 — Pesquisa Linear vs. Pesquisa Binária]`
a) Qual é a pré-condição obrigatória da **Pesquisa Binária** e qual a sua complexidade no pior caso?
b) Faz a traçagem da pesquisa binária para procurar `x = 17` no array ordenado `A = [1, 3, 4, 6, 17, 79, 81, 90]`.
c) Porque é que **não** faz sentido aplicar Pesquisa Binária numa **lista ligada ordenada**?

> **A tua resposta:**
>

---

## BLOCO 5 — Treino da PARTE 2 do Exame (Estilo 2026/2027 — 6 valores!)

### 5.1 `[Exame Modelo Oficial 2026/27 — Parte 2, Q2 — 2,0 val.]`
Num jogo, a mochila do jogador guarda recursos por ordem LIFO (`StackADT<Recurso>`). Queremos listar todos os recursos da mochila e somar o seu valor **sem os perder**:
- **Abordagem A:** `MochilaADT extends StackADT<Recurso>` implementa `listar()` usando apenas `push`, `pop` e uma **estrutura auxiliar**.
- **Abordagem B:** `Mochila implements StackADT<Recurso>, Iterable<Recurso>` guarda os recursos numa `DoubleUnorderedList` (`push` = `addToFront`, `pop` = `removeFirst`, `peek` = `first`) e lista usando o **`Iterator`**.

a) Na Abordagem A, descreve o algoritmo de `listar()` e indica que estrutura auxiliar tem de ser usada.
b) Mostra exatamente o que aconteceria à mochila `[kit, agua]` (`kit` no topo) se a estrutura auxiliar na Abordagem A fosse uma **Queue**, e que consequência isso teria nas regras do jogo.
c) Indica a complexidade temporal (pior caso) de: `push`, `pop` e `listar()` em cada abordagem (A e B).
d) Sabendo que o estado da mochila é mostrado em **todos os turnos**, qual das abordagens escolherias? Justifica.

> **A tua resposta:**
>

---

### 5.2 `[Exame Modelo 2 — Parte 2, Q1 e Q2 — 4,0 val.]`
Num `CentroLogistico`, as encomendas entram numa `QueueADT<Encomenda> filaEnvio` (FIFO: a primeira a chegar tem de ser a primeira a sair).
- Se a encomenda da frente tiver `getPeso() > cargaMaximaDrone`, o drone não a pode levar: a operação devolve `false` e **nada muda na fila**.
- Caso contrário, sai da fila, entra em `enviadas` e devolve `true`.

Considere a implementação **com erro**:
```java
public boolean despacharProxima() throws EmptyCollectionException {
    Encomenda e = filaEnvio.dequeue();
    if (e.getPeso() > cargaMaximaDrone) {
        filaEnvio.enqueue(e);
        return false;
    }
    enviadas.addToRear(e);
    return true;
}
```
Com `cargaMaximaDrone = 5.0`, `e1` (`8.0` kg) e `e2` (`3.0` kg):
```java
filaEnvio.enqueue(e1);
filaEnvio.enqueue(e2);
boolean ok1 = despacharProxima();          // (1)
boolean ok2 = despacharProxima();          // (2)
double pesoRestante = pesoTotalEmFila();   // (3)
```
a) Com o código atual, indica o valor devolvido em `(1)`, `(2)` e `(3)` e o conteúdo de `filaEnvio` (frente → fim) após cada passo.
b) Qual é o erro em `despacharProxima()` e que regra foi violada?
c) Escreve a versão corrigida de `despacharProxima()`.
d) Se quiséssemos implementar `pesoTotalEmFila()` despejando `filaEnvio` para uma **`StackADT<Encomenda> aux`** e depois devolvendo de `aux` para `filaEnvio`, o que aconteceria à fila `[e1, e2, e3]`? Como podes fazer `pesoTotalEmFila()` **sem nenhuma estrutura auxiliar** usando apenas `size()`, `dequeue()` e `enqueue()`?

> **A tua resposta:**
>

---

### 5.3 `[Exame Modelo 1 — Parte 2, Q3 — 2,0 val.]`
Para remover de `UnorderedListADT<Doente> atendidos` todos os registos iguais a `alvo`, um programador escreveu:
```java
public void apagarDoHistorico(Doente alvo) throws ElementNotFoundException, EmptyCollectionException {
    for (Doente d : atendidos) {
        if (d.equals(alvo)) {
            atendidos.remove(d);
        }
    }
}
```
a) O que acontece em tempo de execução quando `atendidos` tem 3 doentes e o primeiro é igual a `alvo`? Explica o mecanismo interno do iterador que causa isso.
b) Reescreve o método corretamente em Java sem disparar essa exceção.

> **A tua resposta:**
>

---
---
---

# GABARITO — RESOLUÇÕES PASSO A PASSO *(Só abrir depois de tentar!)*

## Resoluções Bloco 1

- **1.1:** **Lineares:** elementos organizados em sequência linear (1 antecessor e 1 sucessor, exceto nas pontas) — **Lista** (inserção/remoção/pesquisa livre, ordenada ou não), **Stack** (LIFO, acesso só no topo, sem pesquisa), **Queue** (FIFO, entra em `rear`, sai em `front`, sem pesquisa). **Não Lineares:** sem sequência linear única — **Árvores** (hierarquia pai-filhos), **Tabelas de Hash** (acesso direto `O(1)` via função de hash), **Grafos** (vértices e arestas em rede, dirigidos ou não dirigidos).
- **1.2:** **a)** **ADT** é o modelo conceptual/interface (define *o que* as operações fazem, independente da linguagem); **ED** é a implementação concreta em memória (*como* faz, ex.: `ArrayStack`, `LinkedStack`). **b)** O **encapsulamento** esconde os atributos internos (`private`), impedindo corrupção da estrutura (ex.: apagar a meio de uma Stack) e permitindo trocar implementações sem alterar o código do cliente.
- **1.3:** **a)** (1) `O(n²)`, (2) `O(n³)`, (3) `O(n log n)`, (4) `O(2ⁿ)`. **b)** O caso médio reflete o desempenho habitual no dia a dia; o pior caso é obrigatório em sistemas de tempo crítico (ex.: controlo de tráfego aéreo, sistemas médicos/travagem) onde um atraso inesperado é inaceitável.
- **1.4:**
  - **Código A:** 1.º ciclo `O(n)` + 2.º ciclo duplo `n(n+1)/2 = O(n²)` → soma-se e fica o dominante: **`O(n²)`**.
  - **Código B:** Ciclo exterior multiplica `i` por 2 (`O(log n)`) × ciclo interior linear (`O(n)`) → **`O(n log n)`**.
  - **Código C (`ER 23/24`):** 3 ciclos aninhados (`i` corre `n` × `j` corre `n` × `k`/`l` corre ordem `n`) → **`O(n³)`**.

## Resoluções Bloco 2

- **2.1:** **a)** Duplamente ligada gasta mais memória (2 apontadores `prev`/`next` por nó em vez de 1) e atualiza o dobro das ligações, mas permite percorrer nos 2 sentidos e fazer `removeLast()` ou remover um nó já localizado em `O(1)`. **b)** Nós sentinela (nós fictícios fixos nas pontas) eliminam casos especiais de lista vazia, início e fim — toda a inserção/remoção passa a ser de um nó interno. **c)** Duplamente ligada: históricos (avançar/recuar), `removeLast()` frequente; simplesmente ligada basta: `LinkedStack` ou `LinkedQueue`.
- **2.2:** É **verdadeira (`O(1)`)** se a 1.ª lista mantiver referência para o último nó (`tail`/`rear`): faz-se `lista1.tail.setNext(lista2.front); lista1.tail = lista2.tail;`. Se **não** tiver referência `tail`, temos de percorrer toda a 1.ª lista para encontrar o fim → **`O(n)`**.
- **2.3 (`EN 22/23 Q2`):** a) `O(1)` (`head`); b) `O(1)` (`head.previous`, por ser duplamente ligada e circular!); c) `O(n)`; d) `O(n)`; e) `O(1)` (religar `prev` e `next`).
- **2.4 (`EN 23/24 Q1`):**
  - Menor: `O(1)` | `O(1)` | `O(1)`
  - Maior: `O(n)` *(sem `tail`)* | `O(1)` | `O(1)`
  - Pesquisar: `O(n)` | **`O(log n)`** *(pesquisa binária)* | `O(n)`
  - Remover *(sem custo de achar)*: `O(n)` *(achar anterior)* | `O(n)` *(shift)* | **`O(1)`**
  - Elemento do meio: `O(n)` | **`O(1)`** | `O(n)`
- **2.5:**
  - **a)**
    ```java
    public boolean containsOrdenado(T target) {
        Comparable<T> comp = (Comparable<T>) target;
        LinearNode<T> curr = front;
        while (curr != null) {
            int c = comp.compareTo(curr.getElement());
            if (c == 0) return true;
            if (c < 0) return false; // Já passou o valor -> não existe!
            curr = curr.getNext();
        }
        return false;
    }
    ```
  - **b)** Ao fazer `current.setNext(novo)` primeiro, **perde-se a referência** para o antigo sucessor de `current`, e `novo.setNext(current.getNext())` faz `novo` apontar para si próprio (ciclo infinito)! Ordem correta:
    ```java
    novo.setNext(current.getNext()); // 1.º agarrar o resto da lista
    current.setNext(novo);           // 2.º ligar current ao novo nó
    ```

## Resoluções Bloco 3

- **3.1:** **a)** Ambas têm `pop`/`peek` em `O(1)`. `ArrayStack.push` é `O(1)` normal mas `O(n)` quando expande (duplica e copia), podendo desperdiçar vagas vazias; `LinkedStack.push` é sempre `O(1)` e aloca só os nós usados (gastando +1 referência `next` por nó). **b)** Se o topo fosse sempre `[0]`, cada `push` e `pop` obrigaria a deslocar todos os elementos (`O(n)`). **c)** Na cabeça, inserir e remover é `O(1)`; na cauda de uma lista simplesmente ligada, `pop` custaria `O(n)` para achar o penúltimo nó. Não vale a pena duplamente ligada porque a Stack só opera numa ponta (desperdiçaria memória extra sem ganho).
- **3.2:**
  - **a) `7 4 -3 * 1 5 + / *`:** `[7]` → `[7, 4]` → `[7, 4, -3]` → `*` (`4 * -3 = -12`): `[7, -12]` → `[7, -12, 1]` → `[7, -12, 1, 5]` → `+` (`1 + 5 = 6`): `[7, -12, 6]` → `/` (`-12 / 6 = -2`): `[7, -2]` → `*` (`7 * -2 = -14`): **`[ -14 ]`** (Resultado = **`-14`**).
  - **b)** Ao ler `'('` faz `push('(')`; ao ler `')'` faz `pop()`. (1) Fecho a mais: tenta fazer `pop()` com `stack.isEmpty() == true`; (2) Parêntese por fechar: no fim da string a stack **não** está vazia (`!stack.isEmpty()`); (3) Parênteses vazios `'()'`: rejeita se o carácter atual for `')'` e o carácter imediatamente anterior era `'('`.
- **3.3:** **a)** Evita os deslocamentos (`O(n)`) no `dequeue` do array normal, reutilizando o início do array com `% N` (`O(1)`). **b)** (1) `O(1)`, (2) `O(1)`, (3) `O(1)`, (4) `O(n)` (pesquisa sequencial), (5) `O(N)` (aloca `2N` e copia todos os `N` elementos). **c)** Porque a fila pode ter dado a volta (ex.: `front = 2` num array de 5), ficando partida entre o fim e o início do array! Temos de copiar `count` elementos a começar em `front` avançando circularmente (`larger[scan] = queue[front]; front = (front + 1) % queue.length;`) e no fim pôr `front = 0; rear = count;`.
- **3.4:** **a)** `front` **TEM de ser a cabeça** (`dequeue` em `O(1)`) e `rear` **a cauda** (`enqueue` em `O(1)`). Se trocássemos (`front` na cauda), `dequeue` teria de percorrer toda a lista até ao penúltimo nó → **`O(n)`**! **b)** Carregam-se os deslocamentos na `Queue`; para cada letra faz-se `shift = keyQueue.dequeue()`, cifra-se a letra com `shift` e volta-se logo a fazer `keyQueue.enqueue(shift)` no fim da fila, rodando ciclicamente para sempre.

## Resoluções Bloco 4

- **4.1:** **a)** Na `OrderedList`, os elementos ficam ordenados por uma característica intrínseca (`Comparable` — `add(elem)`); na `UnorderedList`, a ordem é escolhida pelo cliente (`addToFront`, `addToRear`, `addAfter`). **b)** Porque cada subtipo tem regras de adição incompatíveis (ex.: `addToFront` violaria a ordenação da `OrderedList`). **c)** Porque restringir o acesso a LIFO/FIFO protege a integridade do algoritmo contra operações indevidas no meio da coleção e permite implementações mais simples e otimizadas.
- **4.2:** **a)** Permite percorrer qualquer coleção de forma uniforme (`hasNext()`, `next()`) sem expor a implementação interna. **b)** Sim, vários iteradores simultâneos são independentes (cada um tem o seu cursor). **c)** Ocorre quando a coleção é alterada estruturalmente por fora enquanto um iterador a percorre. A coleção incrementa `modCount` em cada `add`/`remove`; o iterador guarda `expectedModCount = modCount` ao nascer e lança **`ConcurrentModificationException`** se `modCount != expectedModCount`. A flag **`okToRemove`** começa `false`, passa a `true` no `next()` e volta a `false` no `it.remove()`, garantindo no máximo 1 remoção por cada `next()`.
- **4.3:** **a)** O array **tem de estar ordenado**; pior caso **`O(log n)`**. **b)** `left=0, right=7 -> mid=3 (A[3]=6 < 17) -> left=4`; `left=4, right=7 -> mid=5 (A[5]=79 >= 17) -> right=5`; `left=4, right=5 -> mid=4 (A[4]=17 >= 17) -> right=4`; fim: `A[4] == 17` → índice **`4`**! **c)** Porque não há acesso direto por índice em `O(1)`: chegar ao meio da lista ligada obriga a percorrer `n/2` nós (`O(n)`), destruindo o `O(log n)`.

## Resoluções Bloco 5 (Parte 2)

- **5.1 (`Exame Modelo Oficial 2026/27 — Parte 2 Q2`):**
  - **a)** Usa uma **`StackADT<Recurso>` auxiliar**: enquanto `!mochila.isEmpty()`, faz `r = mochila.pop()`, adiciona `r` à lista (`addToRear`) e faz `aux.push(r)`. No fim, enquanto `!aux.isEmpty()`, faz `mochila.push(aux.pop())` (dupla inversão LIFO devolve a ordem original!).
  - **b)** Com uma **`Queue` auxiliar**: `kit` sai 1.º da mochila → entra 1.º na Queue → sai 1.º da Queue → entra no **fundo** da mochila! A mochila fica **invertida `[agua, kit]`**, violando a regra LIFO do jogo (o jogador conseguiria usar `agua` antes de `kit`!).
  - **c)** `push`: `O(1)` em B e `O(1)` amortizado em A; `pop`: `O(1)` em ambas; `listar()`: `O(n)` em ambas (mas em A exige `2n` pops + `2n` pushes + memória extra `O(n)`, enquanto em B é apenas 1 leitura `O(n)` com espaço extra `O(1)`).
  - **d)** **Abordagem B**, porque listar em todos os turnos com `Iterator` lê a estrutura diretamente em `O(n)` sem destruir/reconstruir a pilha nem alocar estrutura auxiliar.
- **5.2 (`Exame Modelo 2 — Parte 2`):**
  - **a)** Inicial: `[e1, e2]`.
    - **`(1)`:** `dequeue()` tira `e1` (`8.0 > 5.0`), faz `enqueue(e1)` no fim → devolve **`false`**, fila fica **`[e2, e1]`**!
    - **`(2)`:** `dequeue()` tira `e2` (`3.0 <= 5.0`), despacha `e2` → devolve **`true`**, fila fica **`[e1]`**!
    - **`(3)`:** só resta `e1` (`8.0` kg) → devolve **`8.0`**, fila **`[e1]`**.
  - **b)** Faz `dequeue()` antes de testar e reinserir no fim (`enqueue(e)`), **passando `e1` para trás de `e2`** e violando a regra FIFO (*"nada muda na fila; a primeira a chegar tem de ser a primeira a sair"*).
  - **c)** Usar **`first()`** antes do `if` e só fazer `dequeue()` se passar:
    ```java
    public boolean despacharProxima() throws EmptyCollectionException {
        Encomenda e = filaEnvio.first();
        if (e.getPeso() > cargaMaximaDrone) {
            return false;
        }
        filaEnvio.dequeue();
        enviadas.addToRear(e);
        return true;
    }
    ```
  - **d)** Com uma `Stack` auxiliar, a fila `[e1, e2, e3]` fica **invertida `[e3, e2, e1]`**! **Sem estrutura auxiliar (rotação na própria Queue):** guarda `int n = filaEnvio.size(); double total = 0;` e faz um ciclo `for (int i = 0; i < n; i++) { Encomenda e = filaEnvio.dequeue(); total += e.getPeso(); filaEnvio.enqueue(e); }` — ao rodar exatamente `n` vezes, todos voltam exatamente à ordem original!
- **5.3 (`Exame Modelo 1 — Parte 2 Q3`):**
  - **a)** Lança **`ConcurrentModificationException`**! O `for-each` usa um `Iterator` interno com `expectedModCount = modCount`. Ao chamar `atendidos.remove(d)` diretamente na lista, `modCount` é incrementado, e na volta seguinte do ciclo (`hasNext()` / `next()`) o iterador deteta `modCount != expectedModCount` e aborta.
  - **b)** Usar o `remove()` do próprio iterador:
    ```java
    public void apagarDoHistorico(Doente alvo) {
        Iterator<Doente> it = atendidos.iterator();
        while (it.hasNext()) {
            Doente d = it.next();
            if (d.equals(alvo)) {
                it.remove(); // Atualiza expectedModCount internamente -> seguro!
            }
        }
    }
    ```
