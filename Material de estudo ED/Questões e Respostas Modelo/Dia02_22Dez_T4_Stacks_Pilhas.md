# Dia 2 (22 dez) — Tema 4: Pilhas — Stacks (LIFO)

**Fontes do material:** `Apontamentos_ED_CAP6.pdf` (Cap. 6) | `2024.ED.Aula04.pdf` | `ED.FP03.pdf`, `ED.FP06.pdf` (Ex. 1, 3, 8) | `StackADT.java`, `ArrayStack.java`, `LinkedStack.java`, `ArraySmackStack.java` | Exames `EN 14/15` Q3, `ER 15/16` Q2

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Pergunta Real de Exame — `EN 14/15` Q3 e `ER 15/16` Q2]**
a) Que tipos de estruturas de dados podem ser usadas para implementar uma `Stack` (`push`, `pop`, `peek`, `isEmpty`, `size`)? Explique o funcionamento de cada alternativa (`ArrayStack` vs. `LinkedStack`) e compare as suas vantagens, desvantagens, uso de memória e complexidades.
b) Se implementarmos uma `Stack` com lista ligada, devemos usar uma **lista simplesmente ligada**, uma **lista duplamente ligada** ou não há diferença? Justifique.
c) Comente a questão do exame `ER 15/16`: *"Posso implementar uma Stack com qualquer estrutura de dados? Justifique e exemplifique."*

**Q2. [Design de `ArrayStack` e de `java.util.Stack` — Cap. 6.6 / FP03 Parte I Ex. 5 / Cap. 6.9 Ex. 1]**
a) Na implementação `ArrayStack` das aulas, a base da pilha fica fixa no índice `0` e o atributo `int top` indica simultaneamente o número de elementos e a próxima posição livre. O que aconteceria à complexidade de `push` e `pop` se colocássemos o **topo sempre no índice `0`**?
b) Porque é que em `ArrayStack.pop()` fazemos explicitamente `stack[top] = null;` antes de devolver o elemento?
c) Que crítica de desenho orientado a objetos fazem os slides (`Aula 04`) à classe nativa `java.util.Stack` do Java?

**Q3. [`SmackStack` — Ficha FP06 Ex. 1 / Correção ao `Resumo_Nei.md`]**
O que é uma `SmackStack` (`SmackStackADT<T> extends StackADT<T>`), o que faz a operação `smack()`, e qual é a complexidade temporal de `smack()` numa `ArraySmackStack` que herda de `ArrayStack`? *(Atenção: corrija o erro frequente de dizer que Stack é LIFO e SmackStack é FILO!).*

**Q4. [Traçagem de Avaliação Postfix (Notação Polonesa Inversa) — Cap. 6.5 / FP03 Parte II]**
Explique o algoritmo que utiliza uma `Stack` para avaliar expressões aritméticas em notação **Postfix** e apresente a **traçagem passo a passo** (estado da `Stack` após cada token lido) para a expressão:
`7 4 -3 * 1 5 + / *`

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Deteção e Correção de Bug Crítico — `DataStructures/src/.../LinkedStack.java`]**
No código `LinkedStack.java` presente na pasta `DataStructures/src`, o método `pop()` foi escrito assim:
```java
public T pop() throws EmptyCollectionException {
    if (isEmpty()) {
        throw new EmptyCollectionException("Empty Stack");
    }
    LinearNode<T> oldHead = this.head;
    oldHead.setNext(null);
    this.head = this.head.getNext();
    this.size--;
    return oldHead.getElement();
}
```
a) Identifique o **erro grave** neste código e explique exatamente o que acontece à pilha quando tem 3 elementos (`[C -> B -> A]`) e executamos um único `pop()`.
b) Reescreva os métodos `push(T element)` e `pop()` corretos para `LinkedStack<T>`.

**Q6. [Validação de Parênteses Balanceados com `StackADT` — Cap. 6 / FP06 Ex. 8]**
Escreva em Java um método estático `public static boolean parentesesValidos(String expr)` que utiliza uma `StackADT<Character>` (`new LinkedStack<>()`) para verificar se todos os delimitadores `()`, `[]` e `{}` numa expressão matemática estão corretamente abertos, fechados pela ordem certa e sem delimitadores pendentes no fim (tratando expressões incompletas como `"((2+3)"` ou fechamentos sem abertura como `")("`).

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a) Alternativas de implementação de `StackADT`:**
  1. **Baseada em Array Dinâmico (`ArrayStack`):** Mantém um array `T[] stack` com a base fixa em `0` e um inteiro `top` (próxima posição livre / contador).
     - *Complexidade:* `push`, `pop`, `peek`, `isEmpty`, `size` são **`O(1)`** (sendo `push` **`O(1)` amortizado** e **`O(n)` no pior caso** apenas quando o array enche e executa `expandCapacity()`, alocando um array com o dobro do tamanho e copiando os `n` elementos).
     - *Vantagens:* Sem sobrecarga de objetos nó/apontadores por elemento e excelente localidade em cache.
     - *Desvantagens:* Pode desperdiçar memória pré-alocada não utilizada e sofre pausas `O(n)` nos redimensionamentos.
  2. **Baseada em Lista Simplesmente Ligada (`LinkedStack`):** Mantém uma referência `LinearNode<T> top` para a cabeça da lista e `int count`. `push` insere um novo nó à cabeça (`newNode.setNext(top); top = newNode;`) e `pop` remove à cabeça (`top = top.getNext();`).
     - *Complexidade:* Todas as operações (`push`, `pop`, `peek`, `isEmpty`, `size`) são **`O(1)` estrito no pior caso** (nunca há redimensionamento).
     - *Vantagens:* Cresce e encolhe dinamicamente ocupando sempre o número exato de nós necessários.
     - *Desvantagens:* Gasta memória extra em cada elemento para o objeto `LinearNode` e a referência `next`, além do custo de alocação/GC de nós individuais.
- **b) Lista simplesmente ligada vs. duplamente ligada numa `Stack`:**
  Deve usar-se uma **lista simplesmente ligada**. Como numa `Stack` todas as inserções e remoções acontecem **exclusivamente na cabeça (`top`)**, nunca é necessário navegar para trás (`previous`). Uma lista duplamente ligada teria exatamente a mesma complexidade `O(1)`, mas desperdiçaria memória (uma referência `previous` extra por nó) e instruções adicionais de atualização de ponteiros sem qualquer benefício.
- **c) Implementar `Stack` com qualquer estrutura de dados (`ER 15/16` Q2):**
  Em termos de **camadas de abstração**, uma `Stack` pode ser construída por composição sobre qualquer estrutura que permita distinguir a ordem de chegada (por exemplo, um Array, uma Lista Ligada, ou até teoricamente uma `PriorityQueue`/`MaxHeap` atribuindo um número de sequência crescente a cada `push`, o que custaria `O(log n)` — ou duas `Queues`, custando `O(n)`). Contudo, estruturas como conjuntos não ordenados ou tabelas de hash puras (sem carimbo de ordem) não preservam a ordem LIFO, e mesmo uma `Heap` ou `BST` seria **ineficiente (`O(log n)`) e desadequada**. Por isso, as representações naturais e ótimas (`O(1)`) são o **Array Dinâmico** e a **Lista Simplesmente Ligada**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a)** Se o topo ficasse fixo no índice `0`, cada `push` obrigaria a deslocar (*shift*) todos os `n` elementos existentes uma posição para a direita, e cada `pop` obrigaria a deslocar todos os elementos uma posição para a esquerda — degradando `push` e `pop` de **`O(1)` para `O(n)`**! Fixando a base em `0` e fazendo crescer o `top` no final ocupado do array, nunca há deslocamentos.
- **b)** Para evitar ***memory leaks* (retenção indevida de memória / *loitering*)**: se apenas fizermos `top--`, a posição `stack[top]` no array continua a guardar uma referência ativa para o objeto removido, impedindo o *Garbage Collector* do Java de libertar esse objeto da memória até que outro `push` sobrescreva essa posição.
- **c)** Na biblioteca padrão do Java, `java.util.Stack<E>` **herda (`extends`) de `Vector<E>`**. Isso viola o princípio de encapsulamento do ADT `Stack` (LIFO estrito), pois expõe publicamente métodos de lista indexada como `get(index)`, `remove(index)` ou `insertElementAt(elem, index)`, permitindo corromper o meio da pilha. (Usar composição em vez de herança evita esse erro).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **Correção importante:** `LIFO` (*Last-In, First-Out*) e `FILO` (*First-In, Last-Out*) significam exatamente a **mesma coisa** (uma `Stack` normal)!
- Uma **`SmackStack`** (`SmackStackADT<T> extends StackADT<T>`) é uma extensão do ADT `Stack` que mantém todas as operações LIFO normais no topo (`push`, `pop`, `peek` em `O(1)`), mas adiciona a operação especial **`T smack()`**, que **remove e devolve o elemento que está na base (fundo) da pilha** (isto é, o elemento mais antigo).
- Numa `ArraySmackStack` (que herda de `ArrayStack` com a base no índice `0`), `smack()` guarda `stack[0]` e tem de deslocar todos os restantes `top - 1` elementos uma posição para a esquerda (`stack[i] = stack[i + 1]`), decrementando `top` e limpando `stack[top] = null`. Por isso, `smack()` tem complexidade **`O(n)`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **Algoritmo de Avaliação Postfix:** Percorre-se a expressão da esquerda para a direita:
  1. Se o token for um **operando** (número), faz-se `push(valor)`.
  2. Se o token for um **operador binário** (`+`, `-`, `*`, `/`), fazem-se dois `pop()`s: o **1.º `pop()` é o operando direito (`op2`)** e o **2.º `pop()` é o operando esquerdo (`op1`)**; calcula-se `op1 <op> op2` e faz-se `push(resultado)`.
  3. No final, o resultado da expressão é o único valor restante no topo da `Stack`.
- **Traçagem para `7 4 -3 * 1 5 + / *`:** (base à esquerda → topo à direita)
  1. Lê `7` → `push(7)` → Stack: `[7]`
  2. Lê `4` → `push(4)` → Stack: `[7, 4]`
  3. Lê `-3` → `push(-3)` → Stack: `[7, 4, -3]`
  4. Lê `*` → `op2 = -3`, `op1 = 4` → `4 * (-3) = -12` → `push(-12)` → Stack: `[7, -12]`
  5. Lê `1` → `push(1)` → Stack: `[7, -12, 1]`
  6. Lê `5` → `push(5)` → Stack: `[7, -12, 1, 5]`
  7. Lê `+` → `op2 = 5`, `op1 = 1` → `1 + 5 = 6` → `push(6)` → Stack: `[7, -12, 6]`
  8. Lê `/` → `op2 = 6`, `op1 = -12` → `-12 / 6 = -2` → `push(-2)` → Stack: `[7, -2]`
  9. Lê `*` → `op2 = -2`, `op1 = 7` → `7 * (-2) = -14` → `push(-14)` → Stack: `[-14]`
  - **Resultado final:** **`-14`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) O Bug:** `oldHead` e `this.head` apontam exatamente para o **mesmo objeto `LinearNode`** em memória (`C`). Ao executar `oldHead.setNext(null);` **antes** de `this.head = this.head.getNext();`, o método apaga a ligação de `C` para `B`! Logo a seguir, `this.head.getNext()` devolve `null`, pelo que **`this.head` fica `null` e os nós `B` e `A` são perdidos de imediato**, embora `this.size` fique igual a `2` (causando `NullPointerException` no próximo `peek()` ou `pop()`).
- **b) Implementação Correta de `push` e `pop` em `LinkedStack<T>`:**
```java
@Override
public void push(T element) {
    LinearNode<T> newNode = new LinearNode<>(element);
    newNode.setNext(this.top); // 1.º ligar novo nó ao topo atual
    this.top = newNode;        // 2.º atualizar topo
    this.count++;
}

@Override
public T pop() throws EmptyCollectionException {
    if (isEmpty()) {
        throw new EmptyCollectionException("A Stack está vazia.");
    }
    LinearNode<T> removed = this.top;
    this.top = this.top.getNext(); // 1.º avançar top para o nó seguinte!
    removed.setNext(null);         // 2.º só agora isolar o nó removido
    this.count--;
    return removed.getElement();
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

```java
public static boolean parentesesValidos(String expr) {
    if (expr == null) {
        return false;
    }
    StackADT<Character> stack = new LinkedStack<>();

    for (int i = 0; i < expr.length(); i++) {
        char c = expr.charAt(i);

        if (c == '(' || c == '[' || c == '{') {
            stack.push(c);
        } else if (c == ')' || c == ']' || c == '}') {
            if (stack.isEmpty()) {
                return false; // Fecho sem abertura correspondente!
            }
            try {
                char abertura = stack.pop();
                if ((c == ')' && abertura != '(') ||
                    (c == ']' && abertura != '[') ||
                    (c == '}' && abertura != '{')) {
                    return false; // Tipo de delimitador cruzado/incorreto!
                }
            } catch (EmptyCollectionException e) {
                return false;
            }
        }
    }

    // Só é válida se não sobrarem aberturas por fechar!
    return stack.isEmpty();
}
```
*(Nota: se o problema também exigir proibir parênteses vazios como `"()"`, basta verificar adicionalmente se `c == ')' && i > 0 && expr.charAt(i - 1) == '('` e retornar `false`).*
</details>
