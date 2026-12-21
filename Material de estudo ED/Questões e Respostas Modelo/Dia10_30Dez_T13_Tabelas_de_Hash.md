# Dia 10 (30 dez) — Tema 13: Tabelas de Hash e Hashing

**Fontes do material:** `Apontamentos_ED_CAP16.pdf` (Cap. 16) | `2024.ED.Aula13.pdf` | `ED.FP13.pdf` *(nova ficha 2026/2027!)* | `Resumo_Nei.md`

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Fundamentos de Hashing, Funções de Hash e Números Primos — Ficha FP13 Ex. 1–2 / Cap. 16.1–16.3 / Aula 13]**
a) Explique o conceito de **hashing**, definindo **função de hash**, **célula (*bucket*)**, **colisão** e **função de hash perfeita**. Qual a complexidade temporal de pesquisa, inserção e remoção no **caso médio** e no **pior caso**?
b) Enuncie brevemente os métodos de construção de funções de hash apresentados nos slides (`Aula 13`): **Divisão**, **Extração**, **Desdobramento (*Folding*: *shift* e *limite*)** e **Meio do Quadrado (*Mid-Square*)**.
c) No Método da Divisão (`h(k) = |k| mod t`), **porque é que números primos** (não próximos de potências de 2) são preferenciais para o tamanho `t` da tabela de hash?

**Q2. [Fator de Carga (`λ`), Encadeamento vs. Endereçamento Aberto e *Rehashing* — Ficha FP13 Ex. 3–4 / Cap. 16.4]**
a) Defina **Fator de Carga (`λ = n / t`)** e explique a sua importância crítica no desempenho e na decisão de **redimensionamento dinâmico**.
b) Compare detalhadamente as duas grandes famílias de resolução de colisões: **Encadeamento (*Separate Chaining*)** vs. **Endereçamento Aberto (*Open Addressing* / Dispersão Aberta)** quanto a uso de memória, valores admissíveis/recomendados para `λ`, sensibilidade à degradação e remoção de elementos.
c) O que acontece internamente quando uma Tabela de Hash faz **redimensionamento dinâmico (*Rehashing*)**? Porque não basta copiar os elementos para os mesmos índices de um array maior (`System.arraycopy`)?

**Q3. [Endereçamento Aberto: Sondagem Linear, Quadrática, Hash Duplo e *Tombstones* — Cap. 16.4.2 / Aula 13]**
a) No Endereçamento Aberto, explique a diferença entre **Sondagem Linear**, **Sondagem Quadrática** e **Hash Duplo (*Double Hashing*)**. O que é o problema do **agrupamento primário (*primary clustering*)** na sondagem linear e como é que o **Hash Duplo** o resolve? Que duas condições matemáticas deve cumprir a segunda função de hash `g(k)`?
b) Porque é que numa tabela com Endereçamento Aberto **não podemos simplesmente colocar `null`** na célula ao remover um elemento, sendo necessário um marcador especial de remoção (*lazy deletion* / *tombstone*)?

**Q4. [Traçagem Passo a Passo: Sondagem Linear vs. Hash Duplo — Cap. 16.4.2]**
Considere uma tabela de hash de tamanho primo **`t = 7`** (índices `0 .. 6`) inicialmente vazia, com função primária `f(x) = x mod 7`. Insira pela ordem apresentada as chaves:
`14, 23, 7, 30, 21`
a) Apresente o estado final da tabela usando **Endereçamento Aberto com Sondagem Linear** (`(f(x) + i) mod 7`).
b) Apresente o estado final da tabela usando **Endereçamento Aberto com Hash Duplo**, sendo a função secundária de passo `g(x) = (x mod 5) + 1` (`(f(x) + i · g(x)) mod 7`).

**Q5. [Análise Comparativa de Exame: Tabela de Hash vs. Lista Ordenada / BST]**
Compare o desempenho, vantagens, desvantagens e critérios de escolha (incluindo impacto do tamanho dos dados e tipo de consultas necessárias) entre uma **Tabela de Hash** e uma **Lista Ordenada** (ou **Árvore Binária de Pesquisa equilibrada / AVL**).

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q6. [Implementação de Função de Hash Polinomial para `String`s e Pesquisa com *Tombstones* — Cap. 16.3–16.4]**
a) Escreva em Java uma função de hash adequada para chaves `String` (`public static int hashString(String key, int tableSize)`), explicando porque é um erro grave somar apenas os códigos ASCII dos caracteres sem um multiplicador primo (ex.: `"amor"` vs. `"roma"`).
b) Considere uma tabela de hash com Endereçamento Aberto e Sondagem Linear onde cada posição guarda um objeto `Entrada<K, V>` com campos `K chave`, `V valor` e `boolean removido` (*tombstone*). Escreva em Java o método `public V pesquisar(K chave)` sobre `Entrada<K, V>[] tabela`.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)**
  - **Hashing:** Técnica que transforma diretamente uma chave `k` num índice inteiro de um array (**Tabela de Hash**) através de uma **Função de Hash** `h(k) ∈ {0 .. t-1}`, sem precisar de comparar `k` com outras chaves pelo caminho.
  - **Célula (*Bucket*):** Cada posição/compartimento do array da tabela de hash onde os dados são guardados.
  - **Colisão:** Ocorre quando duas chaves distintas `k₁ != k₂` produzem exatamente o mesmo índice (`h(k₁) == h(k₂)`). Pelo *Problema do Aniversário* (`Cap. 16.2`), as colisões são estatisticamente inevitáveis mesmo com tabelas pouco preenchidas.
  - **Função de Hash Perfeita:** Função injetiva que mapeia todas as chaves do conjunto sem **nenhuma colisão** (só viável quando todas as chaves possíveis são conhecidas antecipadamente).
  - **Complexidades:** **Caso médio = `O(1)`** para pesquisar, inserir e remover (com boa dispersão e fator de carga controlado); **Pior caso = `O(n)`** (quando todas as `n` chaves colidem no mesmo índice, ou no instante em que ocorre um *rehashing*).
- **b) Métodos de Funções de Hash (`Aula 13`):**
  1. **Divisão:** `h(k) = |k| mod t` (resto da divisão inteira pelo tamanho `t` da tabela).
  2. **Extração:** Usa apenas uma parte dos dígitos/caracteres mais variados da chave.
  3. **Desdobramento (*Folding*):** Parte a chave em blocos de igual tamanho e soma-os — no *Shift Folding* somam-se diretamente os blocos alinhados; no *Boundary/Limit Folding* invertem-se os dígitos dos blocos alternados antes de somar.
  4. **Meio do Quadrado (*Mid-Square*):** Eleva a chave ao quadrado (`k²`) e extrai os dígitos/bits centrais.
- **c) Porquê tamanho `t` primo (longe de potências de 2)?**
  - Se `t` fosse potência de 2 (`2^p`) ou múltiplo de `10`, `k mod t` dependeria **apenas dos últimos bits ou últimos dígitos** de `k`, ignorando o resto da chave e causando imensas colisões sempre que os dados reais tivessem padrões regulares (pares, múltiplos, alinhamentos de memória).
  - Um **`t` primo** não partilha divisores comuns com padrões habituais nas chaves (fazendo todos os dígitos contribuírem para o resto) e, adicionalmente, no **Hash Duplo** garante que qualquer passo `g(k) ∈ {1 .. t-1}` é **coprimo com `t`**, garantindo que a sequência de sondagem consegue visitar todas as `t` células da tabela sem entrar num subciclo curto!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a) Fator de Carga:** **`λ = n / t`** (ou `α`), onde `n` é o número de elementos armazenados e `t` é o número de células (*buckets*) da tabela. Mede o grau de ocupação da tabela: quanto maior `λ`, maior a probabilidade de colisões e o comprimento médio das cadeias/sondagens. Quando `λ` ultrapassa um limiar definido (ex.: `0.75` em `HashMap` / endereçamento aberto), dispara o redimensionamento dinâmico para manter as operações em `O(1)`.
- **b) Encadeamento vs. Endereçamento Aberto:**

| Dimensão | Encadeamento (*Separate Chaining*) | Endereçamento Aberto (*Open Addressing*) |
|---|---|---|
| **Estrutura** | Cada célula do array aponta para uma **lista ligada** dos elementos que colidiram nesse índice | Todos os elementos vivem **diretamente nas células do próprio array**; em colisão procura-se outra célula livre |
| **Fator de Carga `λ`** | Permite **`λ > 1`** (nunca "enche"; recomendado `λ < 10` ou `~0.75–1.0`); degradação suave/linear `1 + λ/2` | Obrigatoriamente **`λ <= 1`** (recomendado **`λ < 0.75` ou `0.8`**); degradação abrupta quando `λ → 1`! |
| **Memória** | Gasta memória extra com objetos nó e referências (`next`), pior localidade de cache | Sem ponteiros extra (excelente cache), mas exige manter pelo menos ~25%–33% do array vazio |
| **Remoção** | Simples e direta na lista ligada (`O(1)` local) | Exige **remoção preguiçosa (*tombstone*)** para não partir cadeias de sondagem |

- **c) *Rehashing* no Redimensionamento Dinâmico:**
  - Aloca-se um novo array maior (tipicamente o próximo número primo `>= 2 * t`), percorre-se toda a tabela antiga e **recalcula-se a função de hash `h_novo(k) = |k| mod t_novo` para cada elemento ativo**, reinserindo-o na nova posição (custo pontual **`O(n)`**, `O(1)` amortizado).
  - **Não se pode usar `System.arraycopy`** porque a função de hash depende do tamanho `t` da tabela (`k mod 7 != k mod 17`): se mantivéssemos os elementos nos índices antigos, uma pesquisa futura calcularia `k mod 17` e procuraria na célula errada, não encontrando o elemento!
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a)**
  - **Sondagem Linear:** Avança sequencialmente de 1 em 1 (`(h(k) + i) mod t`). Sofre de **Agrupamento Primário (*Primary Clustering*)**: chaves que colidem formam blocos contíguos ocupados, e qualquer nova chave que caia *em qualquer ponto* desse bloco aumenta ainda mais o bloco, criando "engarrafamentos" cada vez maiores!
  - **Sondagem Quadrática:** Usa incrementos quadráticos (`h(k) + 1², -1², +2²...` ou `+ i²`), evitando o agrupamento primário, mas chaves com o mesmo `h(k)` inicial ainda seguem exatamente a mesma trajetória (*agrupamento secundário*).
  - **Hash Duplo (*Double Hashing*):** Calcula o tamanho do salto através de uma **segunda função de hash independente `g(k)`** (`(f(k) + i · g(k)) mod t`). Assim, mesmo duas chaves com o **mesmo índice inicial `f(k₁) == f(k₂)`** saltam com passos diferentes `g(k₁) != g(k₂)`, eliminando tanto o agrupamento primário como o secundário!
  - **Duas regras obrigatórias para `g(k)`:** 1) **`g(k)` nunca pode devolver `0`** (senão sondaria sempre o mesmo índice em loop infinito!); 2) **`g(k)` tem de ser coprimo com `t`** (garantido se `t` for primo e `1 <= g(k) < t`).
- **b) Porquê *Tombstones* (*Lazy Deletion*):**
  - Imagine que `k₁` ficou no índice `2`, `k₂` colidiu em `2` e avançou para `3`, e `k₃` colidiu em `2` e `3` e ficou em `4`. Se removermos `k₂` colocando `tabela[3] = null`, quando pesquisarmos `k₃` começamos em `2`, avançamos para `3`, vemos `null` e **concluiríamos erradamente que `k₃` não existe na tabela**! Marcando a posição `3` como `REMOVIDO` (*tombstone*), a pesquisa sabe que deve continuar a sondar até encontrar `k₃` ou uma célula *verdadeiramente virgem (`null`)*, enquanto uma nova inserção pode reaproveitar a célula marcada como `REMOVIDO`.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

Chaves: `14, 23, 7, 30, 21` em `t = 7`, `f(x) = x mod 7`:
- **a) Sondagem Linear (`(f(x) + i) mod 7`):**
  1. `14`: `14 mod 7 = 0` → livre → **`T[0] = 14`**
  2. `23`: `23 mod 7 = 2` → livre → **`T[2] = 23`**
  3. `7`: `7 mod 7 = 0` (colide com `14`!) → `i=1`: `(0 + 1) mod 7 = 1` → livre → **`T[1] = 7`**
  4. `30`: `30 mod 7 = 2` (colide com `23`!) → `i=1`: `(2 + 1) mod 7 = 3` → livre → **`T[3] = 30`**
  5. `21`: `21 mod 7 = 0` (colide em `0` [`14`], `1` [`7`], `2` [`23`], `3` [`30`] — *veja-se o agrupamento primário!*) → `i=4`: **`T[4] = 21`**
  - **Tabela Final (Linear):** **`[0: 14, 1: 7, 2: 23, 3: 30, 4: 21, 5: _, 6: _]`**

- **b) Hash Duplo (`f(x) = x mod 7`, `g(x) = (x mod 5) + 1`):**
  1. `14`: `f(14) = 0` → livre → **`T[0] = 14`**
  2. `23`: `f(23) = 2` → livre → **`T[2] = 23`**
  3. `7`: `f(7) = 0` (colide!) → passo `g(7) = (7 mod 5) + 1 = 3` → `(0 + 1·3) mod 7 = 3` → livre → **`T[3] = 7`**
  4. `30`: `f(30) = 2` (colide!) → passo `g(30) = (30 mod 5) + 1 = 1` → `i=1`: `(2 + 1) mod 7 = 3` (colide com `7`!) → `i=2`: `(2 + 2·1) mod 7 = 4` → livre → **`T[4] = 30`**
  5. `21`: `f(21) = 0` (colide!) → passo `g(21) = (21 mod 5) + 1 = 2` → `i=1`: `(0 + 2) mod 7 = 2` (ocupado por `23`) → `i=2`: `(0 + 4) mod 7 = 4` (ocupado por `30`) → `i=3`: `(0 + 6) mod 7 = 6` → livre → **`T[6] = 21`**
  - **Tabela Final (Hash Duplo):** **`[0: 14, 1: _, 2: 23, 3: 7, 4: 30, 5: _, 6: 21]`**
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **Pesquisa, Inserção e Remoção exata por chave:**
  - **Tabela de Hash:** **`O(1)` no caso médio** (`O(n)` no pior caso raro). É imbatível quando precisamos apenas de pesquisas exatas rápidas por chave única (ex.: procurar veículo pela matrícula, dicionários, caches) sobre grandes volumes de dados.
  - **Lista Ordenada:** Pesquisa `O(log n)` (em array com pesquisa binária) ou `O(n)` (em lista ligada), mas **inserção e remoção custam `O(n)`**! Só compensa para conjuntos de dados **muito pequenos** (simplicidade e zero desperdício de *buckets* vazios) ou dados estáticos raramente alterados.
  - **BST Equilibrada (AVL):** Pesquisa, inserção e remoção em **`O(log n)` garantido no pior caso**.
- **Limitação fatal das Tabelas de Hash (quando escolher Lista Ordenada / AVL):** As Tabelas de Hash **destroem a relação de ordem entre chaves**! Não suportam eficientemente listar elementos por ordem alfabética/numérica (exigiria ordenar `O(n log n)`), nem encontrar mínimo/máximo em `O(1)`/`O(log n)`, nem pesquisas por intervalo (*range queries*, ex.: *"todos os contactos entre M e P"*). Sempre que a ordem dos elementos for necessária, deve escolher-se uma **BST equilibrada (AVL)** (ou Lista Ordenada se o volume for pequeno/estático).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

- **a) Função de Hash Polinomial para `String` (Cap. 16.3):**
  - Se somássemos apenas os códigos ASCII (`'a' + 'm' + 'o' + 'r'`), todos os **anagramas** (`"amor"`, `"roma"`, `"ramo"`, `"mora"`) teriam exatamente a mesma soma e colidiriam sempre, além de produzir somas pequenas que não cobrem tabelas grandes! Multiplicar o acumulado por um primo (`151` nos Apontamentos, ou `31` no Java) faz a **posição de cada carácter pesar**, evitando colisões entre anagramas:
```java
public static int hashString(String key, int tableSize) {
    int result = 0;
    for (int i = 0; i < key.length(); i++) {
        result = (result * 151 + key.charAt(i)) % tableSize;
    }
    return result;
}
```
- **b) Pesquisa em Endereçamento Aberto (Sondagem Linear) com *Tombstones*:**
```java
public V pesquisar(K chave) {
    int t = tabela.length;
    int inicio = Math.abs(chave.hashCode()) % t;

    for (int i = 0; i < t; i++) {
        int idx = (inicio + i) % t;
        Entrada<K, V> celula = tabela[idx];

        if (celula == null) {
            // Célula nunca ocupada -> a chave não existe de certeza!
            return null;
        }
        if (!celula.removido && celula.chave.equals(chave)) {
            // Encontrou entrada ativa!
            return celula.valor;
        }
        // Se celula.removido == true (tombstone) ou é outra chave, continua a sondar!
    }
    return null; // Percorreu toda a tabela sem encontrar
}
```
</details>
