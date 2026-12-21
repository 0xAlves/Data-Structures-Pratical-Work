# Dia 10 (30 dez) — Tema 12 (Parte 2): Caminho Mais Curto (Dijkstra) e Árvore Geradora Mínima (MST)

**Fontes do material:** `Apontamentos_ED_CAP15.pdf` (Cap. 15.5–15.6) | `2024.ED.Aula12.pdf`, `2026.ED.Aula12_Capitulo_Gafos.pdf` | `ED.FP12.pdf` | `NetworkADT.java` | Exames `EE 13/14` Q7, `EN 17/18` Q8

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Algoritmo de Dijkstra: Funcionamento, Limitações e Complexidades — Cap. 15.5 / `2026.ED.Aula12_Capitulo_Gafos`]**
a) Para que serve o **Algoritmo de Dijkstra**, que estratégia algorítmica segue (*greedy* / gananciosa), e em que consiste a operação de **relaxamento** de uma aresta `(u, z)`?
b) Qual é a **restrição obrigatória nos pesos das arestas** para que o algoritmo de Dijkstra funcione corretamente, e porque falha se essa restrição for violada?
c) Compare a complexidade temporal das duas versões do algoritmo de Dijkstra estudadas nos `Apontamentos` (Cap. 15.5):
   - **Versão 1:** Array booleano `tight[]` com procura linear do vértice não fixado de menor `D[u]`;
   - **Versão 2:** Utilizando uma **Fila de Prioridade baseada em MinHeap**.
d) Que impacto tem no algoritmo de Dijkstra (e na representação da rede) o facto de o grafo pesado ser **direcionado** vs. **não direcionado**?

**Q2. [Pergunta Real de Exame — `EN 17/18` Q8]**
Comente e diga se é verdadeira ou falsa a seguinte afirmação, justificando rigorosamente (ou apresentando um contraexemplo):
*"Num grafo pesado, o caminho mais curto entre dois vértices é sempre único se os pesos de todas as arestas do grafo forem distintos entre si."*

**Q3. [Traçagem Completa do Algoritmo de Dijkstra]**
Considere o seguinte **grafo pesado não direcionado** com vértices `{A, B, C, D, E, F}` e arestas com pesos:
- `A-B (4)`, `A-C (2)`
- `B-C (1)`, `B-D (5)`, `B-E (8)`
- `C-D (8)`, `C-E (10)`
- `D-E (2)`, `D-F (6)`
- `E-F (3)`
Aplique o **Algoritmo de Dijkstra** para determinar o caminho de custo mínimo de **`A`** até **`F`**, apresentando a tabela passo a passo das estimativas `D[]`, antecessores `pred[]` e ordem de fixação dos vértices, indicando no fim o **caminho exato** e o seu **custo total**.

**Q4. [Árvore Geradora (*Spanning Tree*) e Árvore Geradora de Custo Mínimo (MST) — Cap. 15.6 / `EE 13/14` Q7]**
a) Dê uma definição precisa de **Árvore Geradora** (*Spanning Tree*) e de **Árvore Geradora de Custo Mínimo** (*Minimum Spanning Tree — MST*) de um grafo conexo não direcionado com `|V|` vértices. Quantas arestas tem sempre uma árvore geradora?
b) **[`EE 13/14` p.2 Q7]** Para o grafo pesado da **Q3** acima (`{A, B, C, D, E, F}`), determine a **Árvore Geradora de Custo Mínimo (MST)** passo a passo (usando o algoritmo de **Prim** / `mstNetwork` dos slides), listando as arestas escolhidas pela ordem de seleção e o custo total da MST.

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q5. [Implementação em Java do Algoritmo de Dijkstra sobre Matriz de Pesos — Cap. 15.5]**
Considere uma classe `Network<T>` com `int numVertices`, `T[] vertices` e `double[][] adjMatrix` (onde `adjMatrix[i][j]` guarda o peso positivo da aresta `i -> j`, ou `Double.POSITIVE_INFINITY` se não existir aresta).
Escreva em Java um método `public double dijkstraCaminhoMaisCurto(int startIndex, int targetIndex, int[] pred)` que preenche o array de antecessores `pred[]` e devolve o custo mínimo de `startIndex` até `targetIndex` (ou `Double.POSITIVE_INFINITY` se inalcançável).

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)** O **Algoritmo de Dijkstra** determina os caminhos de **custo/peso mínimo** desde um vértice origem `s` até todos os outros vértices (ou até um destino `t`) num grafo pesado. Segue uma abordagem **gananciosa (*greedy*)**: mantém um array de estimativas de distância `D[]` (`D[s] = 0`, restantes `∞`) e, em cada passo, fixa definitivamente o vértice ainda não visitado `u` com menor `D[u]`, aplicando o **relaxamento** a todos os seus vizinhos `z`:
  ```text
  se D[u] + peso(u, z) < D[z] então:
      D[z] = D[u] + peso(u, z)
      pred[z] = u
  ```
- **b) Restrição obrigatória:** **Todos os pesos das arestas têm de ser não negativos (`w >= 0`)**. Quando Dijkstra fixa um vértice `u` com o menor `D[u]` provisório, assume que nenhum caminho futuro passando por outros vértices mais distantes poderá voltar a `u` com custo menor; se existissem arestas de peso negativo, um caminho mais longo em vértices poderia somar um peso negativo e tornar-se menor que `D[u]` depois de `u` já ter sido fechado!
- **c) Complexidades temporais (Cap. 15.5):**
  - **Versão 1 (array `tight[]` + procura linear + matriz):** Em cada uma das `|V|` iterações percorre `|V|` vértices para achar o mínimo e `|V|` vizinhos para relaxar → **`O(|V|²)`** (muito simples e ótimo para grafos densos!).
  - **Versão 2 (com Fila de Prioridade / MinHeap + lista de adjacências):** Extrair o mínimo `|V|` vezes custa `O(|V| log |V|)` e atualizar prioridades nas `|E|` arestas custa `O(|E| log |V|)` → **`O((|V| + |E|) log |V|)`** (muito mais rápido em grafos esparsos grandes!).
- **d) Impacto Direcionado vs. Não Direcionado:** O código do algoritmo de Dijkstra **não muda quase nada** — apenas na fase de relaxamento de `u` só se percorrem as **arestas de saída `u → z`** (`adjMatrix[u][z] < ∞`), sendo que num grafo não direcionado `adjMatrix[u][z] == adjMatrix[z][u]` e num direcionado a matriz deixa de ser simétrica (`u → z` não implica `z → u`).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **A afirmação é FALSA!**
- **Justificação e Contraexemplo:** O facto de cada aresta individual ter um peso distinto **não impede que a soma dos pesos de dois caminhos diferentes seja exatamente igual**!
  - *Contraexemplo mínimo (3 vértices `A, B, C`):*
    - Aresta `A → B` com peso **`5`**
    - Aresta `A → C` com peso **`2`**
    - Aresta `C → B` com peso **`3`**
  - Todos os pesos das arestas do grafo (`{2, 3, 5}`) são estritamente distintos entre si; no entanto, entre `A` e `B` existem **dois caminhos mais curtos distintos com o mesmo custo mínimo `5`**: o caminho direto `A → B` (`5`) e o caminho `A → C → B` (`2 + 3 = 5`). *(Nota: já para a Árvore Geradora de Custo Mínimo [MST], pesos todos distintos garantem de facto que a MST é única, mas para caminhos mais curtos NÃO!).*
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

| Passo (Vértice Fixado `u`) | `D[A]` | `D[B]` | `D[C]` | `D[D]` | `D[E]` | `D[F]` | Relaxamentos Efetuados |
|---|---|---|---|---|---|---|---|
| **Inicial** | **`0`** `(-)` | `∞` | `∞` | `∞` | `∞` | `∞` | — |
| **1. Fixa `A` (`0`)** | *fixo* | `4 (A)` | **`2 (A)`** | `∞` | `∞` | `∞` | `B: 4`, `C: 2` |
| **2. Fixa `C` (`2`)** | *fixo* | **`3 (C)`** | *fixo* | `10 (C)` | `12 (C)` | `∞` | `B: 2+1=3 < 4`!, `D: 2+8=10`, `E: 2+10=12` |
| **3. Fixa `B` (`3`)** | *fixo* | *fixo* | *fixo* | **`8 (B)`** | `11 (B)` | `∞` | `D: 3+5=8 < 10`!, `E: 3+8=11 < 12`! |
| **4. Fixa `D` (`8`)** | *fixo* | *fixo* | *fixo* | *fixo* | **`10 (D)`** | `14 (D)` | `E: 8+2=10 < 11`!, `F: 8+6=14` |
| **5. Fixa `E` (`10`)** | *fixo* | *fixo* | *fixo* | *fixo* | *fixo* | **`13 (E)`** | `F: 10+3=13 < 14`! |
| **6. Fixa `F` (`13`)** | *fixo* | *fixo* | *fixo* | *fixo* | *fixo* | *fixo* | Destino atingido! |

- **Reconstrução do caminho por `pred[]` de trás para a frente:** `F ← E ← D ← B ← C ← A`
- **Caminho mais curto de `A` até `F`:** **`A → C → B → D → E → F`**
- **Custo total mínimo:** `2 + 1 + 5 + 2 + 3` = **`13`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a) Definições precisas:**
  - **Árvore Geradora (*Spanning Tree*):** De um grafo não direcionado conexo `G = (V, E)`, é um **subgrafo `T = (V, E')` que é uma árvore (conexo e acíclico) e contém TODOS os `|V|` vértices de `G`**. Qualquer árvore geradora de `|V|` vértices tem exatamente **`|V| - 1` arestas**!
  - **Árvore Geradora de Custo Mínimo (*MST*):** Num grafo pesado conexo não direcionado, é uma árvore geradora cuja **soma dos pesos das suas `|V| - 1` arestas é mínima** entre todas as árvores geradoras possíveis.
- **b) MST do grafo `{A, B, C, D, E, F}` (`|V| = 6`, logo `|V| - 1 = 5` arestas) pelo Algoritmo de Prim a partir de `A`:**
  1. Visitados `{A}` → arestas candidatas `{A-C(2), A-B(4)}` → escolhe **`A - C` (peso `2`)** → Visitados `{A, C}`
  2. Candidatas `{C-B(1), A-B(4), C-D(8), C-E(10)}` → escolhe **`C - B` (peso `1`)** → Visitados `{A, C, B}`
  3. *(Nota: `A-B(4)` é descartada pois `A` e `B` já estão ambos visitados — criaria ciclo!)* Candidatas `{B-D(5), B-E(8), C-D(8), C-E(10)}` → escolhe **`B - D` (peso `5`)** → Visitados `{A, C, B, D}`
  4. Candidatas `{D-E(2), D-F(6), B-E(8)...}` → escolhe **`D - E` (peso `2`)** → Visitados `{A, C, B, D, E}`
  5. Candidatas `{E-F(3), D-F(6)}` → escolhe **`E - F` (peso `3`)** → Visitados `{A, C, B, D, E, F}` (todos os 6 vértices!).
  - **5 Arestas da MST:** **`{A-C (2), C-B (1), B-D (5), D-E (2), E-F (3)}`**
  - **Custo Total Mínimo da MST:** `2 + 1 + 5 + 2 + 3` = **`13`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

```java
public double dijkstraCaminhoMaisCurto(int startIndex, int targetIndex, int[] pred) {
    double[] dist = new double[numVertices];
    boolean[] tight = new boolean[numVertices]; // vértices já fixados

    for (int i = 0; i < numVertices; i++) {
        dist[i] = Double.POSITIVE_INFINITY;
        tight[i] = false;
        pred[i] = -1;
    }
    dist[startIndex] = 0.0;

    for (int step = 0; step < numVertices; step++) {
        // 1. Escolher o vértice não fixado u com menor dist[u]
        int u = -1;
        double minDist = Double.POSITIVE_INFINITY;
        for (int v = 0; v < numVertices; v++) {
            if (!tight[v] && dist[v] < minDist) {
                minDist = dist[v];
                u = v;
            }
        }

        // Se não há mais vértices alcançáveis ou já fixámos o destino, podemos parar
        if (u == -1 || u == targetIndex) {
            break;
        }

        tight[u] = true;

        // 2. Relaxar todas as arestas adjacentes (u -> z)
        for (int z = 0; z < numVertices; z++) {
            if (!tight[z] && adjMatrix[u][z] < Double.POSITIVE_INFINITY) {
                double novoCusto = dist[u] + adjMatrix[u][z];
                if (novoCusto < dist[z]) {
                    dist[z] = novoCusto;
                    pred[z] = u;
                }
            }
        }
    }

    return dist[targetIndex];
}
```
</details>
