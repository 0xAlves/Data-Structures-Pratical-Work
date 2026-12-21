# Dia 2 (22 dez) — Tema 5: Filas — Queues (FIFO)

**Fontes do material:** `Apontamentos_ED_CAP7.pdf` (Cap. 7) | `2024.ED.Aula05.pdf` | `ED.FP04.pdf`, `ED.FP06.pdf` (Ex. 2, 3) | `QueueADT.java`, `LinkedQueue.java`, `DoubleLinkedQueue.java`, `CircularArrayQueue.java` | `Resumo_Nei.md`

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Porquê Array Circular numa Queue? — Ficha FP04 Parte II Ex. 1 e 2 / Cap. 7.6]**
a) Explique porque é que na implementação de uma `Queue` baseada em array utilizamos um **Array Circular** (`CircularArrayQueue`) em vez de um array linear simples como na `ArrayStack`.
b) Compare a complexidade temporal (`Big-O`) de `enqueue` e `dequeue` em 3 representações:
   1. Array normal mantendo o primeiro elemento sempre no índice `0` (com deslocamento);
   2. Array Circular (`front`, `rear`, `count` e aritmética modular `%`);
   3. Lista Simplesmente Ligada (`front` na cabeça e `rear` na cauda).

**Q2. [Aritmética Modular e Redimensionamento em `CircularArrayQueue` — Cap. 7.6 / FP06 Ex. 2]**
a) Considere uma `CircularArrayQueue` de capacidade `5` inicialmente vazia (`front = 0`, `rear = 0`, `count = 0`). Mostre o estado do array, de `front`, de `rear` e de `count` após a sequência:
   `enqueue(A)`, `enqueue(B)`, `enqueue(C)`, `dequeue()`, `dequeue()`, `enqueue(D)`, `enqueue(E)`, `enqueue(F)`.
b) Porque é que o método `expandCapacity()` numa `CircularArrayQueue` **não pode** simplesmente copiar `novo[i] = antigo[i]` de `i = 0` até `antigo.length - 1` mantendo `front` e `rear` iguais? Explique como deve ser feita a cópia.

**Q3. [Orientação dos Apontadores em `LinkedQueue` — Cap. 7.7 / FP06 Ex. 3]**
Numa `LinkedQueue` baseada em lista simplesmente ligada com referências para a cabeça e para a cauda, porque é que `front` (onde fazemos `dequeue`) **tem** de ser a cabeça da lista e `rear` (onde fazemos `enqueue`) **tem** de ser a cauda da lista, e nunca ao contrário? Que cuidado especial é obrigatório no `dequeue()` quando a fila tem apenas 1 elemento?

**Q4. [Implementar uma Queue com Duas Stacks — Ficha FP04 Parte II Ex. 4 / `Resumo_Nei.md`]**
Explique passo a passo como é possível implementar uma `QueueADT<T>` (FIFO) recorrendo internamente apenas a **duas `Stacks`** (`stackEntrada` e `stackSaida`), e indique a complexidade temporal (pior caso e amortizada) de `enqueue` e `dequeue`.

**Q5. [Aplicação: Cifra de César com Chave de Repetição — Cap. 7.5 / FP04 Parte I Ex. 4]**
Como funciona a codificação e descodificação de uma mensagem com chave de repetição (ex.: chave `3, 1, 7, 4, 2, 5`) usando uma `Queue<Integer>`? Porque é importante voltar a fazer `enqueue` de cada deslocamento logo após fazer `dequeue`?

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q6. [Implementação Completa de `enqueue`, `dequeue` e `expandCapacity` em `CircularArrayQueue<T>` — Cap. 7.6 / FP04]**
Escreva em Java os métodos `enqueue(T element)`, `dequeue()` e `expandCapacity()` de `CircularArrayQueue<T>` (usando os atributos `T[] queue`, `int front`, `int rear`, `int count`). *(Nota: evite também os bugs existentes em `CircularArrayQueue.java` do projeto, garantindo limpeza para GC e verificação de fila vazia em `first()`/`dequeue()`).*

**Q7. [Fusão (*Merge*) de Duas Queues Ordenadas — Ficha FP04 Parte II Ex. 3 / Exame `EN 17/18` Q4]**
Escreva em Java um método estático `public static <T extends Comparable<T>> QueueADT<T> fundirFilasOrdenadas(QueueADT<T> q1, QueueADT<T> q2) throws EmptyCollectionException` que recebe duas filas já ordenadas por ordem crescente e devolve uma nova `QueueADT<T>` contendo todos os elementos de ambas por ordem crescente, em tempo **`O(n + m)`**, e faça a traçagem rápida para `A = [1, 5, 9]` e `B = [2, 4, 10]`.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)** Numa `Stack`, inserções e remoções ocorrem na **mesma extremidade** (`top`), pelo que a base fica imóvel em `0`. Numa `Queue`, insere-se numa extremidade (`rear`) e remove-se na extremidade oposta (`front`):
  - Se fixássemos `front = 0`, cada `dequeue()` obrigaria a deslocar todos os elementos restantes para a esquerda (**`O(n)`**).
  - Se deixássemos `front` avançar (`front++`) num array linear sem dar a volta, as posições libertadas à esquerda nunca seriam reutilizadas ("falso cheio"), esgotando o array rapidamente mesmo com poucos elementos lá dentro.
  - O **Array Circular** trata o último índice `capacity - 1` como adjacente ao índice `0` via `(indice + 1) % queue.length`, reutilizando o espaço livre sem deslocar elementos!
- **b) Comparação Big-O:**
  1. **Array normal com deslocamento (`front = 0`):** `enqueue` = **`O(1)`** (`O(n)` ao expandir); `dequeue` = **`O(n)`** (devido ao *shift*).
  2. **Array Circular:** `enqueue` = **`O(1)`** (`O(n)` apenas ao expandir); `dequeue` = **`O(1)`**.
  3. **Lista Simplesmente Ligada (`front` + `rear`):** `enqueue` = **`O(1)`** estrito; `dequeue` = **`O(1)`** estrito.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a) Traçagem em array de capacidade `5` (`rear = (rear + 1) % 5`, `front = (front + 1) % 5`):**
  - Inicial: `[_, _, _, _, _]`, `front = 0`, `rear = 0`, `count = 0`
  - Após `enqueue(A, B, C)`: `[A, B, C, _, _]`, `front = 0`, `rear = 3`, `count = 3`
  - Após `dequeue()` (sai `A`) e `dequeue()` (sai `B`): `[_, _, C, _, _]`, `front = 2`, `rear = 3`, `count = 1`
  - Após `enqueue(D)` (em `3`) e `enqueue(E)` (em `4`, `rear = (4+1)%5 = 0` — deu a volta!): `[_, _, C, D, E]`, `front = 2`, `rear = 0`, `count = 3`
  - Após `enqueue(F)` (em `0`, `rear = 1`): **`[F, _, C, D, E]`**, **`front = 2`**, **`rear = 1`**, **`count = 4`** (ordem lógica FIFO: `C, D, E, F`).
- **b)** Quando o array circular enche (`count == queue.length`), `front` e `rear` coincidem (por ex., `front = 2, rear = 2` num array `[E, F, C, D]` de tamanho 4). Se copiássemos `novo[i] = antigo[i]` para um array de tamanho 8 mantendo `front = 2`, a sequência circular ficaria partida a meio com `null`s entre o fim antigo e o início! Por isso, `expandCapacity()` **tem de copiar os `count` elementos pela sua ordem lógica FIFO**, começando em `front` e avançando com `(front + 1) % queue.length` para as posições `0 .. count - 1` do novo array, redefinindo no fim **`front = 0`** e **`rear = count`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- Numa lista simplesmente ligada, **remover na cauda custa `O(n)`** (porque não há referência `previous` para atualizar o penúltimo nó), enquanto **inserir na cauda (`rear.setNext(novo); rear = novo;`) e remover na cabeça (`front = front.getNext();`) custam ambos `O(1)`**. Logo, para que `enqueue` e `dequeue` sejam ambos `O(1)`, `front` tem obrigatoriamente de ser a cabeça e `rear` a cauda.
- **Caso especial crítico no `dequeue()`:** Quando removemos o único elemento da fila (`count` passa de `1` para `0`), `front = front.getNext()` torna `front == null`, mas `rear` continuaria a apontar para o nó removido! É obrigatório verificar `if (isEmpty()) { rear = null; }` (ou `if (front == null) rear = null;`).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **Funcionamento com `stackEntrada` e `stackSaida`:**
  - **`enqueue(x)`:** Faz simplesmente `stackEntrada.push(x)` (**`O(1)`**).
  - **`dequeue()` / `first()`:**
    1. Se `stackSaida` **não** estiver vazia, o elemento mais antigo já está no seu topo: basta fazer `stackSaida.pop()` (ou `peek()`).
    2. Se `stackSaida` estiver vazia, transferem-se todos os elementos de `stackEntrada` para `stackSaida` (`while (!stackEntrada.isEmpty()) stackSaida.push(stackEntrada.pop());`), o que **inverte a ordem LIFO para FIFO**, deixando o elemento mais antigo no topo de `stackSaida`, e faz-se `stackSaida.pop()`.
- **Complexidade:** `enqueue` é **`O(1)`**. `dequeue` tem pior caso **`O(n)`** (quando `stackSaida` está vazia e ocorre transferência), mas **complexidade amortizada `O(1)`** (cada elemento é empilhado e desempilhado no máximo 2 vezes ao longo de toda a sua vida). *(Nota: se transferíssemos tudo de ida e volta em cada operação, seria `O(n)` sempre — muito menos eficiente).*
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- Carregam-se os inteiros da chave (`3, 1, 7, 4, 2, 5`) numa `Queue` (uma para codificar e uma cópia igual para descodificar).
- Para cada carácter `c` da mensagem: retira-se o próximo deslocamento `k = keyQueue.dequeue()`, soma-se `k` ao carácter na codificação (`(char)(c + k)`) — ou subtrai-se `k` na descodificação (`(char)(c - k)`) — e faz-se imediatamente **`keyQueue.enqueue(k)`**.
- Re-enfileirar `k` no fim da fila transforma a `Queue` num ciclo contínuo, permitindo reutilizar uma chave curta de tamanho `m` ao longo de mensagens de qualquer comprimento `n` sem nunca esvaziar a chave.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

```java
public void enqueue(T element) {
    if (count == queue.length) {
        expandCapacity();
    }
    queue[rear] = element;
    rear = (rear + 1) % queue.length;
    count++;
}

public T dequeue() throws EmptyCollectionException {
    if (isEmpty()) {
        throw new EmptyCollectionException("A Queue está vazia.");
    }
    T result = queue[front];
    queue[front] = null; // Liberta referência para o Garbage Collector
    front = (front + 1) % queue.length;
    count--;
    return result;
}

@SuppressWarnings("unchecked")
private void expandCapacity() {
    T[] larger = (T[]) (new Object[queue.length * 2]);
    for (int i = 0; i < count; i++) {
        larger[i] = queue[front];
        front = (front + 1) % queue.length;
    }
    front = 0;
    rear = count;
    queue = larger;
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q7</strong></summary>

```java
public static <T extends Comparable<T>> QueueADT<T> fundirFilasOrdenadas(
        QueueADT<T> q1, QueueADT<T> q2) throws EmptyCollectionException {

    QueueADT<T> resultado = new LinkedQueue<>();

    while (!q1.isEmpty() && !q2.isEmpty()) {
        if (q1.first().compareTo(q2.first()) <= 0) {
            resultado.enqueue(q1.dequeue());
        } else {
            resultado.enqueue(q2.dequeue());
        }
    }

    while (!q1.isEmpty()) {
        resultado.enqueue(q1.dequeue());
    }

    while (!q2.isEmpty()) {
        resultado.enqueue(q2.dequeue());
    }

    return resultado;
}
```
- **Traçagem para `A = [1, 5, 9]` e `B = [2, 4, 10]`:**
  1. Compara `1` vs `2` (`1 <= 2`) → retira `1` de `A` → `Res = [1]` (`A=[5,9]`, `B=[2,4,10]`)
  2. Compara `5` vs `2` (`5 > 2`) → retira `2` de `B` → `Res = [1, 2]` (`A=[5,9]`, `B=[4,10]`)
  3. Compara `5` vs `4` (`5 > 4`) → retira `4` de `B` → `Res = [1, 2, 4]` (`A=[5,9]`, `B=[10]`)
  4. Compara `5` vs `10` (`5 <= 10`) → retira `5` de `A` → `Res = [1, 2, 4, 5]` (`A=[9]`, `B=[10]`)
  5. Compara `9` vs `10` (`9 <= 10`) → retira `9` de `A` → `Res = [1, 2, 4, 5, 9]` (`A=[]`, `B=[10]`)
  6. `A` ficou vazia → transfere restante de `B` (`10`) → **`Res = [1, 2, 4, 5, 9, 10]`**.
</details>
