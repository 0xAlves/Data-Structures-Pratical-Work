# Dia 6 (26 dez) — Tema 8: Pesquisas e Algoritmos de Ordenação

**Fontes do material:** `Apontamentos_ED_CAP10_11.pdf` (Cap. 10 e 11) | `2024.ED.Aula08.pdf` | `ED.FP08.pdf` | Exames `EN 11/12` Q4, `ER 11/12` Q3, `EN 14/15` Q4, `EN 15/16` Q4–Q5, `ER 15/16` Q5, `EN 17/18` Q5

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Pesquisa Linear vs. Pesquisa Binária — Cap. 10 / FP08 Parte II Ex. 1]**
a) Compare a **Pesquisa Linear** e a **Pesquisa Binária** quanto a pré-condições e complexidade temporal no melhor caso, caso médio e pior caso.
b) Explique detalhadamente porque é que devemos usar um **Array ordenado** e **não** uma **Lista Ligada ordenada** para executar Pesquisa Binária. O que aconteceria à complexidade da Pesquisa Binária numa lista ligada?

**Q2. [Comparação dos Algoritmos Quadráticos `O(n²)` — Cap. 11.2–11.4 / `Resumo_Nei.md` Corrigido]**
a) Compare **`Bubble Sort`**, **`Selection Sort`** e **`Insertion Sort`** indicando a complexidade temporal de cada um no **melhor caso**, **caso médio** e **pior caso**, complexidade espacial e estabilidade. *(Atenção: corrija o erro do `Resumo_Nei` que dizia que o `Insertion Sort` é sempre `O(n)`!).*
b) Apesar de `Bubble Sort` e `Selection Sort` serem ambos `O(n²)` no caso médio e pior caso, porque é que o `Selection Sort` é geralmente **mais rápido na prática** em arrays desordenados? E em que situação específica o `Bubble Sort` (com flag booleana) ou o `Insertion Sort` batem o `Selection Sort`?

**Q3. [Perguntas Reais de Exame — `ER 15/16` Q5 e `EN 17/18` Q5: `Merge Sort` vs. `Quick Sort`]**
a) **[`ER 15/16` Q5]** Compare os algoritmos **`Merge Sort`** e **`Quick Sort`** em termos de estratégia (Divisão e Conquista), complexidade temporal (melhor, médio e pior caso), **complexidade espacial** e **estabilidade**.
b) **[`EN 17/18` Q5]** Em que situação o `Quick Sort` degrada para a complexidade do **pior caso `O(n²)`**? Porque é que escolher `data[0]` como pivô é perigoso em dados reais, como funciona a técnica da **Mediana de Três** (*Median-of-Three*), e será que escolher o elemento central `data[(min + max)/2]` impede totalmente a existência de um input de pior caso `O(n²)`?

**Q4. [Traçagens Reais de Exames — `EN 14/15` Q4, `ER 11/12` Q3 e `EN 11/12` Q4]**
a) **[`EN 14/15` Q4]** Realize a traçagem passo a passo (estado do array no fim de cada passagem externa) do **`Selection Sort`** para: `{3, 40, 1, 9, 8, 10, 19, 20, 50, 4, 32}`.
b) **[`ER 11/12` Q3]** Realize a traçagem passo a passo do **`Insertion Sort`** para: `{15, 70, 7, 9, 1, 35, 33, 49, 5, 14}`.
c) **[`EN 11/12` Q4]** Realize a traçagem das divisões e fusões (*merges*) do **`Merge Sort`** para: `{47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4}`.

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Implementação Genérica de `binarySearch` e `insertionSort` — Cap. 10.4 e 11.4 / Aula 08]**
a) Escreva em Java o método genérico recursivo `public static <T extends Comparable<? super T>> boolean binarySearch(T[] data, int min, int max, T target)`.
b) Escreva em Java o método genérico `public static <T extends Comparable<? super T>> void insertionSort(T[] data)`.

**Q6. [Pergunta Real de Exame — `EN 15/16` Q4]**
Escreva um método eficiente em Java `public static void reordenarParImpar(int[] arr)` (*in-place*, `O(n)` tempo e `O(1)` espaço extra) que reordene um array de inteiros de modo que os **números pares fiquem em índices pares** (`0, 2, 4...`) e os **números ímpares em índices ímpares** (`1, 3, 5...`). Se houver excesso de números pares (ou de ímpares), os excedentes devem ficar agrupados nas posições finais do array.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)**
  - **Pesquisa Linear:** **Não exige** ordenação prévia. Percorre sequencialmente elemento a elemento.
    - *Melhor caso:* **`O(1)`** (1.ª posição); *Caso médio:* **`O(n)`** (`~n/2` comparações); *Pior caso:* **`O(n)`** (`n` comparações, último ou ausente).
  - **Pesquisa Binária:** **Exige pré-condição obrigatória de dados ordenados** e acesso direto ao elemento central. Compara `target` com `data[mid]` e descarta metade do espaço de procura em cada passo.
    - *Melhor caso:* **`O(1)`** (`target` exatamente no meio na 1.ª comparação); *Caso médio e Pior caso:* **`O(log₂ n)`** (ex.: para `n = 1.000.000`, faz no máximo ~20 comparações em vez de 1.000.000!).
- **b)** A Pesquisa Binária só atinge `O(log n)` porque num **Array** aceder a `data[(min + max) / 2]` custa **`O(1)`**. Numa **Lista Ligada** (mesmo ordenada e duplamente ligada!), não há acesso indexado direto: encontrar o nó do meio exige percorrer ponteiros durante `n/2` passos na 1.ª divisão + `n/4` na 2.ª + `n/8` na 3.ª... cuja soma geométrica é `n/2 + n/4 + ... + 1 = n - 1` → degradando a Pesquisa Binária para **`O(n)`** (sem qualquer ganho assintótico face à pesquisa linear e com código mais complexo! Para pesquisar em `O(log n)` numa estrutura dinâmica ligada devemos usar uma **Árvore Binária de Pesquisa equilibrada / AVL**).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a) Tabela Resumo dos Algoritmos Quadráticos:**

| Algoritmo | Melhor Caso | Caso Médio | Pior Caso | Espaço Auxiliar | Estável? |
|---|---|---|---|---|---|
| **`Bubble Sort`** *(com flag de trocas)* | **`O(n)`** *(sem flag é `O(n²)`)* | **`O(n²)`** | **`O(n²)`** | `O(1)` (*in-place*) | Sim |
| **`Selection Sort`** | **`O(n²)`** | **`O(n²)`** | **`O(n²)`** | `O(1)` (*in-place*) | Não *(na versão clássica por troca direta)* |
| **`Insertion Sort`** | **`O(n)`** *(array já ordenado)* | **`O(n²)`** | **`O(n²)`** *(ordem inversa)* | `O(1)` (*in-place*) | Sim |

- **b)**
  - **`Selection Sort` vs. `Bubble Sort` em dados desordenados:** Ambos fazem `n(n-1)/2 = O(n²)` comparações, mas o `Bubble Sort` executa uma **troca (`3` atribuições)** sempre que dois vizinhos estão fora de ordem (`O(n²)` trocas em média), enquanto o `Selection Sort` apenas guarda o índice do mínimo durante a varredura e faz **no máximo `1` troca por passagem (`n - 1 = O(n)` trocas no total)**. Como escrever/trocar em memória é mais caro que comparar, o `Selection Sort` é mais rápido na prática em arrays aleatórios.
  - **Quando `Insertion Sort` / `Bubble Sort` otimizado vencem:** Quando o array **já está ordenado ou quase ordenado**, o `Selection Sort` continua cego e faz todas as `n(n-1)/2` comparações (`O(n²)`), enquanto o **`Insertion Sort`** (e o `Bubble Sort` com flag `swapped`) detetam que os elementos já estão no sítio em apenas `n - 1` comparações (**`O(n)`**)! De facto, o `Insertion Sort` é o mais eficiente dos três algoritmos quadráticos na generalidade dos casos práticos.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a) `Merge Sort` vs. `Quick Sort`:**
  - **Estratégia:** No `Merge Sort`, a divisão é trivial (corta exatamente ao meio) e o trabalho pesado está na **combinação (`merge`)** das metades ordenadas; no `Quick Sort`, o trabalho pesado está na **divisão (`partition`)** dos elementos menores e maiores em torno de um **pivô**, ficando a combinação trivial.
  - **Complexidade Temporal:** `Merge Sort` garante **`O(n log n)` em todos os casos** (melhor, médio e pior); `Quick Sort` tem **`O(n log n)` no melhor caso e caso médio** (sendo geralmente mais rápido na prática devido a constantes menores e excelente uso de cache), mas **`O(n²)` no pior caso**.
  - **Complexidade Espacial:** `Merge Sort` exige **`O(n)` de memória auxiliar extra** (array temporário para o *merge*); `Quick Sort` particiona ***in-place*** no próprio array, gastando apenas **`O(log n)`** na pilha de recursão (`O(n)` no pior caso se não otimizado).
  - **Estabilidade:** `Merge Sort` é **estável** (mantém a ordem relativa de elementos iguais); `Quick Sort` **não é estável**.
- **b) Pior caso do `Quick Sort` e escolha de pivô:**
  - O pior caso **`O(n²)`** ocorre quando o pivô escolhido em cada passo é sistematicamente o **menor ou o maior** elemento do subarray, gerando partições totalmente desequilibradas de tamanhos `0` e `n - 1` (`T(n) = T(n-1) + O(n) = O(n²)`).
  - Escolher `data[0]` (ou `data[max]`) como pivô é mau porque arrays **já ordenados ou ordenados inversamente** (muito comuns na vida real!) caem diretamente nesse pior caso `O(n²)`.
  - **Mediana de Três (*Median-of-Three*):** Compara o primeiro (`min`), o central (`mid`) e o último (`max`) elementos e escolhe a **mediana** dos três como pivô, evitando o pior caso em listas ordenadas ou inversas.
  - **E se o pivô for `data[(min + max)/2]`?** Evita o pior caso num array já ordenado, mas **NÃO elimina o pior caso `O(n²)`**: basta construir um input onde os menores (ou maiores) elementos sucessivos ocupem sempre a posição central `(min + max)/2` após cada troca inicial da partição (por ex., colocando o mínimo no meio, e simulando ao contrário as trocas para que em cada subchamada o novo mínimo volte a estar no índice central), forçando novamente partições `0` e `n - 1`!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a) Traçagem `Selection Sort` — `{3, 40, 1, 9, 8, 10, 19, 20, 50, 4, 32}`** *(em cada passo `i`, encontra o mínimo de `i..10` e troca com `arr[i]`)*:
  - Inicial: `{3, 40, 1, 9, 8, 10, 19, 20, 50, 4, 32}`
  - `i=0` (mín=`1` em pos 2, troca com `3`): `{1, 40, 3, 9, 8, 10, 19, 20, 50, 4, 32}`
  - `i=1` (mín=`3` em pos 2, troca com `40`): `{1, 3, 40, 9, 8, 10, 19, 20, 50, 4, 32}`
  - `i=2` (mín=`4` em pos 9, troca com `40`): `{1, 3, 4, 9, 8, 10, 19, 20, 50, 40, 32}` *(Nota: no `Resumo_Nei` esqueceram-se do `4` até ao fim — erro grave lá! O `4` é menor que `8`!)*
  - `i=3` (mín=`8` em pos 4, troca com `9`): `{1, 3, 4, 8, 9, 10, 19, 20, 50, 40, 32}`
  - `i=4` (mín=`9` já em pos 4): `{1, 3, 4, 8, 9, 10, 19, 20, 50, 40, 32}`
  - `i=5` (mín=`10` já em pos 5): `{1, 3, 4, 8, 9, 10, 19, 20, 50, 40, 32}`
  - `i=6` (mín=`19` já em pos 6): `{1, 3, 4, 8, 9, 10, 19, 20, 50, 40, 32}`
  - `i=7` (mín=`20` já em pos 7): `{1, 3, 4, 8, 9, 10, 19, 20, 50, 40, 32}`
  - `i=8` (mín=`32` em pos 10, troca com `50`): `{1, 3, 4, 8, 9, 10, 19, 20, 32, 40, 50}`
  - `i=9` (mín=`40` já em pos 9): **`{1, 3, 4, 8, 9, 10, 19, 20, 32, 40, 50}`**.

- **b) Traçagem `Insertion Sort` — `{15, 70, 7, 9, 1, 35, 33, 49, 5, 14}`** *(insere `arr[i]` no prefixo ordenado `0..i-1`)*:
  - Inicial: `{15, 70, 7, 9, 1, 35, 33, 49, 5, 14}`
  - `i=1` (`70`): `{15, 70, 7, 9, 1, 35, 33, 49, 5, 14}`
  - `i=2` (`7`): `{7, 15, 70, 9, 1, 35, 33, 49, 5, 14}`
  - `i=3` (`9`): `{7, 9, 15, 70, 1, 35, 33, 49, 5, 14}`
  - `i=4` (`1`): `{1, 7, 9, 15, 70, 35, 33, 49, 5, 14}`
  - `i=5` (`35`): `{1, 7, 9, 15, 35, 70, 33, 49, 5, 14}`
  - `i=6` (`33`): `{1, 7, 9, 15, 33, 35, 70, 49, 5, 14}`
  - `i=7` (`49`): `{1, 7, 9, 15, 33, 35, 49, 70, 5, 14}`
  - `i=8` (`5`): `{1, 5, 7, 9, 15, 33, 35, 49, 70, 14}`
  - `i=9` (`14`): **`{1, 5, 7, 9, 14, 15, 33, 35, 49, 70}`**.

- **c) Traçagem `Merge Sort` — `{47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4}`** (`mid = (min+max)/2`, índices `0..10`, `mid = 5`):
  - **Divisão Esquerda (`0..5`):** `[47, 3, 2, 1, 100, 35]` → divide em `[47, 3, 2]` e `[1, 100, 35]`
    - `[47, 3, 2]` → `[47, 3]` (`[47]` + `[3]` → merge `[3, 47]`) e `[2]` → merge **`[2, 3, 47]`**
    - `[1, 100, 35]` → `[1, 100]` (`[1]` + `[100]` → merge `[1, 100]`) e `[35]` → merge **`[1, 35, 100]`**
    - Merge das duas metades esquerdas: **`[1, 2, 3, 35, 47, 100]`**
  - **Divisão Direita (`6..10`):** `[73, 89, 50, 1, 4]` → divide em `[73, 89, 50]` e `[1, 4]`
    - `[73, 89, 50]` → `[73, 89]` (merge `[73, 89]`) e `[50]` → merge **`[50, 73, 89]`**
    - `[1, 4]` → `[1]` + `[4]` → merge **`[1, 4]`**
    - Merge das duas metades direitas: **`[1, 4, 50, 73, 89]`**
  - **Merge Final:** `merge([1, 2, 3, 35, 47, 100], [1, 4, 50, 73, 89])` → **`[1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100]`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

```java
// a) Pesquisa Binária Genérica Recursiva (Aula 08 / Cap. 10.4)
public static <T extends Comparable<? super T>> boolean binarySearch(
        T[] data, int min, int max, T target) {

    if (min > max) {
        return false; // Caso base: intervalo vazio
    }

    int midpoint = (min + max) / 2;
    int cmp = data[midpoint].compareTo(target);

    if (cmp == 0) {
        return true;
    } else if (cmp > 0) {
        return binarySearch(data, min, midpoint - 1, target); // procura à esquerda
    } else {
        return binarySearch(data, midpoint + 1, max, target); // procura à direita
    }
}

// b) Insertion Sort Genérico (Aula 08 / Cap. 11.4)
public static <T extends Comparable<? super T>> void insertionSort(T[] data) {
    for (int index = 1; index < data.length; index++) {
        T key = data[index];
        int position = index;

        // Desloca elementos maiores para a direita
        while (position > 0 && data[position - 1].compareTo(key) > 0) {
            data[position] = data[position - 1];
            position--;
        }

        data[position] = key;
    }
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

*Nota importante:* Se houver mais pares do que ímpares (ex.: `[2, 4, 6, 8]`), um algoritmo simples de dois ponteiros `par=0, impar=1` pára quando `impar >= n`, mas os pares excedentes já ficam naturalmente nas posições finais; porém, se um ímpar estivesse preso numa posição par lá à frente depois de esgotados os pares (ex.: `[1, 3, 5, 2]`), precisamos garantir que fazemos primeiro todos os emparelhamentos possíveis e agrupamos os restantes no fim!

```java
public static void reordenarParImpar(int[] arr) {
    int idxPar = 0;   // percorre índices pares: 0, 2, 4...
    int idxImpar = 1; // percorre índices ímpares: 1, 3, 5...
    int n = arr.length;

    while (idxPar < n && idxImpar < n) {
        // Avança idxPar enquanto já tiver número par
        while (idxPar < n && arr[idxPar] % 2 == 0) {
            idxPar += 2;
        }
        // Avança idxImpar enquanto já tiver número ímpar
        while (idxImpar < n && arr[idxImpar] % 2 != 0) {
            idxImpar += 2;
        }
        // Se ambos encontraram elementos fora de sítio, troca-os!
        if (idxPar < n && idxImpar < n) {
            int temp = arr[idxPar];
            arr[idxPar] = arr[idxImpar];
            arr[idxImpar] = temp;
            idxPar += 2;
            idxImpar += 2;
        }
    }
    // Se sobrarem elementos apenas da paridade maioritária (ex. idxImpar esgotou mas ainda há pares mais à frente
    // trocados com ímpares em posições pares, ou vice-versa), quando um dos ponteiros chega ao fim significa que
    // TODAS as posições da paridade minoritária ou já estão certas ou não existem mais elementos dessa paridade:
    // compactamos os elementos da paridade minoritária nas primeiras 2*k posições alternadas e o excedente fica no fim:
    if (idxPar < n) {
        // Não há mais ímpares nas posições pares? Não: idxImpar >= n significa que TODAS as posições ímpares têm ímpares!
        // Mas pode haver um par lá ao fundo numa posição par > idxPar enquanto idxPar tem um ímpar excedente:
        int buscaPar = n - 1;
        while (idxPar < buscaPar) {
            while (idxPar < buscaPar && arr[idxPar] % 2 == 0) idxPar += 2;
            while (idxPar < buscaPar && arr[buscaPar] % 2 != 0) buscaPar--;
            if (idxPar < buscaPar) {
                int tmp = arr[idxPar];
                arr[idxPar] = arr[buscaPar];
                arr[buscaPar] = tmp;
            }
        }
    } else if (idxImpar < n) {
        int buscaImpar = n - 1;
        while (idxImpar < buscaImpar) {
            while (idxImpar < buscaImpar && arr[idxImpar] % 2 != 0) idxImpar += 2;
            while (idxImpar < buscaImpar && arr[buscaImpar] % 2 == 0) buscaImpar--;
            if (idxImpar < buscaImpar) {
                int tmp = arr[idxImpar];
                arr[idxImpar] = arr[buscaImpar];
                arr[buscaImpar] = tmp;
            }
        }
    }
}
```
</details>
