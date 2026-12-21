# Dia 1 (21 dez) — Tema 3: Referências, Listas Ligadas e Nós Sentinela

**Fontes do material:** `Apontamentos_ED_CAP5.pdf` (Cap. 5) | `2024.ED.Aula03.pdf` | `ED.FP02.pdf`, `ED.FP06.pdf` | `LinearNode.java`, `DoubleLinearNode.java` | Exames `EN 14/15`, `EN 15/16`, `ER 15/16`, `EN 17/18`

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica (foco 14 valores)

**Q1. [Arrays vs. Listas Simplesmente Ligadas vs. Duplamente Ligadas — Cap. 5 / FP02 Parte II Ex. 1]**
a) Compare uma estrutura baseada em **Array** com uma **Lista Ligada** em termos de alocação de memória, acesso por posição (índice) e custo de inserção/remoção.
b) Compare uma **Lista Simplesmente Ligada** com uma **Lista Duplamente Ligada** (com referências `front` e `rear` em ambas) em termos de consumo de memória por nó e complexidade das operações `addToFront`, `addToRear`, `removeFirst` e `removeLast`. Porque é que `removeLast` tem complexidades diferentes nas duas?

**Q2. [Nós Sentinela (*Dummy Nodes*) — Cap. 5.3 / FP02 Parte I Ex. 2–3]**
O que são **nós sentinela** numa lista simplesmente ou duplamente ligada? Qual a vantagem algorítmica concreta de os utilizar nas operações de inserção e remoção, e qual o pequeno custo adicional?

**Q3. [Afirmação Clássica dos Apontamentos / Resumo — Cap. 4.7 Ex. 5 / `Resumo_Nei.md`]**
Comente rigorosamente a afirmação: *"É sempre possível concatenar duas listas ligadas de tamanho `n` e `m` com uma complexidade temporal de `O(1)`."* Em que condições é verdadeira e em que condições é falsa?

**Q4. [Tabela de Complexidades Big-O — Ficha FP06 Ex. 7 + Extensão]**
Complete a complexidade temporal assintótica (`Big-O`) no pior caso para cada estrutura abaixo (sem nós sentinela):

| Operação | Lista Simplesmente Ligada (só `head`) | Lista Simplesmente Ligada (`head` + `tail`) | Lista Circular Simples (só aponta para `tail`, onde `tail.next == head`) | Lista Duplamente Ligada (`head` + `tail`) |
|---|---|---|---|---|
| Inserir no início | ? | ? | ? | ? |
| Inserir no fim | ? | ? | ? | ? |
| Remover o primeiro | ? | ? | ? | ? |
| Remover o último | ? | ? | ? | ? |
| Travessia completa / Pesquisa | ? | ? | ? | ? |

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Pergunta Real de Exame — `EN 14/15` Q1]**
Considere uma lista simplesmente ligada não ordenada cujo primeiro nó é referenciado pelo atributo `LinearNode<T> front` (e `int count`), usando a classe `LinearNode<T>` (`getElement()`, `getNext()`, `setNext(...)`).
a) Escreva em Java o método `public T removerElemento(T target) throws EmptyCollectionException, ElementNotFoundException` que remove a primeira ocorrência de `target`, tratando todos os casos especiais (lista vazia, remoção na cabeça `front`, remoção no meio/fim e elemento inexistente).
b) Qual o melhor algoritmo de pesquisa para verificar que o elemento já não está numa lista não ordenada deste tipo e qual a sua complexidade?

**Q6. [Perguntas Reais de Exame — `EN 15/16` Q2 e `EN 17/18` Q1]**
Considere agora uma **lista simplesmente ligada ordenada** por ordem crescente (`front` aponta para o menor elemento, sem `rear`), onde os elementos implementam `Comparable<T>`:
a) Escreva em Java o método `public void adicionarOrdenado(T elem)` usando `LinearNode<T>`.
b) Escreva em Java o método `public boolean existeOrdenado(T target)` tirando partido do facto de a lista estar ordenada para parar cedo quando possível.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a) Array vs. Lista Ligada:**
  - **Memória:** O array ocupa um bloco **contíguo e de tamanho fixo** (pode desperdiçar posições vazias ou exigir realocação/cópia `O(n)` quando enche), mas não gasta memória com apontadores; a lista ligada aloca **dinamicamente** apenas os nós necessários, mas gasta memória extra por elemento para guardar o objeto nó e as referências (`next`/`previous`).
  - **Acesso por índice:** Array tem acesso direto **`O(1)`** (`arr[i]`); Lista ligada obriga a percorrer sequencialmente desde a extremidade **`O(n)`**.
  - **Inserção/Remoção:** No início (ou após um nó já localizado), a lista ligada faz apenas trocas locais de referências em **`O(1)`**, enquanto o array precisa de deslocar (*shift*) até `n` elementos em **`O(n)`**.
- **b) Lista Simplesmente Ligada vs. Duplamente Ligada (ambas com `front` e `rear`):**
  - **Memória:** Simplesmente ligada guarda **1 referência** por nó (`next` + `element`); Duplamente ligada guarda **2 referências** por nó (`next`, `previous` + `element`) e permite travessia bidirecional.
  - **Operações:** `addToFront`, `addToRear` e `removeFirst` são **`O(1)`** em ambas. Porém, **`removeLast` é `O(n)` na lista simplesmente ligada** e **`O(1)` na lista duplamente ligada**!
  - **Motivo:** Para remover o último nó (`rear`), é obrigatório colocar o `next` do **penúltimo nó** a `null` e atualizar `rear` para esse penúltimo nó. Na lista simplesmente ligada não há ponteiro `previous`, pelo que é forçoso percorrer desde `front` até ao penúltimo nó (`O(n)`); na duplamente ligada acede-se diretamente a `rear.getPrevious()` em `O(1)`.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **Definição:** Nós sentinela (*dummy nodes*) são nós fictícios colocados permanentemente nas extremidades da estrutura (ex.: um nó `head` no início de uma lista simplesmente ligada, ou `head` e `tail` fictícios numa lista duplamente ligada) que **não armazenam dados válidos da coleção** (`element == null`).
- **Vantagem algorítmica:** Eliminam os casos especiais de fronteira (`if (front == null)` ou `if (current == front)`). Qualquer inserção ou remoção real passa a ocorrer **sempre entre nós existentes** (após um nó válido), tornando o código mais simples, uniforme e menos propenso a `NullPointerException` ou perda da referência `front`.
- **Custo:** Ocupam permanentemente 1 ou 2 objetos nó extra em memória (custo espacial constante `O(1)`), mesmo quando a lista está logicamente vazia (`head.next == tail`).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- A afirmação **não é universalmente verdadeira — depende das referências mantidas pela implementação**:
  - **É `O(1)`** se a primeira lista mantiver uma referência direta para o seu **último nó (`rear`/`tail`)** (ou se for uma lista circular com ponteiro para a cauda, ou duplamente ligada com `front` e `rear`): basta ligar `lista1.rear.setNext(lista2.front)` (e `lista2.front.setPrevious(lista1.rear)` se for dupla), atualizar `lista1.rear = lista2.rear` e somar `count` (`count1 += count2`), tudo em tempo constante **`O(1)`**.
  - **É `O(n)`** se a lista simplesmente ligada mantiver apenas referência para a cabeça (`front`): nesse caso é necessário percorrer todos os `n` nós da primeira lista até encontrar o último antes de ligar à segunda lista. *(Nota adicional: se as listas forem **ordenadas** e quisermos manter a ordenação global fundindo os elementos, a fusão/merge custa `O(n + m)`).*
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

| Operação | Simples (só `head`) | Simples (`head` + `tail`) | Circular Simples (ponteiro `tail`) | Duplamente Ligada (`head` + `tail`) |
|---|---|---|---|---|
| **Inserir no início** | `O(1)` | `O(1)` | `O(1)` *(via `tail.next`)* | `O(1)` |
| **Inserir no fim** | `O(n)` | `O(1)` | `O(1)` *(inserir após `tail` e avançar `tail`)* | `O(1)` |
| **Remover o primeiro** | `O(1)` | `O(1)` | `O(1)` *(via `tail.next`)* | `O(1)` |
| **Remover o último** | `O(n)` | `O(n)` *(falta `prev`!)* | `O(n)` *(falta `prev`!)* | `O(1)` |
| **Travessia / Pesquisa** | `O(n)` | `O(n)` | `O(n)` | `O(n)` |
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) Código Java (`removerElemento`):**
```java
public T removerElemento(T target) throws EmptyCollectionException, ElementNotFoundException {
    if (front == null) { // ou isEmpty()
        throw new EmptyCollectionException("A lista está vazia.");
    }

    boolean found = false;
    LinearNode<T> previous = null;
    LinearNode<T> current = front;

    while (current != null && !found) {
        if (target.equals(current.getElement())) {
            found = true;
        } else {
            previous = current;
            current = current.getNext();
        }
    }

    if (!found) {
        throw new ElementNotFoundException("Elemento não encontrado na lista.");
    }

    // Caso 1: Remoção do primeiro nó (cabeça)
    if (current == front) {
        front = front.getNext();
    } else {
        // Caso 2: Remoção no meio ou no fim
        previous.setNext(current.getNext());
    }

    current.setNext(null); // boa prática para GC
    count--;
    return current.getElement();
}
```
- **b)** Como a lista é **não ordenada** e **ligada** (sem acesso aleatório por índice), o único e melhor algoritmo possível é a **Pesquisa Linear (Sequencial)**: percorrer de `front` até `null` comparando `target.equals(current.getElement())`. Para confirmar que um elemento **já não existe** na lista (ou que não há mais ocorrências), é obrigatório percorrer todos os `n` nós até `null`, com complexidade **`O(n)`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

- **a) Inserção em Lista Simplesmente Ligada Ordenada:**
```java
@SuppressWarnings("unchecked")
public void adicionarOrdenado(T elem) {
    if (!(elem instanceof Comparable)) {
        throw new IllegalArgumentException("O elemento tem de implementar Comparable.");
    }
    Comparable<T> compElem = (Comparable<T>) elem;
    LinearNode<T> newNode = new LinearNode<>(elem);

    // Caso 1: Lista vazia ou novo elemento menor/igual à cabeça
    if (front == null || compElem.compareTo(front.getElement()) <= 0) {
        newNode.setNext(front);
        front = newNode;
    } else {
        // Caso 2: Procurar posição correta mantendo ponteiro previous
        LinearNode<T> previous = front;
        LinearNode<T> current = front.getNext();

        while (current != null && compElem.compareTo(current.getElement()) > 0) {
            previous = current;
            current = current.getNext();
        }

        newNode.setNext(current);
        previous.setNext(newNode);
    }
    count++;
}
```
- **b) Pesquisa com Paragem Antecipada em Lista Ordenada (`EN 17/18` Q1):**
```java
@SuppressWarnings("unchecked")
public boolean existeOrdenado(T target) {
    Comparable<T> compTarget = (Comparable<T>) target;
    LinearNode<T> current = front;

    while (current != null) {
        int cmp = compTarget.compareTo(current.getElement());
        if (cmp == 0) {
            return true; // Encontrou!
        }
        if (cmp < 0) {
            return false; // Paragem antecipada: como está crescente, já não pode aparecer à frente!
        }
        current = current.getNext();
    }
    return false;
}
```
*(Nota teórica importante: apesar da paragem antecipada reduzir o caso médio para cerca de `n/2` comparações quando o elemento não existe, a complexidade assintótica no caso médio e pior caso continua a ser **`O(n)`** porque não é possível aplicar Pesquisa Binária em `O(log n)` sem acesso direto ao elemento central).*
</details>
