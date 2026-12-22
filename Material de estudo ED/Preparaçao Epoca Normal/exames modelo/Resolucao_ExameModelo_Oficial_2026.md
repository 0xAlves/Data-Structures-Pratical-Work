# Resolução Modelo — Exame Modelo Oficial do Professor (2026/2027)

**Referência:** `2026.ED.ExameModelo_4bfe5a6cbfe09666ab11ab23b2515ae9.pdf` (Duração: 2h | Sem consulta)

---

## PARTE 1 (14 valores)

### 1) (2 valores) Fila implementada como Array Circular de capacidade `N` (`front`, `rear`, `count`)
- **a) Inserir um elemento no fim da fila (`enqueue`), estando a fila não cheia:** **`O(1)`**
  - *Justificação:* Acede diretamente à posição livre `queue[rear] = elem`, avança o índice com aritmética modular `rear = (rear + 1) % N` e incrementa o tamanho, num número constante de instruções independentes de `n`.
- **b) Remover o elemento que se encontra no início da fila (`dequeue`):** **`O(1)`**
  - *Justificação:* Lê diretamente `queue[front]`, limpa a posição (`null`), e avança o índice de início modularmente `front = (front + 1) % N` sem deslocar nenhum dos restantes elementos do array.
- **c) Consultar o elemento do início da fila sem o remover (`first`):** **`O(1)`**
  - *Justificação:* Devolve diretamente o elemento armazenado no índice `queue[front]`.
- **d) Verificar se um determinado elemento existe na fila:** **`O(n)`** *(onde `n <= N` é o nº de elementos na fila)*
  - *Justificação:* Uma fila não mantém os elementos ordenados por valor; no pior caso (elemento no fim ou inexistente) é necessário percorrer sequencialmente todos os `n` elementos desde `front` até `rear`.
- **e) Duplicar a capacidade do array quando a fila fica cheia (`expandCapacity`):** **`O(N)`** *(ou `O(n)`, pois a fila está cheia logo `n = N`)*
  - *Justificação:* É necessário alocar um novo array de tamanho `2N` e copiar, um a um, todos os `N` elementos da fila antiga pela sua ordem lógica FIFO (começando em `front` com avanço modular `% N`) para as posições `0 .. N - 1` do novo array, repondo `front = 0` e `rear = N`.

---

### 2) (2/3 valores) Rebalanceamento de Árvore AVL após inserir `45`
Árvore dada após inserir `45`:
```text
        20
       /  \
     10    30
          /  \
        25    40
                \
                 45
```
- **1. Cálculo dos Fatores de Balanceamento** *(adotando a convenção das aulas `FB(nó) = altura(dir) - altura(esq)`, onde árvore vazia tem altura `-1` e folha tem altura `0`; nota: se usar `altura(esq) - altura(dir)`, os sinais ficam simétricos `-` em vez de `+`)*:
  - `FB(45) = -1 - (-1) = 0` (altura `0`)
  - `FB(40) = 0 - (-1) = +1` (altura `1`)
  - `FB(25) = 0` (altura `0`)
  - `FB(30) = 1 - 0 = +1` (altura `2`: subárvore esq `25` tem altura `0`, subárvore dir `40->45` tem altura `1`)
  - `FB(10) = 0` (altura `0`)
  - **`FB(20) = 2 - 0 = +2`** (subárvore esq `10` tem altura `0`; subárvore dir `30` tem altura `2`).
- **2. Nó desbalanceado e tipo de rotação necessária:**
  - O nó desbalanceado é a **raiz `20`** (`|FB(20)| = 2 > 1`).
  - Como `FB(20) = +2` (pesada à direita) e o seu filho direito `30` tem o **mesmo sinal** `FB(30) = +1` (também pesada à direita — caso **Direita-Direita**), é necessária uma **Rotação Simples à Esquerda** sobre o nó `20`.
- **3. Processo de rebalanceamento:**
  - O filho direito `30` sobe para se tornar a **nova raiz** da árvore.
  - A antiga raiz `20` desce para **filho esquerdo de `30`** (mantendo `10` como seu filho esquerdo).
  - A subárvore esquerda que pertencia a `30` (**nó `25`**, cujos valores satisfazem `20 < 25 < 30`) é transferida e passa a ser o **novo filho direito de `20`**.
  - A subárvore direita de `30` (`40 -> 45`) mantém-se inalterada à direita de `30`.
- **4. Árvore resultante e confirmação da propriedade AVL:**
```text
          30 (FB = 0)
        /    \
 (0)  20      40 (+1)
     /  \       \
   10    25      45 (0)
  (0)   (0)
```
  - **Confirmação:**
    1. *Propriedade BST preservada:* Travessia em-ordem `10 < 20 < 25 < 30 < 40 < 45` (todos à esquerda de cada nó são menores e à direita maiores).
    2. *Propriedade AVL satisfeita:* Novos fatores de balanceamento: `FB(10) = 0`, `FB(25) = 0`, `FB(45) = 0`, `FB(20) = 0 - 0 = 0`, `FB(40) = 0 - (-1) = +1`, `FB(30) = 1 - 1 = 0`. Todos pertencem a `{-1, 0, +1}`!

*(Questões `3)` a `7)` omitidas no PDF modelo do professor).*

---

## PARTE 2 (6 valores) — Sistema `Jogo` / `Mochila` (`StackADT` e `UnorderedListADT`)

### 1) (2 valores) Análise e Correção de `usarRecurso()`
*Contexto inicial:* `localAtual = Floresta` (**sem sobreviventes** → `kit.podeUsar(this)` devolve **`false`**; `agua.podeUsar(this)` devolve **`true`** e soma `+3` ao tempo). `tempoRestante = 2.0`, `mochila` vazia.
Após `mochila.push(agua); mochila.push(kit);`:
- `mochila` (do topo para a base): **`[kit, agua]`**, `tempoRestante = 2.0`.

- **a) Valor devolvido, `toString` da mochila (topo → base) e tempo restante após cada passo (com o código original):**
  - **Passo `(1)` — `boolean ok1 = usarRecurso();`:**
    - Faz logo `r = mochila.pop()` (retira `kit` da mochila!).
    - `kit.podeUsar(this)` é `false` (não há sobreviventes na Floresta), logo entra no `if` e **devolve `ok1 = false`** — mas **não voltou a colocar `kit` na mochila**!
    - *Estado após (1):* Retorno = **`false`** | `mochila.toString()` = **`[agua]`** | `tempoRestante` = **`2.0`**.
  - **Passo `(2)` — `boolean ok2 = usarRecurso();`:**
    - Como o `kit` desapareceu indevidamente, o topo agora é `agua`! Faz `r = mochila.pop()` (retira `agua`).
    - `agua.podeUsar(this)` é `true` → executa `agua.usar(this)` (`tempoRestante` sobe `2.0 + 3.0 = 5.0`), guarda `agua` em `recursosUsados` e **devolve `ok2 = true`**.
    - *Estado após (2):* Retorno = **`true`** | `mochila.toString()` = **`[]` (vazia)** | `tempoRestante` = **`5.0`**.
  - **Passo `(3)` — `int valor = valorRecursosNaoUsados();`:**
    - Como a `mochila` ficou vazia (`kit` foi perdido no passo 1 e `agua` foi consumida no passo 2), a soma dos recursos na mochila é **`0`**.
    - *Estado após (3):* Retorno = **`0`** | `mochila.toString()` = **`[]` (vazia)** | `tempoRestante` = **`5.0`**.

- **b) O que está errado e que regra do enunciado foi violada:**
  - O método executa **`mochila.pop()`** (que **remove** o elemento do topo) **antes** de verificar `r.podeUsar(this)`. Quando o recurso do topo não pode ser usado, o método faz `return false;` mas o recurso já foi removido e descartado permanentemente (nem fica na mochila nem vai para `recursosUsados`), desbloqueando indevidamente o recurso seguinte.
  - **Regra violada:** *"Se o recurso do topo não puder ser usado, a ação é inválida: o jogador é informado, **nada muda** e escolhe outra ação"* (e a regra LIFO de que o recurso abaixo do topo não pode ser acedido nem os pontos do `kit` não usado serem perdidos).

- **c) Correção para `usarRecurso()`** *(basta consultar primeiro com `peek()` e só fazer `pop()` se `podeUsar` for `true`!)*:
```java
public boolean usarRecurso() throws EmptyCollectionException {
    Recurso r = mochila.peek(); // Consulta o topo SEM o remover!
    if (!r.podeUsar(this)) {
        return false;           // Nada muda na mochila nem no jogo
    }
    mochila.pop();              // Só remove agora que sabemos que é válido
    r.usar(this);
    recursosUsados.addToRear(r);
    return true;
}
```
*(Alternativa igualmente válida: manter `r = mochila.pop()`, mas dentro do `if (!r.podeUsar(this))` fazer `mochila.push(r); return false;`).*

- **d) Com a implementação corrigida, o que devolveriam `(1)`, `(2)` e `(3)`, e como usar a água:**
  - **`(1)` devolve `false`** (`kit` é espreitado com `peek()`, não pode ser usado na Floresta e **permanece no topo**: mochila `[kit, agua]`, tempo `2.0`).
  - **`(2)` devolve `false`** (o `kit` continua no topo da mochila a bloquear a `agua`: mochila `[kit, agua]`, tempo `2.0`).
  - **`(3)` devolve `7`** (`kit` vale `5` pontos + `agua` vale `2` pontos = **`7` pontos** não usados na mochila).
  - **O que o jogador teria de fazer para conseguir usar a `agua`:** Pela política LIFO da `mochila`, tem primeiro de **retirar/usar o `kit` médico que está no topo** — para isso, o jogador precisa de **mover-se para um `Local` onde exista pelo menos um `Sobrevivente` disponível (`isDisponivel() == true`)**, usar aí o `kit` médico (`usarRecurso()` → `true`), e só depois `agua` ficará no topo da mochila pronta a ser usada!

---

### 2) (2 valores) Comparação das Abordagens A (`StackADT` pura + auxiliar) vs. B (`DoubleUnorderedList` + `Iterator`)

- **a) Algoritmo de `listar()` na Abordagem A e estrutura auxiliar obrigatória:**
  - **Estrutura auxiliar necessária:** Outra **Pilha (`StackADT<Recurso> aux = new LinkedStack<>()`)**!
  - **Algoritmo:**
    1. Criar uma lista vazia `UnorderedListADT<Recurso> lista = new DoubleLinkedUnorderedList<>()` (ou `ArrayUnorderedList`) e uma pilha auxiliar `StackADT<Recurso> aux`.
    2. Enquanto `!this.isEmpty()`: fazer `Recurso r = this.pop()`, adicionar `lista.addToRear(r)` (para listar do topo para a base) e empilhar `aux.push(r)` (na pilha auxiliar a ordem fica temporariamente invertida: base no topo, topo na base).
    3. Enquanto `!aux.isEmpty()`: fazer `this.push(aux.pop())` — esta segunda inversão LIFO **restaura exatamente a ordem original** da mochila (`[topo -> base]`)!
    4. Devolver `lista`.

- **b) O que aconteceria a `mochila = [kit, agua]` (topo = `kit`, base = `agua`) se a estrutura auxiliar fosse uma Fila (`QueueADT`):**
  - 1.ª fase (`pop` da mochila → `enqueue` na fila): sai `kit` (entra 1.º na fila), sai `agua` (entra 2.º na fila) → Fila fica `[frente: kit, fim: agua]`.
  - 2.ª fase (`dequeue` da fila → `push` de volta na mochila): sai primeiro `kit` da fila (vai para o **fundo** da mochila!) e sai depois `agua` (fica no **topo** da mochila!) → A mochila passaria a **`[agua, kit]` (ordem invertida!)**.
  - **Consequência grave nas regras do jogo:** Sempre que o jogo mostrasse o estado no ecrã, **a mochila seria invertida**, violando a regra fundamental *"o último apanhado é o primeiro a poder ser usado"* (na Floresta, após listar o estado 1 vez, a `agua` passaria ilegalmente para o topo à frente do `kit`!).

- **c) Complexidade temporal no pior caso (`n` recursos na mochila; assumindo lista ligada ou array sem custo de `podeUsar` externo):**

| Operação | Abordagem A (`StackADT` + `Stack` auxiliar) | Abordagem B (`DoubleUnorderedList` + `Iterator`) |
|---|---|---|
| **Apanhar recurso (`push`)** | **`O(1)`** *(se `LinkedStack`; `O(n)` no pior caso se `ArrayStack` expandir)* | **`O(1)`** *(`addToFront` em lista duplamente ligada)* |
| **Usar recurso (`peek` + `pop`)** | **`O(1)`** *(a nível da mochila)* | **`O(1)`** *(`first` + `removeFirst` em lista duplamente ligada)* |
| **Mostrar o estado (`listar`)** | **`O(n)`** *(mas faz `2n` pops + `2n` pushes + `n` `addToRear`)* | **`O(n)`** *(1 passagem simples de leitura pelo `Iterator`)* |
| **Calcular valor final (`valorTotal`)** | **`O(n)`** *(novamente `2n` pops + `2n` pushes)* | **`O(n)`** *(1 passagem simples de leitura pelo `Iterator`)* |

- **d) Qual abordagem escolheria sabendo que o estado é mostrado em todos os turnos? Justificação:**
  - Escolheria claramente a **Abordagem B**.
  - *Justificação:*
    1. Mantém `push` (`addToFront`), `pop` (`removeFirst`) e `peek` (`first`) em **`O(1)` estrito no pior caso** (sem redimensionamentos) e continua a proteger o exterior se a variável em `Jogo` for tipada pela interface `StackADT<Recurso>` / `Iterable<Recurso>`.
    2. Como o estado é mostrado **em todos os turnos**, a Abordagem A teria de esvaziar e reconstruir fisicamente a mochila inteira em cada turno (`4n` mutações `push`/`pop` e alocação de uma `Stack` auxiliar de espaço **`O(n)`**), enquanto a **Abordagem B percorre os nós apenas para leitura com um `Iterator` numa única passagem (`n` passos) e espaço extra `O(1)`**, sem nunca mutar a estrutura!
