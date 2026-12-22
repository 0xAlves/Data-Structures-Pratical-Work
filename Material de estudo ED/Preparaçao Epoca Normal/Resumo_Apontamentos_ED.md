# Resumo Essencial de Estruturas de Dados — Capítulos 1 a 16 (`Apontamentos`)

> **Fonte 100% fiel aos `Apontamentos` oficiais da UC (Cap. 1 a Cap. 16)** — organizado com tudo o que é realmente importante para o exame (**Grupo I — 14 valores Teórica/Traçagem** e **Grupo II — 6 valores Análise/Depuração de Código Java**).

---

## Cap. 1 e 2 — Plataforma de Coleções do Java (JCF) e Genéricos

### 1.1. Java Collections Framework (`java.util`, introduzida no JDK 1.2)
- **Antes do JDK 1.2:** Existiam apenas `Arrays`, `Vector` e `Hashtable` sem interface unificada.
- **Vantagens da JCF:** 1) **API consistente** entre coleções; 2) **Redução de esforço** (foco na lógica do problema e interoperabilidade); 3) **Maior desempenho e qualidade** (estruturas testadas e otimizadas).
- **Hierarquia fundamental:**
  - `Iterable` → `Collection` → `List` (`ArrayList`, `LinkedList`), `Queue`, `Set` → `SortedSet` → `TreeSet`.
  - **`Map` (`HashMap`, `SortedMap` → `TreeMap`) NÃO herda de `Collection`!** Guarda pares `(chave, valor)` e não elementos isolados.
- **Interface vs. Classe Abstrata vs. Classe Concreta:**
  - **Interface:** Contrato puro de assinaturas de métodos (define o **ADT**, não instanciável).
  - **Classe Abstrata:** Implementação parcial com atributos e métodos comuns (ex.: `count`, `isEmpty()`), deixando métodos específicos por implementar (não instanciável).
  - **Classe Concreta:** Implementa todos os métodos e pode ser instanciada com `new`.

### 1.2. Genéricos (Java 5+)
- **Objetivo principal:** Detetar erros de tipos em **tempo de compilação**, eliminando *casts* manuais inseguros e prevenindo `ClassCastException` em tempo de execução (*runtime*).
- **Regras essenciais que saem em exame:**
  1. **Sem tipos primitivos:** Não existe `Box<int>`; usam-se *wrappers* (`Box<Integer>`) com *autoboxing* e *unboxing*.
  2. **Eliminação de Tipo (*Type Erasure*):** Ao compilar, o Java verifica os tipos e depois **apaga os parâmetros genéricos**, substituindo `T` por `Object` (ou pelo seu limite superior, ex.: `Comparable`) e inserindo *casts* automáticos.
     - *Consequência prática no código:* Em *runtime* `T` não existe, logo **é proibido escrever `new T()` ou `new T[cap]`**. Para criar um array genérico interno faz-se:
       ```java
       T[] array = (T[]) (new Object[capacidade]); // ou new Comparable[cap] se T extends Comparable
       ```
  3. **Covariância dos Arrays vs. Invariância dos Genéricos:**
     - **Arrays são covariantes:** `Object[] b = new Point[10];` compila, mas `b[0] = "texto";` lança **`ArrayStoreException`** em *runtime*.
     - **Genéricos são invariantes:** `ArrayList<Object> b = new ArrayList<Point>();` **dá erro de compilação** (porque devido ao *Type Erasure* o *runtime* não conseguiria impedir inserções inválidas).
  4. **Limites (*Bounds*) e *Wildcards*:**
     - Limite superior de tipo: `<T extends Number & Comparable<T>>` (**a classe vem obrigatoriamente antes das interfaces!**).
     - `<? extends T>` (*Upper bound*): aceita `T` ou subclasses (seguro para **ler**, proibido `add` exceto `null`).
     - `<? super T>` (*Lower bound*): aceita `T` ou superclasses (seguro para **inserir `T`**).
     - `<?>` (*Unbounded*): aceita qualquer tipo quando só se usam métodos independentes de `T` (`size()`, `Object`).
  5. **`Comparable<T>` vs. `Iterable<T>`:**
     - `Comparable<T>` → método `int compareTo(T o)` (`<0`, `0`, `>0`) implementado pelos **elementos** para definir a sua ordem natural.
     - `Iterable<T>` → método `Iterator<T> iterator()` implementado pela **coleção** para permitir ser percorrida (ex.: `for-each`).

---

## Cap. 3 e 4 — ADTs, Classificação de ED e Eficiência dos Algoritmos

### 2.1. ADT vs. Estrutura de Dados
- **Tipo de Dados Abstrato (ADT):** Modelo conceptual definido apenas pelos dados e pelas **operações** suportadas (*o que faz*), ocultando a implementação.
- **Estrutura de Dados:** Implementação física concreta de um ADT numa linguagem (*como faz*, ex.: array ou lista ligada).
- **Importância do Encapsulamento:** Esconde o estado interno (`private`), impedindo que o cliente corrompa invariantes (ex.: remover do meio de uma `Stack`) e permitindo trocar `ArrayStack` por `LinkedStack` sem mexer no código cliente.

### 2.2. Estruturas Lineares vs. Não Lineares (Pergunta Clássica!)
- **Lineares** (elementos em sequência única, cada um com um antecessor e um sucessor):
  - **Listas (`List`):** Ordenadas, Não Ordenadas e Indexadas.
  - **Pilhas (`Stack`):** Política **LIFO** (*Last-In, First-Out*) — operações apenas no `top`, sem pesquisa.
  - **Filas (`Queue`):** Política **FIFO** (*First-In, First-Out*) — inserção em `rear`, remoção em `front`, sem pesquisa.
- **Não Lineares** (organização hierárquica, em rede ou dispersa):
  - **Árvores Gerais e Árvores Binárias:** Hierarquia pai-filhos a partir de uma `root` (binária: máx. 2 filhos).
  - **Árvores Binárias de Pesquisa (`BST`) e `AVL`:** Árvores binárias ordenadas (`esq < nó <= dir`) para pesquisa rápida.
  - **`Heaps` (`Min-Heap` / `Max-Heap`):** Árvores binárias completas com ordem parcial vertical pai-filho (base das Filas de Prioridade).
  - **Grafos (`Graph` / `Network`):** Conjunto de vértices ligados por arestas (direcionadas ou não, com ou sem pesos).
  - **Tabelas de Hash:** Mapeamento direto `chave → índice` através de uma função de hash (`O(1)` médio).

### 2.3. Análise Assintótica de Algoritmos
- **Tempo vs. Espaço:** Compromisso (*trade-off*) — frequentemente gasta-se um pouco mais de memória (ex.: variável `count` ou *buckets* livres numa tabela de hash) para reduzir drasticamente o tempo de execução.
- **Casos de Análise:**
  - **Pior Caso:** Limite máximo garantido para qualquer input de tamanho `n` (**indispensável em sistemas críticos/tempo real**).
  - **Caso Médio:** Desempenho esperado na prática para inputs típicos (**geralmente o mais representativo no dia a dia**, ex.: `QuickSort` e `Hashing`).
  - **Melhor Caso:** Input ideal (ex.: elemento logo na 1.ª posição); raramente útil isoladamente.
- **Notações Assintóticas** (retém-se apenas o **termo dominante** de `f(n)` ignorando constantes; ex.: `8n² + 5n + 12 → O(n²)`):
  - **`O(g(n))` (Big-O):** Limite **superior** (não cresce mais depressa que `g(n)`).
  - **`Ω(g(n))` (Ómega):** Limite **inferior** (cresce pelo menos tão depressa como `g(n)`).
  - **`Θ(g(n))` (Theta):** Limite **exato/restrito** (é simultaneamente `O` e `Ω`).
- **Ordem crescente de complexidade (da mais eficiente para a menos eficiente):**
  `O(1)` < `O(log n)` < `O(n)` < `O(n log n)` < `O(n²)` < `O(n³)` < `O(2ⁿ)`
- **Regras rápidas para código:**
  - 1 ciclo `0..n` → `O(n)` | 2 ciclos aninhados `0..n` (ou `i..n`, soma `n(n+1)/2`) → `O(n²)` | Ciclo que multiplica ou divide por 2 (`i *= 2` ou `n /= 2`) → `O(log₂ n)` | Ciclo `0..n` com ciclo interno `j *= 2` → `O(n log n)`.

---

## Cap. 5 — Estruturas Ligadas e Nós Sentinela

- **Array vs. Lista Ligada:**
  - **Array:** Memória contígua fixa; acesso direto por índice **`O(1)`**; inserir/remover no início ou meio exige deslocar elementos (**`O(n)`**); quando enche exige `expandCapacity()` (**`O(n)`**); pode desperdiçar células vazias, mas não gasta ponteiros.
  - **Lista Ligada:** Alocação dinâmica nó a nó (tamanho exato, nunca enche); gasta memória extra em objetos nó e referências; **acesso por posição/pesquisa é sempre `O(n)`**; inserir/remover na cabeça (ou após nó conhecido) é **`O(1)`**.
- **Lista Simplesmente Ligada (`LinearNode: next`) vs. Duplamente Ligada (`DoubleLinearNode: next, previous`):**
  - A dupla gasta **2 referências por nó** (contra 1 na simples) e permite percorrer nos dois sentidos.
  - **Diferença crítica para exame (`removeLast` e remover nó `p` dado):** Mesmo tendo ponteiro `rear`, numa **lista simplesmente ligada `removeLast()` é `O(n)`** (porque não há `previous` para chegar ao penúltimo nó e pôr o seu `next = null`!), enquanto numa **duplamente ligada `removeLast()` é `O(1)`** (`rear = rear.getPrevious()`). Pelo mesmo motivo, remover um nó `p` já localizado custa `O(1)` na dupla e `O(n)` na simples.
- **Concatenar duas listas ligadas em `O(1)`:** Só é possível se tivermos referência para o **último nó (`rear`)** da 1.ª lista (`l1.rear.setNext(l2.front); l1.rear = l2.rear;`); só com `front` custa `O(n)`.
- **Nós Sentinela (*Dummy Nodes*):** Nós fictícios permanentes no início (`head`) e/ou fim (`tail`) com `element == null`. **Vantagem:** eliminam todos os casos especiais de lista vazia ou inserção/remoção na 1.ª/última posição, simplificando os algoritmos.
- **Regra de ouro ao manipular apontadores (Grupo II!):** Ligar **sempre** o novo nó à estrutura (`novo.setNext(front)`) **antes** de sobrescrever `front = novo`; e ao remover, avançar **sempre** `front = front.getNext()` **antes** de limpar `removido.setNext(null)`!

---

## Cap. 6 — Pilhas (`Stacks` — LIFO)

- **Conceito e Operações (`StackADT<T>`):** Último a entrar é o primeiro a sair (**LIFO**). Operações apenas no topo: `push(T)`, `pop()`, `peek()`, `isEmpty()`, `size()` — todas **`O(1)`**.
- **Implementações:**
  - **`ArrayStack`:** Base fixa no índice `0`; `int top` indica nº de elementos e próxima casa livre. `push`/`pop`/`peek` em **`O(1)`** (`push` é `O(n)` apenas quando expande capacidade). No `pop()` é obrigatório fazer `stack[top] = null;` para o *Garbage Collector* libertar memória! *(Se o topo fosse no índice `0`, `push`/`pop` degradariam para `O(n)`!).*
  - **`LinkedStack`:** Lista **simplesmente ligada** onde `push` e `pop` operam na cabeça `top` em **`O(1)` estrito** (usar lista duplamente ligada aqui só desperdiçaria memória sem ganho!).
  - **Crítica a `java.util.Stack`:** Herda de `Vector`, expondo métodos indexados (`get(i)`, `remove(i)`) que violam o encapsulamento LIFO.
  - *(Variante das fichas: `SmackStack` acrescenta `smack()` para remover o elemento da base — `O(n)` em array).*
- **Aplicações Clássicas:**
  1. **Avaliação de Expressões Postfix (RPN):** Ler da esquerda para a direita → número faz `push`; operador faz **`op2 = pop()` (direito!)**, **`op1 = pop()` (esquerdo!)**, calcula `op1 <op> op2` e faz `push(resultado)`. No fim sobra 1 valor na stack.
  2. **Validação de Parênteses / Tags XHTML:** Abertura faz `push`; fecho verifica se stack não está vazia e se condiz com `pop()`; no fim a stack tem de estar **vazia** (`isEmpty() == true`).
  3. *Call Stack* de funções/recursividade e histórico *Undo*.

---

## Cap. 7 — Filas (`Queues` — FIFO)

- **Conceito e Operações (`QueueADT<T>`):** Primeiro a entrar é o primeiro a sair (**FIFO**). `enqueue(T)` insere na traseira (`rear`), `dequeue()` remove da frente (`front`), `first()` consulta a frente.
- **Porquê Array Circular (`CircularArrayQueue`) em vez de Array Linear?**
  - Num array linear com `front = 0`, cada `dequeue()` obriga a puxar todos os elementos para a esquerda (**`O(n)`**). Se `front` avançasse sem dar a volta, esgotaria o array com espaços livres atrás.
  - No **Array Circular**, `front` e `rear` dão a volta com aritmética modular: **`(indice + 1) % queue.length`**, tornando **`enqueue` e `dequeue` ambos `O(1)`**!
  - **Cuidado crítico no `expandCapacity()` do Array Circular:** **NÃO** se pode copiar `novo[i] = antigo[i]`! Tem de se copiar `count` elementos percorrendo a partir de `front` com `(front + 1) % antigo.length` para `novo[0 .. count-1]` e repor **`front = 0, rear = count`**.
- **`LinkedQueue` (Lista Simplesmente Ligada):** `front` tem de ser a **cabeça** (`dequeue` `O(1)`) e `rear` tem de ser a **cauda** (`enqueue` `O(1)`). **Cuidado crítico no `dequeue()`:** quando a fila fica vazia (`count == 0`), é obrigatório fazer **`rear = null;`**!
- **Aplicações:** Escalonamento CPU/impressão, **Cifra de César com chave repetida** (fazendo `k = dequeue()` e logo `enqueue(k)`), e **Queue com 2 Stacks** (`enqueue` em `stackIn` `O(1)`; `dequeue` de `stackOut`, transferindo `stackIn → stackOut` só quando `stackOut` esvazia: `O(n)` pior caso, **`O(1)` amortizado**).

---

## Cap. 8 — Listas e Padrão `Iterator`

- **3 Categorias de Listas:**
  1. **Lista Ordenada (`OrderedListADT`):** Mantém ordem intrínseca via `Comparable` (`add(T)` procura posição e insere — **`O(n)`** tanto em array [pelos deslocamentos] como em lista ligada [pela procura sequencial]).
  2. **Lista Não Ordenada (`UnorderedListADT`):** Ordem escolhida pelo cliente (`addToFront`, `addToRear`, `addAfter`).
  3. **Lista Indexada:** Acesso por índice numérico `0 .. n-1`.
  - *Porque `ListADT` não tem `add`?* Porque a assinatura e semântica de inserção diferem entre listas ordenadas e não ordenadas.
  - *Porque não usar sempre Listas em vez de Stacks/Queues?* Para proteger a coleção contra operações indevidas a meio (princípio do menor privilégio do ADT).
- **Padrão de Software `Iterator` (`hasNext()`, `next()`, `remove()`):**
  - Permite percorrer qualquer coleção de forma uniforme sem expor a sua estrutura interna.
  - **Modificação Concorrente (*Fail-Fast*):** A lista mantém um contador `modCount` incrementado em **todas** as adições e remoções; ao criar o iterador, este copia `expectedModCount = modCount`. Se durante a iteração a lista for alterada diretamente (`modCount != expectedModCount`), `next()`/`remove()` lança imediatamente **`ConcurrentModificationException`**.
  - **`Iterator.remove()` e `okToRemove`:** A flag `okToRemove` garante que `remove()` só pode ser chamado uma vez após cada `next()` (`IllegalStateException` caso contrário). Em **`DoubleLinkedList` `Iterator.remove()` é `O(1)`** (religa ponteiros locais); em **`ArrayList` é `O(n)`** (desloca elementos).

---

## Cap. 9 — Recursividade

- **Requisitos obrigatórios:** 1) **Caso Base** (paragem sem recursão); 2) **Passo Recursivo** que converge para o caso base.
- **Direta vs. Indireta:** Direta (`f → f`); Indireta (`f → g → f`).
- **Mecanismo e Riscos:** Usa a ***Call Stack*** (um *stack frame* em memória por chamada ativa). Riscos do uso excessivo: **`StackOverflowError`** (memória `O(profundidade)`), *overhead* temporal de chamadas e recálculo exponencial.
- **Casos Clássicos:**
  - **Fibonacci recursivo ingénuo (`fib(n) = fib(n-1) + fib(n-2)`):** Complexidade **`O(2ⁿ)`** porque recalcula repetidamente as mesmas subárvores (ex.: `fib(2)` várias vezes), enquanto iterativo é `O(n)` tempo e `O(1)` espaço.
  - **Torres de Hanói (`N` discos):** Move `N-1` para `Auxiliar`, move maior disco para `Destino`, move `N-1` de `Auxiliar` para `Destino`. Nº exato de movimentos = **`2ᴺ - 1` → `O(2ⁿ)`** (elegante e natural recursivamente).

---

## Cap. 10 e 11 — Pesquisas e Algoritmos de Ordenação

### 10.1. Pesquisas
- **Pesquisa Linear:** Não exige ordenação; funciona em arrays e listas ligadas. Melhor caso `O(1)`, Médio e Pior caso **`O(n)`**.
- **Pesquisa Binária:** **Exige array ordenado!** Divide o intervalo ao meio comparando com `data[(min+max)/2]`. Melhor caso `O(1)`, Médio e Pior caso **`O(log₂ n)`**. *(Em lista ligada ordenada **não** deve ser usada pois achar o meio custa `O(n)`, degradando o algoritmo para `O(n)`!).*

### 11.1. Algoritmos de Ordenação (Comparação Completa)

| Algoritmo | Melhor Caso | Caso Médio | Pior Caso | Espaço Extra | Estável? | Notas Críticas de Exame |
|---|---|---|---|---|---|---|
| **`Bubble Sort`** | `O(n)` *(só com flag)* | `O(n²)` | `O(n²)` | `O(1)` | Sim | Troca pares adjacentes; faz `O(n²)` trocas (o mais lento na prática). |
| **`Selection Sort`** | **`O(n²)`** | `O(n²)` | `O(n²)` | `O(1)` | Não | Faz sempre `O(n²)` comparações, mas **no máximo `n - 1` trocas (`O(n)`)** — bate o Bubble Sort em arrays aleatórios! |
| **`Insertion Sort`** | **`O(n)`** | `O(n²)` | `O(n²)` | `O(1)` | Sim | Insere no prefixo ordenado; excelente em **arrays pequenos ou quase ordenados**! |
| **`Merge Sort`** | **`O(n log n)`** | **`O(n log n)`** | **`O(n log n)`** | **`O(n)`** | Sim | Divisão ao meio + fusão ordenada; tempo garantido, mas **gasta memória extra `O(n)`**. |
| **`Quick Sort`** | **`O(n log n)`** | **`O(n log n)`** | **`O(n²)`** | `O(log n)` | Não | Particiona *in-place* em torno de um **pivô** (muito rápido na prática); pior caso `O(n²)` se o pivô for sempre mín/máx — mitigado com **Mediana de Três** (`min, mid, max`). |

*(Estável = preserva a ordem original relativa entre elementos com chaves iguais).*

---

## Cap. 12 — Árvores Gerais e Árvores Binárias

- **Terminologia e Fórmulas (com altura `h` = nº de arestas do maior caminho raiz-folha; árvore vazia = `-1`, 1 nó = `0`):**
  - **Nº máximo de nós de altura `h`:** **`2^(h + 1) - 1`** *(se altura contar níveis `H = h + 1`, escreve-se `2^H - 1`)*.
  - **Nº mínimo de nós de altura `h`:** **`h + 1`** (degenerada).
  - **Com `n` nós:** Altura máxima = **`n - 1`** (degenerada); Altura mínima = **`⌊log₂(n)⌋`** (completa/cheia).
- **Tipos de Árvores Binárias (Não confundir!):**
  - **Cheia:** Todos os nós internos têm 2 filhos **e** todas as folhas estão ao mesmo nível.
  - **Completa:** Cheia até ao penúltimo nível, e último nível preenchido **da esquerda para a direita sem buracos** *(toda a cheia é completa; nem toda a completa é cheia!)*.
  - **Balanceada / Equilibrada:** Altura `O(log n)` (folhas diferem no máximo 1 nível).
  - **Degenerada:** 1 filho por nó (vira lista ligada, altura `n - 1`).
- **Representações:**
  - **Ligada (`BinaryTreeNode`):** `element, left, right`. Flexível para qualquer formato de árvore.
  - **Array Computacional (`ArrayBinaryTree`, raiz em `0`):** Filho esq = **`2i + 1`**, Filho dir = **`2i + 2`**, Pai = **`(i - 1) / 2`**. Ótimo para árvores completas (`Heaps`), mas desperdiça memória exponencial (`2ⁿ - 1`) em árvores degeneradas!
- **As 4 Travessias (`O(n)`)** *(nota: `BinaryTreeADT` não tem `add` pois a regra de inserção depende do subtipo de árvore)*:
  1. **Pré-ordem (`Pre-Order`):** **`Raiz → Esquerda → Direita`** (1.º elemento é sempre a raiz!).
  2. **Em-ordem (`In-Order`):** **`Esquerda → Raiz → Direita`** (divide subárvore esquerda à esquerda da raiz e direita à direita!).
  3. **Pós-ordem (`Post-Order`):** **`Esquerda → Direita → Raiz`** (último elemento é sempre a raiz!).
  4. **Nível-ordem (`Level-Order`):** Por níveis da esquerda para a direita, implementada iterativamente com uma **`Queue`**.
  - **Reconstrução de Árvores:** Usa-se `Pré-ordem` (ou `Pós-ordem`) para identificar a **raiz**, e `Em-ordem` para separar os nós da esquerda e da direita recursivamente!

---

## Cap. 13 — Árvores Binárias de Pesquisa (BST) e Árvores AVL

### 13.1. Árvore Binária de Pesquisa (BST)
- **Propriedade invariante:** Para todo o nó `X`, todos os nós na **subárvore esquerda são `< X`** e todos os nós na **subárvore direita são `>= X`**. Uma travessia **Em-ordem** produz sempre os elementos **ordenados**!
- **Remoção em BST (`replacement` — 3 casos):**
  1. **Folha (0 filhos):** Poe-se a ligação a `null`.
  2. **1 filho:** O único filho sobe para o lugar do nó removido.
  3. **2 filhos:** Substitui-se o nó pelo seu **Sucessor *In-Order*** = **o menor elemento (mais à esquerda) da sua subárvore direita**!
- **Problema da BST simples:** Se inserirmos elementos já ordenados (`1, 2, 3, 4...`), degenera numa lista ligada e `find`/`add`/`remove` pioram de `O(log n)` para **`O(n)`**!

### 13.2. Árvores AVL (BST Auto-Balanceada — `O(log n)` Garantido!)
- **Fator de Equilíbrio (`FE`)** *(convenção dos Apontamentos)*: **`FE(nó) = altura(subárvore direita) - altura(subárvore esquerda)`**.
  - Árvore equilibrada se todos os nós tiverem **`FE ∈ {-1, 0, +1}`**. Se `|FE| == 2`, aplica-se rotação no ancestral desequilibrado mais próximo da inserção/remoção:

| Caso de Desequilíbrio | Sinais (`FE = h(dir) - h(esq)`) | Rotação a Aplicar | Como Fazer Passo a Passo |
|---|---|---|---|
| **Esquerda-Esquerda (LL)** | `FE(raiz) = -2` e `FE(esq) = -1` (ou `0`) | **Simples à Direita** | Filho esq `X` sobe; raiz `Y` desce para a dir de `X`; antigo filho dir de `X` passa para esq de `Y`. |
| **Direita-Direita (RR)** | `FE(raiz) = +2` e `FE(dir) = +1` (ou `0`) | **Simples à Esquerda** | Filho dir `X` sobe; raiz `Y` desce para a esq de `X`; antigo filho esq de `X` passa para dir de `Y`. |
| **Esquerda-Direita (LR)** *(ziguezague)* | `FE(raiz) = -2` e `FE(esq) = +1` | **Dupla Esquerda-Direita** | **1.º** Rotação Simples à **Esquerda** no filho esquerdo; **2.º** Rotação Simples à **Direita** na raiz. |
| **Direita-Esquerda (RL)** *(ziguezague)* | `FE(raiz) = +2` e `FE(dir) = -1` | **Dupla Direita-Esquerda** | **1.º** Rotação Simples à **Direita** no filho direito; **2.º** Rotação Simples à **Esquerda** na raiz. |

> **Regra mnemónica infalível:** Mesmo sinal (`-2/-1` ou `+2/+1`) → **Rotação Simples** para o lado oposto; Sinais contrários (`-2/+1` ou `+2/-1`, forma um "joelho") → **Rotação Dupla** (1.º endireita o filho, 2.º roda a raiz)!

---

## Cap. 14 — `Heaps` (`Min-Heap` / `Max-Heap`) e Filas de Prioridade ⭐ *(Destaque do Professor!)*

- **Definição de `Min-Heap` (2 Propriedades Obrigatórias):**
  1. **Completude Estrutural:** É **sempre** uma Árvore Binária Completa (altura garantida `⌊log₂ n⌋`).
  2. **Ordenação Parcial de Heap:** Todo o nó pai é **`<=` aos seus filhos** (o **menor elemento está sempre na raiz**; numa `Max-Heap`, `pai >= filhos` e o maior está na raiz). **Não existe ordem entre irmão esquerdo e direito!**
- **Operações Principais na `Min-Heap`:**
  - **`findMin()` — `O(1)`:** Devolve `tree[0]` (raiz).
  - **`addElement(x)` — `O(log n)`:** Coloca `x` na **próxima folha livre** para manter a árvore completa (`tree[count]`) e faz ***bubble-up* (`heapifyAdd`)**, trocando com o pai `(i-1)/2` enquanto `x < pai`.
  - **`removeMin()` — `O(log n)`:** Guarda a raiz `tree[0]`, move a **última folha** (`tree[count-1]`) para a raiz `tree[0]`, limpa `tree[count-1] = null`, decrementa `count--` e faz ***sink-down* (`heapifyRemove`)**, trocando repetidamente com o **menor dos seus dois filhos** enquanto for maior que ele!
- **Porquê Array (`ArrayHeap`) > Lista Ligada (`LinkedHeap`)?**
  - Por ser sempre completa, o array não tem um único buraco `null` entre `0` e `count - 1` e calcula pai/filhos em `O(1)`, enquanto a `LinkedHeap` exige `HeapNode` com **3 ponteiros (`left, right, parent`)** + referência `lastNode` e navegação extra.
- **Comparação Clássica: `Min-Heap` vs. `BST`:**
  - `Min-Heap` é sempre completa (`O(log n)` garantido) com ordem parcial, `findMin` em **`O(1)`**, mas pesquisa arbitrária é **`O(n)`** e não lista elementos ordenados diretamente (só via **`Heap Sort`** removendo `n` vezes a raiz em **`O(n log n)`**).
  - `BST` tem ordem total (`In-Order` lista ordenado em `O(n)` e pesquisa qualquer elemento em `O(log n)` se equilibrada), mas `findMin` é `O(log n)` e sem balanceamento pode degenerar para `O(n)`.
  - *Facto clássico:* **Todo o array ordenado crescente é uma `Min-Heap` válida** (`2i+1 > i`), mas **nem toda a `Min-Heap` é um array ordenado** (ex.: `[2, 9, 5]`)!
- **Fila de Prioridade (`PriorityQueue`):** Implementada como `ArrayHeap<PriorityQueueNode<T>>`, ordenando primeiro por `priority` e desempatando prioridades iguais por ordem **FIFO** através de um contador estático `order`.

---

## Cap. 15 — Grafos e Redes (`GraphADT` e `NetworkADT`)

- **Representações (`|V|` vértices, `|E|` arestas):**
  - **Matriz de Adjacências (`|V| × |V|`):** Espaço **`Θ(|V|²)`**; consultar aresta `(u, v)` em **`O(1)`**; travessia BFS/DFS em **`Θ(|V|²)`**. Ideal para **grafos densos**. (Simétrica se não direcionado; guarda pesos `double` e `∞` se pesado).
  - **Lista de Adjacências (array de `|V|` listas ligadas):** Espaço **`O(|V| + |E|)`**; consultar aresta em `O(grau(u))`; travessia BFS/DFS em **`O(|V| + |E|)`**. Ideal para **grafos esparsos** (poupando imensa memória).
- **Travessias:**
  - **BFS (Largura):** Usa uma **`Queue`** + `visited[]`. Explora por camadas de distância (`1, 2, 3...`), pelo que **garante encontrar o caminho mais curto (menor nº de arestas)** em grafos não pesados!
  - **DFS (Profundidade):** Usa uma **`Stack`** (ou recursão) + `visited[]`. Mergulha até ao fim de cada ramo antes de retroceder (*backtracking*); gasta menos memória em grafos muito largos com soluções profundas e é usada para detetar ciclos / explorar labirintos.
- **Caminho Mais Curto em Grafos Pesados — Algoritmo de Dijkstra:**
  - **Pré-condição obrigatória:** **Pesos não negativos (`w >= 0`)**! (Com pesos negativos falha porque fecha vértices gananciosamente assumindo que o custo acumulado nunca diminui).
  - **Relaxamento:** Ao fixar o vértice aberto `u` de menor `D[u]`, para cada vizinho aberto `z`: `se D[u] + peso(u, z) < D[z] então D[z] = D[u] + peso(u, z); pred[z] = u;`.
  - **Complexidade:** **`O(|V|²)`** com procura linear no array `D[]`; **`O((|V| + |E|) log |V|)`** usando Fila de Prioridade (`Min-Heap`).
  - *Cuidado:* Pesos de arestas todos distintos **não** garantem que o caminho mais curto seja único (ex.: `A→B(5)` vs. `A→C(2)→B(3)` empatam em `5`)!
- **Árvore Geradora (*Spanning Tree*) e MST:**
  - Uma **Árvore Geradora** de um grafo conexo não direcionado é um subgrafo **conexo e acíclico** que liga **todos os `|V|` vértices** usando exatamente **`|V| - 1` arestas**.
  - A **MST (*Minimum Spanning Tree* — Prim)** escolhe gananciosamente em cada passo a aresta de menor peso que liga um vértice já na árvore a um vértice ainda fora dela, até somar `|V| - 1` arestas de custo total mínimo.

---

## Cap. 16 — Hashing e Tabelas de Hash

- **Conceito e Complexidade:** A função de hash converte a chave `k` num índice `0 .. t-1`. Pesquisa, inserção e remoção custam **`O(1)` no caso médio** e **`O(n)` no pior caso** (todas as chaves colidem ou ocorre *rehashing*). **Limitação:** não mantém os dados ordenados!
- **Boas Funções de Hash:**
  - **Método da Divisão:** `h(k) = |k| mod t`, escolhendo **`t` número primo** afastado de potências de 2 (evita padrões nos bits/dígitos das chaves e garante coprimalidade no Hash Duplo).
  - **Strings (Polinomial):** `res = (res * 151 + s.charAt(i)) % t` (multiplicar pelo primo faz a ordem das letras contar, evitando colisões em anagramas como `"amor"` e `"roma"`).
- **Fator de Carga:** **`λ = n / t`** (`n` elementos / `t` células). Controla a frequência de colisões e o momento de redimensionar.
- **Resolução de Colisões — Encadeamento vs. Endereçamento Aberto:**
  1. **Encadeamento (*Separate Chaining*):** Cada posição do array guarda uma **lista ligada**. Aceita **`λ > 1`** (recomendado `λ < 10` ou `~0.75–1`), remoção simples, degradação suave, mas gasta memória extra em ponteiros de nós.
  2. **Endereçamento Aberto (*Open Addressing*):** Guarda tudo no próprio array (**`λ <= 1`**, recomendado **`λ < 0.75` ou `0.8`**, degradando abruptamente perto de `1`):
     - **Sondagem Linear (`(f(k) + i) mod t`):** Sofre de **agrupamento primário (*primary clustering*)** — blocos ocupados fundem-se e crescem.
     - **Sondagem Quadrática (`(f(k) ± i²) mod t`):** Evita agrupamento primário.
     - **Hash Duplo (`(f(k) + i · g(k)) mod t`):** Usa 2.ª função `g(k)` (obrigatoriamente **`g(k) != 0`** e **coprima com `t`**), eliminando o agrupamento primário e secundário!
     - **Remoção com *Tombstone* (*Lazy Deletion*):** Ao remover no Endereçamento Aberto **nunca se põe `null`** (quebraria pesquisas futuras de chaves que colidiram ali!), mas sim um marcador `REMOVIDO` (ignorado na pesquisa e reutilizado na inserção).
- **Redimensionamento Dinâmico (*Rehashing*):** Aloca tabela maior (~primo `2t`) e **recalcula o hash de todas as chaves ativas** (`O(n)`), pois `k mod t_novo != k mod t_antigo`.

---

## Anexo 1 — Tabela-Mestre de Complexidades `Big-O` (Pior Caso / Caso Médio)

| Estrutura de Dados | Inserir | Remover / Extrair | Pesquisar `x` | Consultar Topo / Mín |
|---|---|---|---|---|
| **`ArrayStack` / `CircularArrayQueue`** | `O(1)` amort. (`O(n)` resize) | `O(1)` | *(n/a)* | `O(1)` |
| **`LinkedStack` / `LinkedQueue`** | `O(1)` | `O(1)` | *(n/a)* | `O(1)` |
| **Lista Simplesmente Ligada (`head`+`tail`)** | Início/Fim: `O(1)` \| Ord: `O(n)` | 1.º: `O(1)` \| **Último: `O(n)`** | `O(n)` | 1.º: `O(1)` |
| **Lista Duplamente Ligada (`head`+`tail`)** | Início/Fim: `O(1)` \| Ord: `O(n)` | 1.º e **Último: `O(1)`** | `O(n)` | 1.º/Últ.: `O(1)` |
| **`ArrayOrderedList`** | `O(n)` *(deslocamentos)* | 1.º: `O(n)` \| Últ.: `O(1)` | **`O(log n)`** *(binária)* | Menor/Maior: `O(1)` |
| **BST (Não balanceada)** | Médio `O(log n)` \| **Pior `O(n)`** | Médio `O(log n)` \| **Pior `O(n)`** | Médio `O(log n)` \| **Pior `O(n)`** | Médio `O(log n)` \| Pior `O(n)` |
| **Árvore AVL (Auto-balanceada)** | **`O(log n)`** garantido | **`O(log n)`** garantido | **`O(log n)`** garantido | `O(log n)` |
| **`Min-Heap` (`ArrayHeap` / `PriorityQueue`)** | **`O(log n)`** garantido | `removeMin`: **`O(log n)`** | `O(n)` | `findMin`: **`O(1)`** |
| **Tabela de Hash** | Médio **`O(1)`** \| Pior `O(n)` | Médio **`O(1)`** \| Pior `O(n)` | Médio **`O(1)`** \| Pior `O(n)` | `O(n)` *(sem ordem!)* |

---

## Anexo 2 — Guia Rápido para o Grupo II (6 Valores: O Que Procurar num Trecho de Código Java)

Quando o exame te der um trecho de código Java na Pergunta 8, verifica imediatamente estes **7 erros clássicos**:
1. **Apontadores apagados antes de avançar (Listas / `LinkedStack` / `LinkedQueue`):** Fazer `head.setNext(null)` **antes** de `head = head.getNext()` destrói o resto da lista logo na 1.ª remoção!
2. **Esquecer `rear = null` ao esvaziar uma fila/lista (`LinkedQueue`):** Quando o último elemento sai (`count == 0` ou `front == null`), `rear` tem de passar a `null`.
3. **Ciclo de deslocamento ao contrário em Arrays (`ArrayOrderedList` / `ArrayUnorderedList`):** Para abrir espaço à direita (`add`), o `for` **tem de recuar do fim para o início** (`for (i = count; i > pos; i--) list[i] = list[i-1]`); se avançar `i++`, copia o mesmo elemento por cima de todos! E para puxar à esquerda (`remove`), vai apenas até `i < count - 1` (senão dá `ArrayIndexOutOfBoundsException` quando `count == list.length`!).
4. **Falta de limpeza `array[count] = null` ao remover:** Deixa objetos retidos para o *Garbage Collector* (*loitering*) ou cria **elementos "fantasma"** em estruturas como `ArrayHeap`!
5. **Esquecer `modCount++` em `add` ou `remove`:** Faz o `Iterator` falhar a deteção de modificações concorrentes (não lança `ConcurrentModificationException`).
6. **`ArrayHeap` (`Min-Heap`):** Decrementar `count--` **depois** de `heapifyRemove()` sem limpar `tree[count-1] = null`, ou aceder a `tree[2*node + 1]` sem testar `left < count` (`ArrayIndexOutOfBoundsException`).
7. **`CircularArrayQueue`:** Esquecer `(idx + 1) % queue.length` ou copiar `expandCapacity()` com `i = 0..length` em vez de começar em `front`!
