# Dia 2 (29 Dez) — Todos os Exercícios Reais de Exame (Recursividade, Pesquisas e Ordenações)

> **Instrução:** Resolve primeiro os exercícios da **Secção A** antes de consultares a **Secção B (Resoluções Passo a Passo)**.

---

## Secção A — Enunciados dos Exames Anteriores

### 1. `[Exames EN 14/15 Q2 (1,5v) e EN 15/16 Q3 (1v)]`
a) Que estrutura de dados é usada para realizar a recursividade? Explique sucintamente como funciona.
b) Uma estrutura de dados pode ser definida de forma recursiva? Que cuidados há a ter? Apresente um exemplo.

### 2. `[Exame EN 24/25 Q8 — 2,5 valores]`
Sobre recursividade:
a) Analise o problema das **Torres de Hanói**, explicando porque a solução recursiva é mais elegante que a iterativa.
b) Demonstre o processo recursivo para calcular `Fibonacci(5)` (onde os dois primeiros termos são `1, 1` e cada termo seguinte é a soma dos dois anteriores).
c) Quais os riscos do uso excessivo de recursividade?

### 3. `[Exame ER 23/24 Q2 — 2,5 valores]`
Escreva um **método de remoção recursivo** em Java para listas simplesmente ligadas com dados inteiros que exclua a **primeira ocorrência** de um determinado número inteiro da lista e retorne a lista resultante.
```java
class ListNode {
    private int value;     // data value
    public ListNode next;  // next element of list, or null if last
    public ListNode(int v) { value = v; }
    public int value() { return value; }
}
```

### 4. `[Exames EN 24/25 Q2b, ER 24/25 Q2b e ER 15/16 Q5]`
a) Compare a eficiência do **`Bubble Sort`** e do **`Selection Sort`**, justificando porque têm a mesma complexidade `O(n²)` mas desempenhos diferentes na prática.
b) Compare os algoritmos **`Insertion Sort`** e **`Merge Sort`** em termos de complexidade temporal e espacial.
c) Compare o algoritmo **`Merge Sort`** com o **`Quick Sort`**.

### 5. `[Exames EN 17/18 Q5 (2v) e EN 23/24 Q2 (2,5v)]`
a) **`[EN 17/18 Q5]`** Descreva uma boa maneira de o algoritmo `QuickSort` escolher o elemento pivô melhor do que escolher sempre a posição `[0]`.
b) **`[EN 23/24 Q2]`** Durante as aulas explorámos a ordenação `Quicksort`, onde a escolha do elemento partição é realizada da seguinte forma:
```java
partitionelement = data[(min + max) / 2];
```
Como podemos construir um *input* que faça com que este `Quicksort` exiba a complexidade do pior caso (`O(n²)`)?

### 6. `[Exame EN 14/15 Q4 — 1,5 valores]`
Explique o funcionamento do **`Selection Sort`**, escreva o algoritmo e faça a traçagem passo a passo para o conjunto:
`3  40  1  9  8  10  19  20  50  4  32`

### 7. `[Exames ER 11/12 Q3 (4v), EN 12/13 Q4 (4v) e EN 15/16 Q5 (2v)]`
Implemente o algoritmo **`Insertion Sort`** em Java e realize a traçagem passo a passo da ordenação para:
a) `15  70  7  9  1  35  33  49  5  14` *(ER 11/12)*
b) `47  3  2  1  100  35  73  89  50  1  4` *(EN 12/13)*

### 8. `[Exame EN 11/12 Q4 — 4,0 valores]`
Dada a lista desordenada de números:
`47  3  2  1  100  35  73  89  50  1  4`
Implemente/descreva o algoritmo **`Merge Sort`** e realize a traçagem da ordenação da lista passo a passo.

### 9. `[Exame EN 15/16 Q4 — 2,0 valores]`
Considere o problema de reordenar um array de inteiros de modo que os números ímpares fiquem em posições ímpares e os números pares em posições pares (agrupando eventuais excedentes no final). Escreva um algoritmo em Java *in-place* para resolver este problema.

---

## Secção B — Resoluções Passo a Passo

### Resolução 1 (`EN 14/15 Q2` e `EN 15/16 Q3`)
- **a)** É usada uma **Pilha (`Stack` — a *Call Stack* / Pilha de Execução)**. Cada chamada recursiva empilha (`push`) um registo de ativação com parâmetros, variáveis locais e endereço de retorno; quando o caso base termina, os registos são desempilhados (`pop`) pela ordem LIFO inversa.
- **b)** **Sim.** Exemplo: uma **Árvore Binária** é vazia (`null`) ou um nó raiz ligado a duas Árvores Binárias (`left` e `right`); uma **Lista Ligada** é `null` ou um `LinearNode` cujo `next` aponta para uma Lista Ligada. *Cuidados:* garantir uma condição terminal (`null`) e evitar referências circulares involuntárias que causariam ciclos infinitos e `StackOverflowError`.

### Resolução 2 (`EN 24/25 Q8`)
- **a)** O problema das Torres de Hanói tem estrutura naturalmente recursiva (mover `n` discos reduz-se a mover `n-1` para o pino auxiliar, mover o maior para o destino e mover `n-1` para o destino). Em código recursivo resolve-se em 5 linhas claras usando implicitamente a *Call Stack*, enquanto uma solução iterativa exige gerir manualmente pilhas explícitas ou regras modulares complexas.
- **b) Processo recursivo de `Fibonacci(5)`** (`Fib(1) = 1, Fib(2) = 1`):
  - `Fib(5) = Fib(4) + Fib(3)`
  - `Fib(4) = Fib(3) + Fib(2)`
  - `Fib(3) = Fib(2) + Fib(1) = 1 + 1 = 2`
  - Logo `Fib(4) = 2 + 1 = 3`, e `Fib(5) = 3 + 2 = 5` *(notando-se que `Fib(3)` foi calculado 2 vezes e `Fib(2)` 3 vezes!)*.
- **c) Riscos:** Esgotamento da memória da pilha de execução (**`StackOverflowError`**), sobrecarga temporal de chamadas de função e redundância/recálculo exponencial de subproblemas (`O(2ⁿ)` como em Fibonacci).

### Resolução 3 (`ER 23/24 Q2` — Remoção Recursiva em `ListNode`)
```java
public static ListNode removeFirstOccurrence(ListNode head, int target) {
    // Caso base 1: lista vazia ou chegou ao fim sem encontrar
    if (head == null) {
        return null;
    }
    // Caso base 2: encontrou a primeira ocorrência -> exclui este nó devolvendo head.next!
    if (head.value() == target) {
        return head.next;
    }
    // Passo recursivo: mantém head e atualiza head.next com a remoção no resto da lista
    head.next = removeFirstOccurrence(head.next, target);
    return head;
}
```

### Resolução 4 (`EN 24/25 Q2b`, `ER 24/25 Q2b`, `ER 15/16 Q5`)
- **a) `Bubble Sort` vs. `Selection Sort`:** Ambos fazem `n(n-1)/2 = O(n²)` comparações, mas o `Bubble Sort` faz trocas adjacentes constantes (**`O(n²)` trocas** no caso médio), enquanto o `Selection Sort` apenas guarda o índice do menor elemento em cada varredura e executa **no máximo `1` troca por passagem (`n - 1 = O(n)` trocas)**. Como escritas/trocas em memória são mais custosas que comparações, o `Selection Sort` é mais rápido na prática em arrays desordenados.
- **b) `Insertion Sort` vs. `Merge Sort`:** `Insertion Sort` é `O(n)` no melhor caso (quase ordenado) mas **`O(n²)` no caso médio/pior caso**, gastando **`O(1)` espaço extra** (bom para listas pequenas); `Merge Sort` garante **`O(n log n)` em todos os casos** (ótimo para listas grandes), mas exige **`O(n)` de memória auxiliar extra**.
- **c) `Merge Sort` vs. `Quick Sort`:** Ambos são algoritmos recursivos de Divisão e Conquista com caso médio **`O(n log n)`**. `Merge Sort` garante `O(n log n)` mesmo no pior caso e é **estável**, mas gasta **`O(n)` espaço extra**. `Quick Sort` ordena ***in-place*** (`O(log n)` espaço na *Call Stack*, sendo normalmente mais rápido na prática por menores constantes), não é estável, e tem **pior caso `O(n²)`** se os pivôs forem mal escolhidos.

### Resolução 5 (`EN 17/18 Q5` e `EN 23/24 Q2`)
- **a) Melhor escolha de pivô que `[0]`:** Usar a técnica da **Mediana de Três (*Median-of-Three*)** — comparar o primeiro (`data[min]`), o central (`data[(min+max)/2]`) e o último (`data[max]`) elementos e escolher a **mediana** dos três como pivô (ou escolher um índice aleatório), evitando partições degeneradas em arrays já ordenados ou inversos.
- **b) Como construir um input de pior caso `O(n²)` quando `partitionelement = data[(min + max) / 2]` (`EN 23/24 Q2`):**
  - O `Quicksort` exibe o pior caso `O(n²)` sempre que o elemento escolhido como pivô em cada passo é sistematicamente o **menor (ou o maior) elemento** do subarray atual, produzindo partições desequilibradas de tamanho `0` e `n - 1` (`T(n) = T(n-1) + O(n) = O(n²)`).
  - Como o algoritmo das aulas escolhe `data[(min + max) / 2]` e logo a seguir o troca com `data[min]` para particionar `min+1 .. max`, construímos o input colocando o **menor elemento (`1`) exatamente no índice central `(0 + n - 1) / 2`**, e trabalhando de trás para a frente colocamos em cada subarray resultante `min+1 .. max` o próximo menor elemento (`2, 3, ...`) sempre na posição central `(min_atual + max_atual) / 2`!
  - *Exemplo concreto para `n = 5` (índices `0..4`):* `[3, 5, 1, 4, 2]`:
    1. Em `0..4`, `mid = 2` → escolhe pivô **`1`** (o mínimo! Troca `1` com `3` → `[1, 5, 3, 4, 2]`, partição dá `[]` e `[5, 3, 4, 2]` — tamanho `0` e `4`!);
    2. Em `1..4` (`[5, 3, 4, 2]` — ou ajustando `[4, 5, 1, 2, 3]` onde após trocar `1` e `4` fica `[1, 5, 4, 2, 3]` e em `1..4` `mid = (1+4)/2 = 2` tem `4`, ou com máximos: `[3, 1, 5, 2, 4]` → `mid=2` escolhe o **máximo `5`**, partição `0` e `n-1` em todos os níveis!). Assim, em **todas as `n` chamadas recursivas** o centro contém um extremo (mínimo ou máximo), forçando `n` níveis de recursão e complexidade **`O(n²)`**!

### Resolução 6 (`EN 14/15 Q4` — `Selection Sort`)
Em cada passo `i = 0 .. n-2`, encontra o índice `min` do menor elemento em `i .. n-1` e troca `arr[i]` com `arr[min]`:
- Inicial: `{3, 40, 1, 9, 8, 10, 19, 20, 50, 4, 32}`
- `i=0` (troca `3` com `1`): `{1, 40, 3, 9, 8, 10, 19, 20, 50, 4, 32}`
- `i=1` (troca `40` com `3`): `{1, 3, 40, 9, 8, 10, 19, 20, 50, 4, 32}`
- `i=2` (troca `40` com `4`): `{1, 3, 4, 9, 8, 10, 19, 20, 50, 40, 32}`
- `i=3` (troca `9` com `8`): `{1, 3, 4, 8, 9, 10, 19, 20, 50, 40, 32}`
- `i=4..7` (`9, 10, 19, 20` já são os mínimos das suas posições): mantém igual
- `i=8` (troca `50` com `32`): **`{1, 3, 4, 8, 9, 10, 19, 20, 32, 40, 50}`** (`i=9` já tem `40 <= 50`).

### Resolução 7 (`ER 11/12 Q3` e `EN 12/13 Q4` — `Insertion Sort`)
```java
public static void insertionSort(int[] arr) {
    for (int i = 1; i < arr.length; i++) {
        int key = arr[i];
        int j = i - 1;
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;
    }
}
```
- **a) Traçagem `{15, 70, 7, 9, 1, 35, 33, 49, 5, 14}`:**
  - `i=1 (70)`: `{15, 70, 7, 9, 1, 35, 33, 49, 5, 14}`
  - `i=2 (7)`: `{7, 15, 70, 9, 1, 35, 33, 49, 5, 14}`
  - `i=3 (9)`: `{7, 9, 15, 70, 1, 35, 33, 49, 5, 14}`
  - `i=4 (1)`: `{1, 7, 9, 15, 70, 35, 33, 49, 5, 14}`
  - `i=5 (35)`: `{1, 7, 9, 15, 35, 70, 33, 49, 5, 14}`
  - `i=6 (33)`: `{1, 7, 9, 15, 33, 35, 70, 49, 5, 14}`
  - `i=7 (49)`: `{1, 7, 9, 15, 33, 35, 49, 70, 5, 14}`
  - `i=8 (5)`: `{1, 5, 7, 9, 15, 33, 35, 49, 70, 14}`
  - `i=9 (14)`: **`{1, 5, 7, 9, 14, 15, 33, 35, 49, 70}`**.
- **b) Traçagem `{47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4}`:**
  - `i=1 (3)`: `{3, 47, 2, 1, 100, 35, 73, 89, 50, 1, 4}`
  - `i=2 (2)`: `{2, 3, 47, 1, 100, 35, 73, 89, 50, 1, 4}`
  - `i=3 (1)`: `{1, 2, 3, 47, 100, 35, 73, 89, 50, 1, 4}`
  - `i=4 (100)`: mantém | `i=5 (35)`: `{1, 2, 3, 35, 47, 100, 73, 89, 50, 1, 4}`
  - `i=6 (73)`: `{1, 2, 3, 35, 47, 73, 100, 89, 50, 1, 4}`
  - `i=7 (89)`: `{1, 2, 3, 35, 47, 73, 89, 100, 50, 1, 4}`
  - `i=8 (50)`: `{1, 2, 3, 35, 47, 50, 73, 89, 100, 1, 4}`
  - `i=9 (1)`: `{1, 1, 2, 3, 35, 47, 50, 73, 89, 100, 4}`
  - `i=10 (4)`: **`{1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100}`**.

### Resolução 8 (`EN 11/12 Q4` — `Merge Sort`)
Divide recursivamente ao meio até listas unitárias e funde ordenadamente:
- `[47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4]` → Esquerda `[47, 3, 2, 1, 100, 35]` | Direita `[73, 89, 50, 1, 4]`
- **Esquerda:** `[47, 3, 2]` → (`[47, 3] → [3, 47]` + `[2]`) → `[2, 3, 47]`; e `[1, 100, 35]` → (`[1, 100]` + `[35]`) → `[1, 35, 100]`. Fusão esquerda: **`[1, 2, 3, 35, 47, 100]`**.
- **Direita:** `[73, 89, 50]` → (`[73, 89]` + `[50]`) → `[50, 73, 89]`; e `[1, 4]` → `[1, 4]`. Fusão direita: **`[1, 4, 50, 73, 89]`**.
- **Fusão final:** **`[1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100]`**.

### Resolução 9 (`EN 15/16 Q4`)
```java
public static void reordenarParImpar(int[] arr) {
    int par = 0, impar = 1, n = arr.length;
    while (par < n && impar < n) {
        while (par < n && arr[par] % 2 == 0) par += 2;
        while (impar < n && arr[impar] % 2 != 0) impar += 2;
        if (par < n && impar < n) {
            int tmp = arr[par];
            arr[par] = arr[impar];
            arr[impar] = tmp;
        }
    }
}
```
