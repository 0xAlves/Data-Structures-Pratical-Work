# Dia 9 (29 dez) — Tema 12 (Parte 1): Grafos — Representações e Travessias (BFS e DFS)

**Fontes do material:** `Apontamentos_ED_CAP15.pdf` (Cap. 15.1–15.4) | `2024.ED.Aula12.pdf`, `2026.ED.Aula12_Capitulo_Gafos.pdf` | `ED.FP12.pdf` (Parte I Ex. 1–2) | `GraphADT.java`, `GraphAdjMatrix.java` | Exames `EN 11/12` Q3, `ER 11/12` Q2, `EE 13/14` Q9/Q10, `EN 14/15` Q5, `EN 17/18` Q9

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Terminologia e Matriz de Adjacências vs. Lista de Adjacências — Cap. 15.2–15.3 / `2026.ED.Aula12_Capitulo_Gafos`]**
a) Distinga **grafo não direcionado** de **grafo direcionado (dígrafo)**, **grafo simples** de **grafo pesado (`Network`)**, e defina **grafo conexo**, **grau de entrada (*in-degree*) / grau de saída (*out-degree*)** e **número de arestas de um grafo completo** com `|V| = n` vértices.
b) Compare rigorosamente as representações em **Matriz de Adjacências** e em **Lista de Adjacências** quanto a:
   - Complexidade espacial (`Θ`);
   - Tempo para verificar se existe a aresta `(u, v)`;
   - Tempo de uma travessia completa BFS ou DFS;
   - Em que tipo de grafos (esparsos vs. densos) cada uma é preferível.

**Q2. [Perguntas Reais Repetidas de Exame — `EN 11/12` Q3, `ER 11/12` Q2 e `EN 17/18` Q9: BFS vs. DFS]**
a) Compare a **Travessia em Largura (`BFS`)** e a **Travessia em Profundidade (`DFS`)**, indicando que estrutura de dados auxiliar utiliza cada uma e a diferença na estratégia de exploração.
b) **[`EN 11/12` Q3]** Se tivesse de encontrar o **caminho mais curto (menor número de arestas/conexões)** num grafo não pesado, qual das duas travessias (`BFS` ou `DFS`) aplicaria? Porquê?
c) **[`ER 11/12` Q2 / `EN 17/18` Q9]** Que vantagens pode ter usar uma travessia `DFS` em vez de `BFS` (por exemplo, em consumo de memória em grafos com grande fator de ramificação, exploração de um labirinto profundo ou deteção de ciclos)?

**Q3. [Conversão entre Lista de Adjacências, Matriz de Adjacências e Grafo — Estilo Exame `EN 14/15` Q5–Q6]**
Considere a seguinte **Lista de Adjacências** de um **grafo direcionado** com vértices `{A, B, C, D, E}`:
- `A -> B, D`
- `B -> C, E`
- `C -> A, D`
- `D -> E`
- `E -> (vazio)`
a) Desenhe (ou descreva todas as arestas orientadas) o grafo correspondente e indique o *in-degree* e *out-degree* de cada vértice.
b) Construa a **Matriz de Adjacências** `5 × 5` correspondente.
c) O que mudaria na Matriz de Adjacências se o grafo fosse **não direcionado** e **pesado**?

**Q4. [Traçagem Passo a Passo de BFS e DFS com Desempate Alfabético — Estilo Exames `EE 13/14` e Recentes]**
Considere um **grafo não direcionado** com vértices `{A, B, C, D, E, F, G}` e arestas:
`{A-B, A-C, A-E, B-D, B-F, C-F, D-G, E-F, F-G}`.
Partindo do vértice **`A`** e desempatando sempre a favor do **menor vértice por ordem alfabética**:
a) Apresente a sequência exata de visita da **Travessia em Largura (`BFS`)** (mostrando a evolução da `Queue`).
b) Apresente a sequência exata de visita da **Travessia em Profundidade (`DFS`)** (mostrando o percurso recursivo / `Stack`).

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Implementação de `iteratorBFS` e Teste `isConnected` sobre Matriz de Adjacências — `Aula 12` / `GraphAdjMatrix.java`]**
Considere uma classe `Graph<T>` com `int numVertices`, `T[] vertices` e `boolean[][] adjMatrix`.
a) Escreva em Java o método `public Iterator<T> iteratorBFS(int startIndex)` usando `LinkedQueue<Integer>`, `ArrayUnorderedList<T>` e `boolean[] visited`.
b) Como pode usar `iteratorBFS` para implementar o método `public boolean isConnected()` num grafo não direcionado ( e o que mudaria num grafo direcionado)?

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a) Terminologia:**
  - **Não direcionado vs. Direcionado (dígrafo):** Num grafo não direcionado as arestas `{u, v}` são simétricas/bidirecionais; num dígrafo as arestas `(u, v)` têm sentido único de `u` para `v` (relação assimétrica).
  - **Simples vs. Pesado (`Network`):** Grafo simples não tem arestas paralelas múltiplas nem laços próprios (*self-loops*, conforme Gray Cap. 13); grafo pesado associa um custo/peso numérico (`double`) a cada aresta.
  - **Conexo:** Existe pelo menos um caminho entre qualquer par de vértices do grafo.
  - **Graus (em dígrafos):** *In-degree* de `v` = nº de arestas que entram em `v`; *Out-degree* de `v` = nº de arestas que saem de `v`.
  - **Nº de arestas num grafo completo de `n` vértices:** **`n(n - 1) / 2`** se não direcionado; **`n(n - 1)`** se direcionado (sem laços próprios).
- **b) Matriz de Adjacências vs. Lista de Adjacências (`|V|` vértices, `|E|` arestas):**

| Critério | Matriz de Adjacências | Lista de Adjacências |
|---|---|---|
| **Espaço em memória** | **`Θ(|V|²)`** *(fixo em `|V|²`, independentemente de `|E|`)* | **`O(|V| + |E|)`** *(ou `max(Θ(|V|), Θ(|E|))`)* |
| **Verificar se existe aresta `(u, v)`** | **`O(1)`** *(acesso direto `adj[u][v]`)* | **`O(grau(u))`** *(no pior caso `O(|V|)`)* |
| **Travessia completa (BFS / DFS)** | **`Θ(|V|²)`** *(varre linha inteira de `|V|` colunas por vértice)* | **`O(|V| + |E|)`** *(visita apenas os vizinhos reais)* |
| **Ideal para...** | **Grafos densos** (`|E| ≈ |V|²`) ou com consultas constantes de adjacência | **Grafos esparsos** (`|E| ≪ |V|²`, ex.: mapas rodoviários, redes reais) |
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a)**
  - **BFS (*Breadth-First Search* — Largura):** Usa uma **`Queue` (FIFO)** + array `visited[]`. Visita primeiro todos os vizinhos à distância `1` da origem, depois todos os vértices à distância `2`, e assim sucessivamente por ondas/camadas concêntricas.
  - **DFS (*Depth-First Search* — Profundidade):** Usa uma **`Stack` (LIFO)** (ou a *Call Stack* da recursividade) + array `visited[]`. Avança sempre o mais fundo possível ao longo de um ramo até atingir um beco sem saída (vértice sem vizinhos não visitados), fazendo então *backtracking* para explorar ramos pendentes.
- **b) [`EN 11/12` Q3] Caminho mais curto (não pesado):** Deve aplicar-se obrigatoriamente a **`BFS`**. Porque como a BFS explora os vértices por ordem estritamente crescente do número de arestas desde a origem (`distância 1, 2, 3...`), **a primeira vez que a BFS atinge o vértice destino está matematicamente garantido que encontrou um caminho com o menor número possível de arestas**! (A DFS pode chegar primeiro ao destino dando uma volta enorme pelo grafo).
- **c) [`ER 11/12` Q2] Vantagens da `DFS` sobre a `BFS`:**
  1. **Menor consumo de memória em grafos largos (alto fator de ramificação):** A `Queue` da BFS tem de guardar toda a fronteira de largura de um nível em simultâneo (que cresce exponencialmente `b^d`), enquanto a `Stack` da DFS guarda apenas o caminho atual desde a raiz até à profundidade atual (`O(profundidade)`).
  2. **Soluções profundas e *Backtracking* (ex.: labirintos `EN 17/18` Q9):** Quando existem soluções profundas e só queremos encontrar *um* caminho válido sem expandir todas as ramificações iniciais, ou quando queremos implementar **deteção de ciclos**, **ordenação topológica** em DAGs ou componentes fortemente conexas, a DFS é muito mais natural e simples (especialmente na forma recursiva).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a) Arestas orientadas e graus:**
  - Arestas: `(A→B), (A→D), (B→C), (B→E), (C→A), (C→D), (D→E)`.
  - Graus `(in-degree, out-degree)`:
    - `A`: `in = 1` (`C`), `out = 2` (`B, D`)
    - `B`: `in = 1` (`A`), `out = 2` (`C, E`)
    - `C`: `in = 1` (`B`), `out = 2` (`A, D`)
    - `D`: `in = 2` (`A, C`), `out = 1` (`E`)
    - `E`: `in = 2` (`B, D`), `out = 0` *(poço / sink)*
- **b) Matriz de Adjacências (`1` = existe aresta `linha → coluna`, `0` = não existe):**

| De \ Para | A | B | C | D | E |
|---|---|---|---|---|---|
| **A** | 0 | **1** | 0 | **1** | 0 |
| **B** | 0 | 0 | **1** | 0 | **1** |
| **C** | **1** | 0 | 0 | **1** | 0 |
| **D** | 0 | 0 | 0 | 0 | **1** |
| **E** | 0 | 0 | 0 | 0 | 0 |

- **c)** Se fosse **não direcionado**, a matriz passaria a ser **simétrica** (`M[i][j] == M[j][i]`). Se fosse **pesado (`Network`)**, em vez de `0`/`1` guardaria um `double[][]`: o peso `w(i, j)` onde existe aresta e **`∞` (`Double.POSITIVE_INFINITY`)** onde não existe aresta (com `0.0` na diagonal principal).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

Vizinhos ordenados alfabeticamente de cada vértice:
- `A: [B, C, E]` | `B: [A, D, F]` | `C: [A, F]` | `D: [B, G]` | `E: [A, F]` | `F: [B, C, E, G]` | `G: [D, F]`

- **a) Travessia em Largura (`BFS`) a partir de `A`:**
  1. Marca e enfileira `A` → Queue: `[A]`
  2. Retira **`A`** → marca e enfileira vizinhos `B, C, E` → Queue: `[B, C, E]`
  3. Retira **`B`** → vizinhos não marcados: `D, F` → marca e enfileira → Queue: `[C, E, D, F]`
  4. Retira **`C`** → vizinhos `A, F` já marcados! → Queue: `[E, D, F]`
  5. Retira **`E`** → vizinhos `A, F` já marcados! → Queue: `[D, F]`
  6. Retira **`D`** → vizinho não marcado: `G` → marca e enfileira → Queue: `[F, G]`
  7. Retira **`F`** → todos os vizinhos já marcados → Queue: `[G]`
  8. Retira **`G`** → todos os vizinhos já marcados → Queue: `[]`
  - **Ordem BFS:** **`A, B, C, E, D, F, G`**

- **b) Travessia em Profundidade (`DFS`) a partir de `A` (escolhendo sempre o menor vizinho não visitado):**
  1. Visita **`A`** → menor vizinho não visitado é **`B`**
  2. Visita **`B`** → menor vizinho não visitado é **`D`**
  3. Visita **`D`** → menor vizinho não visitado é **`G`**
  4. Visita **`G`** → menor vizinho não visitado é **`F`**
  5. Visita **`F`** → vizinhos de `F` são `B(vis), C(não), E(não), G(vis)` → menor não visitado é **`C`**
  6. Visita **`C`** → vizinhos `A, F` já visitados → *backtrack* para `F`!
  7. Em `F`, próximo vizinho não visitado é **`E`** → visita **`E`** (vizinhos `A, F` já visitados → *backtrack* até `A`, fim!).
  - **Ordem DFS:** **`A, B, D, G, F, C, E`**
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) Código Java de `iteratorBFS(int startIndex)` (Slides Aula 12):**
```java
public Iterator<T> iteratorBFS(int startIndex) {
    ArrayUnorderedList<T> resultList = new ArrayUnorderedList<>();
    if (!indexIsValid(startIndex)) {
        return resultList.iterator();
    }

    QueueADT<Integer> traversalQueue = new LinkedQueue<>();
    boolean[] visited = new boolean[numVertices];

    traversalQueue.enqueue(startIndex);
    visited[startIndex] = true;

    while (!traversalQueue.isEmpty()) {
        try {
            int x = traversalQueue.dequeue();
            resultList.addToRear(vertices[x]);

            // Enfileira todos os vizinhos adjacentes ainda não visitados
            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[x][i] && !visited[i]) {
                    traversalQueue.enqueue(i);
                    visited[i] = true;
                }
            }
        } catch (EmptyCollectionException e) {
            // Não ocorre
        }
    }

    return resultList.iterator();
}
```
- **b) Teste de Conexidade `isConnected()`:**
  - Num **grafo não direcionado** (com `numVertices > 0`), basta executar **uma única `iteratorBFS(0)`** a partir do vértice `0` e contar quantos vértices o iterador devolve: se `contador == numVertices`, o grafo é conexo (`true`), caso contrário é desconexo (`false`).
  - Num **grafo direcionado**, para testar conexidade forte (*strongly connected*), uma só BFS não basta (pode haver caminho de `0` para `v` mas não de `v` para `0`): nos slides da Aula 12 executa-se a BFS a partir de **cada vértice `v = 0 .. numVertices - 1`**, verificando se todas as `numVertices` travessias visitam `numVertices` nós!
</details>
