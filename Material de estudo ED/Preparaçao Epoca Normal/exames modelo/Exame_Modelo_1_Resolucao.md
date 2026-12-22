# Resolução e Critérios de Correção — Exame Modelo 1

- **Cotação Total:** 20,0 valores (**PARTE 1 [Q1–Q7]: 14,0 val.** | **PARTE 2 [Q1–Q3]: 6,0 val.**)

---

## PARTE 1 (14,0 valores)

### 1. (1,5 valores)
Um **Tipo de Dados Abstrato (ADT)** é um modelo matemático/conceptual de uma coleção de dados definido exclusivamente pelo **conjunto de operações** que podem ser realizadas sobre esses dados e pelo seu comportamento (o *quê* faz), ocultando completamente os detalhes de como os dados são representados e manipulados internamente em memória (encapsulamento / separação entre interface e estrutura de dados concreta).

---

### 2. (2,0 valores — 0,40 val. por alínea)
- **a) Encontrar o menor elemento:** **`O(1)`** — a lista está ordenada por ordem crescente e `head` aponta diretamente para o menor elemento.
- **b) Encontrar o maior elemento:** **`O(1)`** — como a lista é **duplamente ligada e circular**, `head.previous` aponta diretamente para o último nó (o maior elemento)!
- **c) Determinar se `e` aparece na lista:** **`O(n)`** — apesar de estar ordenada (permitindo parar cedo quando encontra um valor `> e`), numa lista ligada não há acesso indexado direto para fazer pesquisa binária, exigindo travessia sequencial no caso médio/pior caso.
- **d) Encontrar o elemento mediano:** **`O(n)`** — é necessário avançar `n / 2` ponteiros desde `head` até à posição central.
- **e) Excluir um elemento `e` já localizado (sem o custo de o encontrar):** **`O(1)`** — tendo já a referência para o nó `p`, numa lista duplamente ligada basta religar diretamente `p.previous.next = p.next` e `p.next.previous = p.previous` (ajustando `head` se `p == head`).

---

### 3. (2,0 valores)
O ADT mais apropriado é uma **Tabela de Hash** (ou Dicionário / `Map` implementado sobre Tabela de Hash).
- **Justificação:** Através de uma função de hash aplicada ao código único do medicamento, permite pesquisar, inserir e remover fichas em tempo médio constante **`O(1)`** (mais eficiente que `O(log n)` numa árvore binária de pesquisa equilibrada e `O(n)` numa lista). Como o problema não exige listagens ordenadas nem pesquisas por intervalo, a ausência de ordenação nas tabelas de hash não constitui qualquer desvantagem.

---

### 4. (2,0 valores)
- **Pré-ordem (`Raiz -> Esq -> Dir`):** **`P, F, B, H, G, K, T, Z, W`** *(0,70 val.)*
- **Em-ordem (`Esq -> Raiz -> Dir`):** **`B, F, G, H, K, P, T, W, Z`** *(0,65 val.)*
- **Pós-ordem (`Esq -> Dir -> Raiz`):** **`B, G, K, H, F, W, Z, T, P`** *(0,65 val.)*

---

### 5. (2,0 valores)
- **a) (1,25 val.) Construção passo a passo da `minHeap` com `18, 9, 24, 5, 12, 3, 15`:**
  1. Insere `18`: `[18]`
  2. Insere `9` (esq de `18`) → `9 < 18`, troca com `18`: `[9, 18]`
  3. Insere `24` (dir de `9`) → `24 >= 9`, fica: `[9, 18, 24]`
  4. Insere `5` (esq de `18`) → `5 < 18` (troca) e `5 < 9` (troca): `[5, 9, 24, 18]`
  5. Insere `12` (dir de `9`) → `12 >= 9`, fica: `[5, 9, 24, 18, 12]`
  6. Insere `3` (esq de `24`) → `3 < 24` (troca) e `3 < 5` (troca): `[3, 9, 5, 18, 12, 24]`
  7. Insere `15` (dir de `5`) → `15 >= 5`, fica: **`[3, 9, 5, 18, 12, 24, 15]`**
     ```text
                3
             /     \
            9       5
           / \     / \
         18  12   24  15
     ```
- **b) (0,75 val.) Remoção do menor elemento (`removeMin` — sai `3`):**
  1. Substitui a raiz `3` pela última folha (`15`): `[15, 9, 5, 18, 12, 24]`.
  2. *Sink-down* de `15`: filhos são `9` e `5` → menor filho é **`5`** (`5 < 15`), troca `15` com `5` → `[5, 9, 15, 18, 12, 24]`.
  3. Agora `15` tem apenas o filho esquerdo `24` (`24 >= 15`), logo pára!
     ```text
                5
             /     \
            9       15
           / \     /
         18  12   24
     ```

---

### 6. (2,0 valores — 1,0 val. por alínea)
Vizinhos de saída por ordem alfabética: `A:[B, C, E]`, `B:[D]`, `C:[D, F]`, `D:[G]`, `E:[F]`, `F:[G]`, `G:[]`.
- **a) Travessia em profundidade (`DFS`) a partir de `A`:**
  `A → B → D → G` *(backtrack até `A`)* `→ C` *(D já visitado)* `→ F` *(G já visitado, backtrack até `A`)* `→ E` *(F já visitado)*
  - **Ordem DFS:** **`A, B, D, G, C, F, E`**
- **b) Travessia em largura (`BFS`) a partir de `A`:**
  `A` → fila `[B, C, E]` → de `B` entra `D` `[C, E, D]` → de `C` entra `F` `[E, D, F]` → de `E` (`F` já marcado) → de `D` entra `G` `[F, G]` → `F` → `G`
  - **Ordem BFS:** **`A, B, C, E, D, F, G`**

---

### 7. (2,5 valores)
- **Diagnóstico (0,75 val.):** Usando `FE = h(dir) - h(esq)`, após inserir `36` temos `FE(38) = -1`, `FE(45) = -1` (altura da subárvore direita de `30` sobe para `2`, enquanto a esquerda `15` tem altura `0`), deixando a raiz **`30` desequilibrada com `FE(30) = +2`**. Como `FE(30) = +2` e o seu filho direito `45` tem sinal oposto `FE(45) = -1` (desequilíbrio em ziguezague **Direita-Esquerda**), é necessário efetuar uma **Rotação Dupla Direita-Esquerda** (rotação simples à direita em `45`, seguida de rotação simples à esquerda em `30`).
- **Passo 1 — Rotação Simples à Direita no filho direito (`45`) (0,85 val.):**
  ```text
          30
         /  \
       15    38
            /  \
          36    45
                  \
                  60
  ```
- **Passo 2 — Rotação Simples à Esquerda na raiz (`30`) (0,90 val.):** (`38` sobe a nova raiz; `30` desce para a esquerda de `38` e adota `36` como filho direito!)
  ```text
            38
          /    \
        30      45
       /  \       \
     15   36      60
  ```

---

## PARTE 2 (6,0 valores)

### 1) (2,0 valores)
Após `espera.addElement(d2)` e `espera.addElement(d1)`, a `Min-Heap` tem **`[d1(prio 1), d2(prio 3)]`** (`d1` na raiz), `tempoTotalOcupado = 10`.
- **a) Execução com o código original:**
  - **`(1)` `chamarProximo()`:** Faz `d = espera.removeMin()` (retira `d1` da heap!), vê que `d1.precisaEspecialista() && !especialistaDeServico` é `true`, e **devolve `false`** sem repor `d1`! *Estado:* `espera = [d2]`, `tempoTotalOcupado = 10`.
  - **`(2)` `chamarProximo()`:** Como `d1` desapareceu, agora `removeMin()` retira `d2` (que não precisa de especialista), atende-o (`10 + 15 = 25`), guarda em `atendidos` e **devolve `true`**! *Estado:* `espera = []` (vazia), `tempoTotalOcupado = 25`.
  - **`(3)` `totalEmEspera()`:** **Devolve `0`** (`espera = []`, `tempoTotalOcupado = 25`).
- **b) O que está errado e regra violada:** `espera.removeMin()` remove definitivamente o doente mais urgente da `Min-Heap` **antes** de validar se pode ser atendido. Quando não há especialista, o doente crítico `d1` é perdido do sistema e `d2` passa-lhe à frente, violando a regra *"se não puder avançar, nada muda na sala de espera"*.
- **c) Correção em Java:**
```java
public boolean chamarProximo() throws EmptyCollectionException {
    if (espera.isEmpty()) {
        throw new EmptyCollectionException("Sala de espera vazia");
    }
    Doente d = espera.findMin(); // Consulta a raiz em O(1) SEM remover!
    if (d.precisaEspecialista() && !especialistaDeServico) {
        return false;            // Nada muda na Min-Heap!
    }
    espera.removeMin();          // Só remove agora que pode ser atendido
    tempoTotalOcupado += d.getMinutosAtendimento();
    atendidos.addToRear(d);
    return true;
}
```
- **d) Com a implementação corrigida:**
  - **`(1)` devolve `false`**, **`(2)` devolve `false`** e **`(3)` devolve `2`** (`d1` permanece na raiz da `Min-Heap` e `d2` continua atrás dele; `tempoTotalOcupado = 10`).
  - Para `d2` ser atendido, o hospital tem primeiro de colocar um especialista ao serviço (`especialistaDeServico = true`) e atender `d1` (prioridade `1`), desbloqueando a raiz da `Min-Heap`.

---

### 2) (2,0 valores)
- **a) Algoritmo na Abordagem A:** Cria-se `UnorderedListADT<Doente> resultado = new ArrayUnorderedList<>()` (que serve ela própria de estrutura auxiliar!). Enquanto `!espera.isEmpty()`, faz-se `Doente d = espera.removeMin()` e `resultado.addToRear(d)`. De seguida, percorre-se `resultado` (com o seu iterador) chamando `espera.addElement(d)` para reconstruir a `Min-Heap`, e devolve-se `resultado`. Como foram extraídos por `removeMin()` sucessivos (*Heap Sort*), os doentes aparecem na lista **ordenados por prioridade crescente (`1, 2, 3...`)**!
- **b) Complexidade no pior caso (`n` doentes):**
  - *Registar (`addElement`):* **A = `O(log n)`** | **B = `O(log n)`** (ou `O(n)` se o array interno expandir).
  - *Chamar próximo (`findMin` + `removeMin`):* **A = `O(log n)`** | **B = `O(log n)`**.
  - *Listar (`listar`):* **A = `O(n log n)`** (`n` remoções `O(log n)` + `n` reinserções `O(log n)`) | **B = `O(n)`** (percorre o array da árvore uma vez por nível sem mutar a heap).
- **c) Escolha:** **Abordagem B**, porque atualizar o ecrã a cada 30 segundos em `O(n)` apenas para leitura (sem destruir e reconstruir a heap em `O(n log n)` nem alterar a ordem interna de elementos empatados) é muito mais eficiente e seguro.

---

### 3) (2,0 valores)
- **a)** O ciclo `for-each` cria um `Iterator<Doente>` com `expectedModCount = modCount`. Quando o 1.º elemento é removido diretamente através de `atendidos.remove(d)`, a lista incrementa `modCount++` sem atualizar `expectedModCount` do iterador. Na iteração seguinte, `it.next()` deteta `modCount != expectedModCount` e lança **`ConcurrentModificationException`** (*fail-fast*)!
- **b) Correção em Java** *(usando `Iterator.remove()` caso suportado, ou recolhendo numa lista auxiliar de alvos a remover depois do ciclo — esta última funciona mesmo quando `Iterator.remove()` lança `UnsupportedOperationException`!)*:
```java
public void apagarDoHistorico(Doente alvo) throws ElementNotFoundException, EmptyCollectionException {
    UnorderedListADT<Doente> paraRemover = new ArrayUnorderedList<>();
    for (Doente d : atendidos) {
        if (d.equals(alvo)) {
            paraRemover.addToRear(d);
        }
    }
    for (Doente d : paraRemover) {
        atendidos.remove(d); // Remove fora da iteração sobre atendidos!
    }
}
```
