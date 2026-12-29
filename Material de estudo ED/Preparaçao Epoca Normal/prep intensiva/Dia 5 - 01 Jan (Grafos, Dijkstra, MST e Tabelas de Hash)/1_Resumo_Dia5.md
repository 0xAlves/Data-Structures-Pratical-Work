# Dia 5 (1 Jan) — Resumo Completo: Grafos (`BFS`, `DFS`, `Dijkstra`, `MST`) e Tabelas de Hash

> **Objetivo de hoje (Fim de 100% da matéria!):** Garantir os **3 a 5 valores certos de Grafos** (`BFS`/`DFS` por ordem alfabética, converter Lista ↔ Matriz de Adjacências, desenhar a `MST` e `Dijkstra`) e dominar **Tabelas de Hash** (que têm ficha nova de 2026/2027 e respondem às perguntas de escolha de ADT por chave única!).

---

## 1. Grafos: Representações e Travessias `BFS` vs. `DFS` (Cap. 15)

- **Conceitos Rápidos:**
  - **Vértices (nós)** e **Arestas (ligações)**.
  - **Não Direcionado** (setas nos dois sentidos; matriz simétrica) vs. **Direcionado / Dígrafo** (setas com sentido único `u → v`).
  - **Pesado (`Network`)**: cada aresta tem um custo/peso numérico. **Conexo**: há caminho entre todos os vértices.

### 1.1. Matriz de Adjacências vs. Lista de Adjacências (`|V|` vértices, `|E|` arestas)
- **Matriz de Adjacências (`|V| × |V|` com `0`/`1`, ou pesos/`∞`):**
  - Espaço **`Θ(|V|²)`** (gasta muita memória em grafos com poucas arestas); ver se há aresta `(u, v)` é **`O(1)`**; travessia `BFS`/`DFS` custa **`Θ(|V|²)`**. Ideal para **grafos densos**.
- **Lista de Adjacências (cada vértice tem uma lista ligada dos seus vizinhos):**
  - Espaço **`O(|V| + |E|)`** (muito económica!); travessia `BFS`/`DFS` custa **`O(|V| + |E|)`**. Ideal para **grafos esparsos**.

### 1.2. Travessia em Largura (`BFS`) vs. Travessia em Profundidade (`DFS`) — Sai em TODOS os Exames!
- **Regra de ouro ao simular no papel (desempate por ordem alfabética):**
  - **`BFS` (Largura — usa uma `Queue` FIFO):** Visita por **ondas/distância**! Começa em `A`, visita **todos os vizinhos diretos de `A`** por ordem alfabética, depois todos os vizinhos do 1.º vizinho, depois os do 2.º, etc. (nunca repetindo nós já marcados!).
    - *Pergunta Clássica:* **Qual escolher para o caminho mais curto (sem pesos)?** **`BFS`!** Porque vai nível a nível (`1 aresta, 2 arestas, 3 arestas...`), garantindo que a 1.ª vez que toca no destino é pelo menor nº de conexões!
  - **`DFS` (Profundidade — usa uma `Stack` / Recursão):** **Mergulha sempre para a frente!** De `A`, salta logo para o **menor vizinho alfabético `B`**, e a partir de `B` salta logo para o **menor vizinho não visitado de `B`** (ignorando por agora os outros vizinhos de `A`!), indo até bater num beco sem saída — só aí recua (*backtrack*) ao nó anterior para tentar outra saída!
    - *Quando a `DFS` ganha à `BFS`?* Gasta menos memória em grafos muito largos com soluções profundas e é ideal para explorar labirintos, detetar ciclos ou ordenação topológica.

---

## 2. Caminho Mais Curto Pesado (`Dijkstra`) e Árvore Geradora (`MST`)

### 2.1. Algoritmo de Dijkstra (Caminho de menor custo de `Origem` até `Destino`)
- **Regra obrigatória:** **Todos os pesos têm de ser `>= 0`** (falha com pesos negativos!).
- **Como fazer no papel em 1 minuto:**
  1. Põe distância `0` na `Origem` e `∞` nos restantes.
  2. Escolhe o vértice **ainda não fechado** com **menor distância acumulada `D[u]`** e fecha-o.
  3. Olha para os vizinhos `z` de `u`: se `D[u] + peso(u, z) < D[z]`, atualiza `D[z]` e anota que veio de `u` (`pred[z] = u`). Repete até fechar o `Destino`!
  - *(Atenção `EN 17/18 Q8`: pesos de arestas todos diferentes **NÃO** garantem que o caminho mais curto seja único — ex.: `A→B(5)` empata com `A→C(2)→B(3) = 5`!).*

### 2.2. Árvore Geradora (*Spanning Tree*) e `MST` (*Minimum Spanning Tree*)
- **Definição precisa (`EN 23/24 Q7` — vale 2 valores!):** Uma **árvore geradora** de um grafo não direcionado conexo `G` é um **subgrafo conexo e sem ciclos (árvore) que contém TODOS os `|V|` vértices de `G`** (tendo sempre exatamente **`|V| - 1` arestas**).
- **Como desenhar a `MST` (Custo Mínimo — `ER 23/24 Q7`):** Escolhe as **`|V| - 1` arestas mais baratas** que ligam todos os vértices **sem nunca fechar um ciclo** (Prim / Kruskal)!

---

## 3. Tabelas de Hash e Hashing (Cap. 16 + Nova Ficha 2026/27!)

- **O que faz e Quando Escolher (`EN 23/24 Q3` — Matrículas de Veículos!):**
  - Usa uma **Função de Hash** `h(chave)` para transformar a chave diretamente num índice `0 .. t-1` de um array (*bucket*).
  - **Complexidade:** Pesquisar, inserir e remover em **`O(1)` no caso médio** (`O(n)` no pior caso raro).
  - **Quando escolher:** Sempre que precises de **pesquisar rapidamente por uma chave única exata** (ex.: matrícula, NIF, código) **sem precisar de listar por ordem alfabética** (pois Tabelas de Hash não têm ordem!).
- **Conceitos que tens de saber responder:**
  1. **Porquê tamanho `t` número primo** em `h(k) = |k| % t`? Distribui os restos uniformemente evitando colisões causadas por padrões nos dados (como múltiplos/potências de 2) e garante que no Hash Duplo os saltos percorrem toda a tabela.
  2. **Função de Hash para `String`s:** Multiplicar o acumulado por um primo (`res = (res * 151 + s.charAt(i)) % t`) para que a posição das letras conte (evitando que `"amor"` e `"roma"` deem o mesmo índice!).
  3. **Fator de Carga (`λ = n / t`):** Nº de elementos `n` a dividir pelo tamanho da tabela `t`. Se subir demasiado, as colisões disparam e a tabela faz **redimensionamento dinâmico (*Rehashing*)** — aloca tabela maior e **recalcula o hash de todos os elementos** (`O(n)`).
  4. **Tratar Colisões — Encadeamento vs. Endereçamento Aberto:**
     - **Encadeamento (*Chaining*):** Cada célula do array tem uma **lista ligada**. Aceita `λ > 1`, remoção fácil, gasta memória em ponteiros.
     - **Endereçamento Aberto (*Open Addressing*):** Guarda tudo dentro do próprio array (`λ <= 1`, recomendado **`λ < 0.75`**):
       - **Sondagem Linear (`+1, +2...`):** Fácil, mas cria **agrupamento primário** (blocos cheios colam-se).
       - **Hash Duplo (`(f(k) + i · g(k)) % t`):** Usa uma **2.ª função `g(k) != 0`** para calcular o tamanho do salto, eliminando os agrupamentos!
       - **Remoção no Endereçamento Aberto:** Nunca se mete `null` (partiria pesquisas futuras!), marca-se com um ***tombstone* (`REMOVIDO`)**.
