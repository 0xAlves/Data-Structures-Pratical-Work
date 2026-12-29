# Dia 5 (1 Jan) — Todos os Exercícios Reais de Exame (Grafos, Dijkstra, MST e Tabelas de Hash)

> **Instrução:** Resolve primeiro todos os exercícios da **Secção A** antes de consultares a **Secção B (Resoluções Passo a Passo)**.

---

## Secção A — Enunciados dos Exames Anteriores

### 1. `[Exames EN 11/12 Q3 (3v), ER 11/12 Q2 (3v) e EN 24/25 Q6 (2v)]`
a) Explique a diferença entre travessia em largura (`BFS`) e travessia em profundidade (`DFS`).
b) Se tivesse que implementar um algoritmo de caminho mais curto (menor nº de conexões), qual das travessias aplicaria? Porquê?
c) Que vantagem temos em usar uma travessia `DFS` em vez de uma `BFS`? Porquê?

### 2. `[Exame EN 23/24 Q7 — 2,0 valores]`
O que é uma **árvore geradora** (*spanning tree*) de um grafo não direcionado? Dê uma definição precisa.

### 3. `[Exame EN 22/23 Q6 — 3,0 valores]`
Considere o seguinte **grafo direcionado** (todas as setas descem de nível em nível, existindo ainda uma aresta curva de retorno **`J → A`**):
- Arestas exatas: `A→B`, `A→D`, `A→C`, `B→D`, `C→D`, `D→E`, `D→G`, `D→F`, `E→G`, `F→G`, `G→H`, `G→J`, `G→I`, `H→J`, `I→J` e `J→A`.

a) Liste os nós na ordem em que seriam visitados numa **travessia em profundidade (`DFS`)** a partir do vértice **`A`** (desempatando em favor do menor em ordem alfabética).
b) Liste os nós na ordem em que seriam visitados numa **travessia em largura (`BFS`)** a partir do vértice **`A`** (desempatando em favor do menor em ordem alfabética).

### 4. `[Exame EN 23/24 Q6 — 3,0 valores]`
Liste a sequência de nós visitados pelas travessias em profundidade e em largura do **grafo não direcionado** apresentado de seguida tendo início no nó **`A`** (expandindo nós segundo a ordem alfabética):
```text
      F --- G --- A --- J
      |     |   /   \
      D --- B /       C
      |     |         |
      K --- H --- E - I
```
*(Ligações exatas do desenho: quadrado superior esquerdo `F-G`, `G-B`, `B-D`, `D-F`; quadrado inferior esquerdo `D-K`, `K-H`, `H-B`; de `A` saem `A-G`, `A-B`, `A-C`, `A-J`; em baixo à direita `H-E`, `E-I`, `I-C`).*
a) Travessia em profundidade (`DFS`)
b) Travessia em largura (`BFS`)

### 5. `[Exame ER 23/24 Q6 — 3,0 valores]`
De seguida está uma representação de **lista de adjacências** de um **grafo direcionado**:
- `A -> [ B ] -> [ C ] -> [ D ]`
- `B -> [ A ]`
- `C -> [ B ] -> [ D ]`
- `D -> (vazio)`

a) Desenhe o grafo resultante da lista de adjacências apresentada.
b) Outra forma de representar um grafo é através de uma matriz de adjacências. Desenhe a **matriz de adjacências** para este grafo.

### 6. `[Exame ER 23/24 Q7 (1v) e EE 13/14 p.2 Q7 (2v)]`
a) **`[ER 23/24 Q7]`** Desenhe a **árvore geradora de custo mínimo (MST)** para o seguinte grafo quadrado com diagonais (4 vértices: Topo-Esq `V1`, Topo-Dir `V2`, Baixo-Esq `V3`, Baixo-Dir `V4`):
   - Topo `V1 — V2`: peso **`6`** | Esquerda `V1 — V3`: peso **`1`** | Direita `V2 — V4`: peso **`4`** | Base `V3 — V4`: peso **`5`**
   - Diagonal `V1 — V4`: peso **`2`** | Diagonal `V3 — V2`: peso **`3`**
b) **`[EE 13/14 p.2 Q7]`** Apresente a MST para o grafo pesado `{A, B, C, D, E, F, G, H}` com arestas: `A-F(2), A-B(3), F-G(1), G-D(2), B-D(2), B-C(1), D-C(1), G-H(2), H-E(1), C-E(8)`.

### 7. `[Exame ER 24/25 Q6 — 2,0 valores]`
Considere o seguinte **grafo pesado não direcionado**:
```text
      (A) ---3--- (B) ---2--- (E)
       |           |           |
       2           4           1
       |           |           |
      (C) ---3--- (D) ---2--- (F)
```
a) Represente este grafo através de uma **matriz de adjacências** e de uma **lista de adjacências**.
b) Aplique o **algoritmo de Dijkstra** para encontrar o caminho mais curto de **`A` até `F`**.
c) Qual seria o impacto na implementação se o grafo fosse **direcionado**?

### 8. `[Exame EN 17/18 Q8 (2v) e Q9 (4v)]`
a) **`[Q8]`** Comente a afirmação: *"O caminho mais curto entre dois vértices é único se os pesos das arestas forem todos distintos."*
b) **`[Q9]`** Como podemos modelar um labirinto através de um grafo e que travessia é adequada para o percorrer?

### 9. `[Exame EN 23/24 Q3 — 2,0 valores]`
Vamos supor que temos uma coleção de objetos que representa **veículos com matrículas portuguesas**. Existe a necessidade de pesquisar um veículo pela matrícula. De todos os ADTs que estudámos ao longo do semestre qual seria o mais apropriado? Justifique a sua resposta.

### 10. `[Exames EN 24/25 Q7 (2v), ER 24/25 Q7 (2v) e ER 24/25 Q10 (2v)]`
a) Explique o conceito de **fator de carga** numa tabela de hash, como influencia a escolha entre **encadeamento** e **endereçamento aberto**, e porque é que **números primos** são preferenciais para o tamanho da tabela.
b) Descreva o processo de **hash duplo** e as suas vantagens, e implemente em Java uma **função de hash adequada para `String`s**.
c) **`[ER 24/25 Q10]`** Compare o desempenho, vantagens, desvantagens e influência do tamanho dos dados na pesquisa em **lista ordenada** versus **tabela de hash**.

---

## Secção B — Resoluções Passo a Passo

### Resolução 1 (`EN 11/12 Q3`, `ER 11/12 Q2`, `EN 24/25 Q6`)
- **a)** A **`BFS` (Largura)** usa uma **`Queue`** e visita todos os vizinhos à distância `1` antes de passar à distância `2` (por camadas). A **`DFS` (Profundidade)** usa uma **`Stack`** (ou recursão) e avança o mais fundo possível num único caminho até um beco sem saída antes de retroceder (*backtracking*).
- **b) Caminho mais curto (sem pesos):** **`BFS`**, porque ao explorar por níveis crescentes de número de arestas desde a origem, garante que a primeira vez que atinge o destino encontrou um caminho com o menor número possível de arestas.
- **c) Vantagem da `DFS`:** Pode gastar muito **menos memória** quando o grafo tem um fator de ramificação elevado (a `Stack` guarda apenas o caminho atual `O(profundidade)` em vez de toda a fronteira larga da `Queue`), sendo mais rápida a encontrar soluções profundas (ex.: saída de um labirinto) e natural para detetar ciclos.

### Resolução 2 (`EN 23/24 Q7`)
Uma **árvore geradora** (*spanning tree*) de um grafo não direcionado conexo `G = (V, E)` é um **subgrafo `T = (V, E')` que é conexo, não contém ciclos (é uma árvore) e inclui todos os `|V|` vértices do grafo original `G`** (contendo exatamente `|V| - 1` arestas).

### Resolução 3 (`EN 22/23 Q6` — Grafo Direcionado `A..J`)
Saídas por ordem alfabética: `A:[B, C, D]`, `B:[D]`, `C:[D]`, `D:[E, F, G]`, `E:[G]`, `F:[G]`, `G:[H, I, J]`, `H:[J]`, `I:[J]`, `J:[A]`.
- **a) `DFS` a partir de `A`:**
  `A → B → D → E → G → H → J` (`A` já visitado → *backtrack* a `G`) `→ I` (`J` já visitado → *backtrack* até `D`) `→ F` (`G` já visitado → *backtrack* até `A`) `→ C` (`D` já visitado).
  - **Ordem DFS:** **`A, B, D, E, G, H, J, I, F, C`**
- **b) `BFS` a partir de `A`:**
  - De `A`: entram `B, C, D`
  - De `B`, `C`: `D` já marcado; de `D`: entram `E, F, G`
  - De `E`, `F`: `G` já marcado; de `G`: entram `H, I, J` (`J→A` já marcado)
  - **Ordem BFS:** **`A, B, C, D, E, F, G, H, I, J`**

### Resolução 4 (`EN 23/24 Q6` — Grafo Não Direcionado `A..K`)
Vizinhos ordenados: `A:[B, C, G, J]`, `B:[A, D, G, H]`, `C:[A, I]`, `D:[B, F, K]`, `E:[H, I]`, `F:[D, G]`, `G:[A, B, F]`, `H:[B, E, K]`, `I:[C, E]`, `J:[A]`, `K:[D, H]`.
- **a) `DFS` a partir de `A`:**
  `A → B → D → F → G` *(A, B, F já visitados → recua a D)* `→ K → H → E → I → C` *(recua até A)* `→ J`.
  - **Ordem DFS:** **`A, B, D, F, G, K, H, E, I, C, J`**
- **b) `BFS` a partir de `A`:**
  - Nível 0: `A` | Nível 1: `B, C, G, J` | Nível 2: de `B` (`D, H`), de `C` (`I`), de `G` (`F`) | Nível 3: de `D` (`K`), de `H` (`E`).
  - **Ordem BFS:** **`A, B, C, G, J, D, H, I, F, K, E`**

### Resolução 5 (`ER 23/24 Q6` — Lista → Grafo e Matriz)
- **a) Grafo:** 4 vértices `A, B, C, D` com setas `A→B`, `A→C`, `A→D`, `B→A`, `C→B`, `C→D` (`A` e `B` têm seta dupla entre si; `D` só recebe setas).
- **b) Matriz de Adjacências (`4 × 4`):**

| | A | B | C | D |
|---|---|---|---|---|
| **A** | 0 | **1** | **1** | **1** |
| **B** | **1** | 0 | 0 | 0 |
| **C** | 0 | **1** | 0 | **1** |
| **D** | 0 | 0 | 0 | 0 |

### Resolução 6 (`ER 23/24 Q7` e `EE 13/14 Q7` — `MST`)
- **a) `ER 23/24 Q7` (`|V| = 4`, logo `3` arestas):** Escolhem-se as 3 arestas mais baratas sem ciclos:
  1. Esquerda `V1 — V3` (peso **`1`**)
  2. Diagonal `V1 — V4` (peso **`2`**)
  3. Diagonal `V3 — V2` (peso **`3`**)
  - Todos os 4 cantos ficam ligados sem ciclos, com **custo total mínimo = `1 + 2 + 3 = 6`**!
- **b) `EE 13/14 p.2 Q7` (`|V| = 8`, logo `7` arestas):** `F-G(1)`, `B-C(1)`, `D-C(1)`, `H-E(1)`, `A-F(2)`, `G-D(2)`, `G-H(2)` (nota: `B-D(2)` fecharia ciclo `B-C-D`) → **custo total = `10`**.

### Resolução 7 (`ER 24/25 Q6` — Grafo Pesado `A..F`)
- **a) Lista de Adjacências:**
  `A: B(3), C(2)` | `B: A(3), D(4), E(2)` | `C: A(2), D(3)` | `D: B(4), C(3), F(2)` | `E: B(2), F(1)` | `F: D(2), E(1)`.
  **Matriz de Pesos (`0` na diagonal, `∞` onde não há ligação, simétrica):**
  - `A: [0, 3, 2, ∞, ∞, ∞]` | `B: [3, 0, ∞, 4, 2, ∞]` | `C: [2, ∞, 0, 3, ∞, ∞]` | `D: [∞, 4, 3, 0, ∞, 2]` | `E: [∞, 2, ∞, ∞, 0, 1]` | `F: [∞, ∞, ∞, 2, 1, 0]`.
- **b) Dijkstra de `A` até `F`:**
  1. Fixa `A(0)` → `D[C] = 2(A)`, `D[B] = 3(A)`
  2. Fixa `C(2)` → `D[D] = 2 + 3 = 5(C)`
  3. Fixa `B(3)` → `D[E] = 3 + 2 = 5(B)` (`D[D]` mantém `5 < 3+4=7`)
  4. Fixa `D(5)` → `D[F] = 5 + 2 = 7(D)`
  5. Fixa `E(5)` → **`D[F] = min(7, 5 + 1) = 6(E)`**!
  6. Fixa `F(6)` → **Caminho mais curto:** **`A → B → E → F`**, **Custo Total = `6`**!
- **c) Se fosse direcionado:** A matriz deixaria de ser simétrica (`M[u][v] != M[v][u]`), na lista de adjacências cada aresta apareceria apenas no vértice de origem, e Dijkstra relaxaria apenas as arestas cujo sentido saísse do vértice atual `u → z`.

### Resolução 8 (`EN 17/18 Q8` e `Q9`)
- **a) FALSA!** Contraexemplo: `A—B` peso `5`, `A—C` peso `2`, `C—B` peso `3`. Os pesos `{2, 3, 5}` são todos distintos, mas existem dois caminhos mais curtos entre `A` e `B` com o mesmo custo `5` (`A→B` e `A→C→B`).
- **b) Labirinto:** Cada interseção/bifurcação (e entrada/saída) é um **vértice**, e cada corredor livre entre duas interseções é uma **aresta**. Para encontrar apenas uma saída (com *backtracking* natural e pouca memória) usa-se **`DFS`**; se quisermos o caminho com menos interseções até à saída, usa-se **`BFS`**.

### Resolução 9 (`EN 23/24 Q3` — Matrículas Portuguesas)
O ADT mais apropriado é uma **Tabela de Hash** (`Map` / Dicionário baseado em Hashing).
- **Justificação:** Cada matrícula portuguesa é uma chave única (`String`), e a necessidade principal é pesquisar diretamente um veículo pela sua matrícula. Uma Tabela de Hash realiza pesquisas, inserções e remoções em tempo médio constante **`O(1)`**, superando `O(log n)` de árvores de pesquisa equilibradas e `O(n)` de listas, não havendo necessidade de listagem ordenada.

### Resolução 10 (`EN 24/25 Q7`, `ER 24/25 Q7` e `Q10`)
- **a)** **Fator de carga `λ = n / t`** (elementos / tamanho da tabela). Com `λ` baixo/moderado (`< 0.75`), o **Endereçamento Aberto** é muito rápido e poupa ponteiros; quando `λ` pode crescer perto ou acima de `1`, o **Encadeamento** (listas ligadas) degrada muito mais suavemente. **Números primos** evitam fatores comuns com padrões nos dados, distribuindo os restos `k mod t` uniformemente e garantindo no Hash Duplo que os passos são coprimos com `t`.
- **b)** O **Hash Duplo** usa uma 2.ª função `g(k) != 0` para definir o salto `(f(k) + i · g(k)) % t`, fazendo chaves que colidiram na mesma posição saltar com passos diferentes (eliminando o agrupamento primário e secundário!).
  ```java
  public static int hashString(String s, int tableSize) {
      int hash = 0;
      for (int i = 0; i < s.length(); i++) {
          hash = (hash * 151 + s.charAt(i)) % tableSize;
      }
      return hash;
  }
  ```
- **c) Lista Ordenada vs. Tabela de Hash (`ER 24/25 Q10`):**
  - *Pesquisa:* Tabela de Hash é **`O(1)` médio** vs. `O(log n)` em `ArrayOrderedList` (pesquisa binária) ou `O(n)` em lista ligada ordenada (e inserir/remover na lista ordenada custa sempre `O(n)` vs. `O(1)` na Hash!).
  - *Vantagens/Desvantagens:* A Tabela de Hash é muito mais rápida para buscas exatas, mas gasta espaço extra livre e **não mantém ordem**; a Lista Ordenada mantém ordem natural (listagens ordenadas e intervalos) sem desperdício de *buckets*.
  - *Tamanho dos dados:* Para **poucos dados**, uma Lista Ordenada é simples, compacta e rápida o suficiente; para **grandes volumes de dados**, o `O(1)` da Tabela de Hash torna-a drasticamente superior.
