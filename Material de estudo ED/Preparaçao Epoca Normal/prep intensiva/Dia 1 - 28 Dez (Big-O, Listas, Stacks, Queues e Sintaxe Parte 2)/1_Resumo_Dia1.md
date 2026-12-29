# Dia 1 (28 Dez) — Resumo Completo: Fundamentos, `Big-O`, Estruturas Lineares e Sintaxe Java (Parte 2)

> **Objetivo de hoje:** Ganhar toda a base da cadeira (ADTs, calcular `Big-O` em segundos, Listas Ligadas, `Stacks`, `Queues`, `Listas` e `Iteradores`) e dominar já **a sintaxe Java das interfaces ADT** que vale **6 valores na Parte 2**!

---

## 1. Tipos de Dados Abstratos (ADTs), Genéricos e Classificação de ED

- **Tipo de Dados Abstrato (ADT) vs. Estrutura de Dados:**
  - **ADT (Interface Java):** Define **o que a estrutura faz** (conjunto de operações e regras, ex.: `StackADT<T>`), escondendo como é feita.
  - **Estrutura de Dados (Classe Concreta):** Define **como é implementada em memória** (ex.: `ArrayStack<T>` usa um array; `LinkedStack<T>` usa nós ligados).
  - **Encapsulamento:** Os atributos internos são `private`. Isto impede que código externo estrague a estrutura (ex.: tirar um elemento do meio de uma `Stack`) e permite trocar `ArrayStack` por `LinkedStack` sem mudar o resto do programa.
- **Lineares vs. Não Lineares (Sai imenso!):**
  - **Lineares (sequência única, cada elemento tem 1 antecessor e 1 sucessor):** **Listas** (Ordenadas, Não Ordenadas, Indexadas), **Pilhas (`Stacks` — LIFO)** e **Filas (`Queues` — FIFO)**.
  - **Não Lineares (hierarquia, rede ou dispersão):** **Árvores Gerais**, **Árvores Binárias**, **BST / AVL**, **`Heaps`**, **Grafos** e **Tabelas de Hash**.
- **3 Regras de Genéricos Java que tens de saber:**
  1. **Eliminação de Tipo (*Type Erasure*):** O compilador verifica os tipos `<T>` ao compilar e depois apaga-os para `Object` (inserindo *casts*). Por isso **não aceita tipos primitivos** (`int` → usa `Integer`) e **não permite `new T[10]`** (faz-se `(T[]) new Object[10]`).
  2. **Arrays são covariantes, Genéricos são invariantes:** `Object[] b = new String[5];` compila (mas `b[0] = 10;` dá `ArrayStoreException` em *runtime*); já `ArrayList<Object> b = new ArrayList<String>();` **dá logo erro de compilação**.
  3. **`Comparable<T>` vs. `Iterable<T>`:** `Comparable` tem `a.compareTo(b)` (`<0` se `a<b`, `0` se iguais, `>0` se `a>b`) para ordenar elementos; `Iterable` tem `iterator()` para percorrer coleções com `for-each`. *(Nota JCF: `Map` não herda de `Collection` porque guarda pares `chave-valor`).*

---

## 2. Como Calcular Complexidade Assintótica (`Big-O`) Sem Errar

- **Casos:** **Pior Caso** = teto máximo garantido (obrigatório em sistemas críticos/tempo real); **Caso Médio** = desempenho normal esperado no dia a dia (ex.: `QuickSort`, Tabelas de Hash).
- **Escala (da mais rápida para a mais lenta):**
  `O(1)` *(constante)* < `O(log n)` *(divide ao meio)* < `O(n)` *(linear)* < `O(n log n)` < `O(n²)` < `O(n³)` < `O(2ⁿ)` *(exponencial)*
- **Em polinómios `f(n)`:** Deita fora constantes e termos menores!
  - Exemplo: `f(n) = 8n² + 5n + 12` → fica só o termo que cresce mais (`n²`) → **`O(n²)`**.
- **Em código Java com ciclos `for` (Sai na Pergunta 1!):**
  1. Ciclo `for (i = 0; i < n; i++)` (`+1` ou `+2`) → corre **`O(n)`** vezes.
  2. Ciclo `for (k = 1; k < n; k = k * 2)` (multiplica ou divide por 2!) → corre **`O(log n)`** vezes.
  3. **Ciclos um dentro do outro → MULTIPLICAM-SE!**
     - `i` até `n` e lá dentro `j` até `n` (ou `j` até `i`, pois `1 + 2 + ... + n = n(n+1)/2`) → **`O(n²)`**.
     - **Truque clássico de exame (`if (j % 2 == 0)` dentro de 2 ciclos):** Se para metade dos `j` (`n/2` vezes) corre um 3.º ciclo `O(n)` e para os ímpares (`n/2` vezes) corre outro ciclo `O(j)` (`~n/2`), a soma por cada `i` é `(n/2)·n + (n/2)·(n/2) ≈ n²`, multiplicado pelos `n` passos de `i` → **`O(n³)`**!

---

## 3. Estruturas Ligadas: Simples, Duplas, Circulares e Nós Sentinela

- **Array vs. Lista Ligada:**
  - **Array:** Bloco contíguo; acesso direto `arr[i]` em **`O(1)`**; mas inserir/remover no início ou meio obriga a puxar elementos (*shift* **`O(n)`**) e quando enche faz `expandCapacity()` (**`O(n)`**).
  - **Lista Ligada:** Nós dinâmicos em memória (tamanho exato, nunca enche, mas gasta memória extra com ponteiros). Chegar ao meio ou pesquisar custa **sempre `O(n)`**!
- **Simplesmente Ligada (`next`) vs. Duplamente Ligada (`next` + `previous`):**
  - **A armadilha nº 1 dos exames:** Imagina que tens ponteiro para o primeiro (`head`/`front`) e para o último (`tail`/`rear`). Quanto custa **remover o último (`removeLast`)**?
    - Na **Duplamente Ligada:** **`O(1)`** (vais direto ao penúltimo com `rear.previous`!).
    - Na **Simplesmente Ligada:** **`O(n)`**!! Porque mesmo sabendo quem é `rear`, **não tens seta para trás** para descobrir quem é o penúltimo nó e pôr o `next` dele a `null` — tens de percorrer tudo desde `head`!
    - Pelo mesmo motivo, **remover um nó `p` já encontrado** (sem contar o custo de o procurar) é **`O(1)` na Duplamente Ligada** (ligas `p.prev` a `p.next`) e **`O(n)` na Simplesmente Ligada** (tens de procurar o anterior a `p`, exceto se for `head`)!
- **Lista Circular Ordenada Duplamente Ligada (`head` = menor elemento):**
  - Menor elemento = `head` (**`O(1)`**); **Maior elemento = `head.previous` (`O(1)`!)** porque dá a volta!
- **Nós Sentinela (*Dummy Nodes*):** Nós vazios fixos nas pontas (`header` e `trailer` sem dados). Eliminam todos os `if (head == null)` de lista vazia ou 1.º/último elemento!

---

## 4. `Stacks` (LIFO), `Queues` (FIFO), `Listas` e `Iteradores`

### 4.1. `Stack` — Pilha (LIFO: *Last-In, First-Out*)
- Tudo acontece apenas no **topo (`top`)** em **`O(1)`**: `push(x)` (empilha), `pop()` (retira topo), `peek()` (vê topo sem retirar).
- **`ArrayStack` vs. `LinkedStack`:** Na `LinkedStack` basta lista **simplesmente** ligada (cabeça = `top`, `O(1)` sempre; lista dupla seria puro desperdício de memória!). Na `ArrayStack`, base fica em `0` e `top` avança (`O(1)` amortizado, `O(n)` ao duplicar array).
- **Como avaliar Expressões Postfix (ex.: `8 2 3 * + 7 / 1 -`):**
  - Lês da esquerda para a direita: **número** → `push`; **sinal** → fazes 2 `pop()`s (**atenção: o 1.º `pop` é o da DIREITA `op2`, o 2.º `pop` é o da ESQUERDA `op1`!**) e fazes `push(op1 <sinal> op2)`.
  - Exemplo: `8, 2, 3` → `*` (`2*3=6`) → `[8, 6]` → `+` (`8+6=14`) → `[14, 7]` → `/` (`14/7=2`) → `[2, 1]` → `-` (`2-1=1`) → **`1`**.

### 4.2. `Queue` — Fila (FIFO: *First-In, First-Out*)
- Entra no fim (**`enqueue` em `rear`**) e sai da frente (**`dequeue` em `front`**), `first()` espreita a frente.
- **Porquê Array Circular (`CircularArrayQueue`)?** Num array normal, tirar da posição `0` obrigava a puxar tudo para a esquerda (**`O(n)`**). Com Array Circular, `front` e `rear` rodam com **`(i + 1) % N`**, mantendo **`enqueue` e `dequeue` ambos `O(1)`**! *(Duplicar capacidade quando enche é `O(N)` porque copia os `N` elementos a partir de `front`).*
- Na `LinkedQueue` (lista simples com `front` na cabeça e `rear` na cauda): `enqueue` e `dequeue` são **`O(1)`**.

### 4.3. `Listas` e Padrão `Iterator` (`modCount` / *Fail-Fast*)
- **`OrderedListADT`** (`add(x)` insere já ordenado via `Comparable` — custa **`O(n)`** tanto em array [deslocamentos] como em ligada [procura]) vs. **`UnorderedListADT`** (`addToFront`, `addToRear`, `addAfter`).
- **Tabela Clássica de Exame (`EN 23/24` — Decorar a lógica!):**

| Operação | Lista Simples Ordenada *(só `head`, sem `tail`)* | `ArrayList` Ordenado | Lista Dupla Ordenada *(`head` + `tail`)* |
|---|---|---|---|
| **Encontrar menor** | `O(1)` *(`head`)* | `O(1)` *(`list[0]`)* | `O(1)` *(`head`)* |
| **Encontrar maior** | **`O(n)`** *(ir até ao fim)* | `O(1)` *(`list[count-1]`)* | `O(1)` *(`tail`)* |
| **Pesquisar elemento** | `O(n)` *(sem acesso direto ao meio)* | **`O(log n)`** *(pesquisa binária!)* | `O(n)` *(sem acesso direto ao meio)* |
| **Remover (sem custo de achar)** | **`O(n)`** *(precisa achar anterior!)* | **`O(n)`** *(puxar elementos à esq.)* | **`O(1)`** *(religa `prev` e `next`!)* |
| **Elemento a meio (mediano)** | `O(n)` | **`O(1)`** *(`list[count/2]`)* | `O(n)` |

- **Iterador e Modificação Concorrente (*Fail-Fast*):** O `Iterator` (`hasNext()`, `next()`) permite percorrer qualquer coleção sem saber se por dentro é array ou nós. A coleção tem um contador `modCount` que sobe em cada `add`/`remove`; o iterador tira uma foto `expectedModCount = modCount` ao nascer. Se alterares a lista diretamente durante um `for-each` (`lista.remove(x)`), `modCount != expectedModCount` e rebenta com **`ConcurrentModificationException`**!

---

## 5. Guia de Sintaxe Java para a PARTE 2 do Exame (6 Valores!)

Na **Parte 2**, o professor dá-te interfaces já feitas e **só podes chamar os métodos das ADTs da UC**:

```java
// 1. STACK (StackADT<T>) — LIFO
pilha.push(x);          // mete no topo
T topo = pilha.peek();  // VÊ o topo SEM remover! (USA SEMPRE peek() ANTES DE VALIDAR!)
T saiu = pilha.pop();   // REMOVE e devolve o topo
pilha.isEmpty();        // true se vazia
pilha.size();           // nº de elementos

// 2. QUEUE (QueueADT<T>) — FIFO
fila.enqueue(x);        // mete no FIM
T frente = fila.first();// VÊ a frente SEM remover! (NUNCA faças dequeue+enqueue para "repor", senão vai para o FIM!)
T saiu = fila.dequeue();// REMOVE e devolve a frente

// 3. LISTA NÃO ORDENADA (UnorderedListADT<T>) / ORDENADA (OrderedListADT<T>)
listaNaoOrd.addToFront(x); // insere no início
listaNaoOrd.addToRear(x);  // insere no fim
listaOrd.add(x);           // insere na posição ordenada
lista.removeFirst();       // remove 1.º
lista.removeLast();        // remove último
lista.remove(x);           // remove elemento igual a x
lista.contains(x);         // true se existir

// 4. PERCORRER UMA LISTA (Iterable<T> / Iterator<T>)
int soma = 0;
for (Recurso r : lista) {  // for-each chama iterator() automaticamente!
    soma += r.getValor();
}

// 5. PERCORRER UMA STACK SEM A DESTRUIR (Padrão da Parte 2 do Exame Modelo!)
// Tens OBRIGATORIAMENTE de usar OUTRA STACK auxiliar (se usares uma Queue, INVERTE a Stack!)
StackADT<Recurso> aux = new LinkedStack<>();
while (!mochila.isEmpty()) {
    Recurso r = mochila.pop();
    // processar r (ex: lista.addToRear(r) ou somar r.getValor())
    aux.push(r);
}
while (!aux.isEmpty()) {
    mochila.push(aux.pop()); // restaura a ordem original exata!
}
```
