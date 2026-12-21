# Dia 1 (21 dez) — Tema 2: Tipos de Dados Abstratos (ADTs) e Análise Assintótica

**Fontes do material:** `Apontamentos_ED_CAP3_4.pdf` (Cap. 3 e 4) | `2024.ED.Aula02.pdf` | `Resumo_Nei.md` | Exames `EN 11/12`, `EN 15/16`, `EN 17/18`

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica (foco 14 valores)

**Q1. [Pergunta de Exame — `EN 15/16` Q1 e `EN 17/18` Q3]**
a) Distinga **Tipo de Dados Abstrato (ADT)** de **Estrutura de Dados**.
b) As interfaces `ListADT`, `StackADT` e `QueueADT` estudadas nas aulas são ADTs. Explique o que isto significa e como o **encapsulamento** beneficia quem utiliza e quem implementa estes ADTs.

**Q2. [Pergunta Clássica Repetida de Exame — `EN 11/12` Q1 / `Resumo_Nei.md`]**
O que são **estruturas de dados lineares** e **estruturas de dados não lineares**? Indique e descreva sucintamente as principais estruturas que conhece em cada categoria.

**Q3. [Análise de Complexidade: Tempo vs. Espaço e Caso Médio vs. Pior Caso — Cap. 4.1–4.2 / Aula 02]**
a) Explique o *trade-off* (compromisso) entre **complexidade de tempo** e **complexidade de espaço**, ilustrando com o exemplo dos slides da operação `size()` numa `Stack` (guardar atributo `int count` vs. contar elementos com pilha auxiliar).
b) Distinga a análise de **pior caso**, **caso médio** e **melhor caso**. Em que contextos é indispensável olhar para o pior caso, e porque é que na prática o caso médio costuma ser muito valorizado?

**Q4. [Notação Assintótica e Funções de Crescimento — Cap. 4.4–4.5]**
a) Defina concisamente as notações assintóticas **Big-O (`O`)**, **Ómega (`Ω`)** e **Theta (`Θ`)**.
b) Determine a complexidade assintótica `Big-O` das seguintes funções de crescimento, justificando pelo termo dominante:
   1. `f1(n) = 15n² + 45n + 120`
   2. `f2(n) = 4n log₂(n) + 200n`
   3. `f3(n) = 5000`
   4. `f4(n) = 2ⁿ + n³`
c) Ordene da mais eficiente (menor crescimento) para a menos eficiente (maior crescimento) para `n` grande: `O(n²)`, `O(1)`, `O(2ⁿ)`, `O(n log n)`, `O(log n)`, `O(n)`, `O(n³)`.

**Q5. [Escolha do ADT Mais Apropriado — Estilo Exame Recente]**
Para cada cenário abaixo, indique qual dos ADTs estudados na UC (`Stack`, `Queue`, `UnorderedList`, `OrderedList`, `BinaryTree` / `GeneralTree`, `BST` / `AVL`, `MinHeap` / `PriorityQueue`, `Graph`, `HashTable`) é o mais adequado e justifique:
a) Gerir a fila de processos à espera de CPU por ordem estrita de chegada, sem prioridades.
b) Implementar a funcionalidade *Undo* (Desfazer) de um editor de texto.
c) Gerir uma sala de urgências hospitalar onde o doente mais grave tem de ser sempre atendido primeiro em tempo `O(1)` de consulta e `O(log n)` de atualização.

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q6. [Análise Assintótica de Fragmentos de Código Java — Cap. 4.6 / Aula 02]**
Determine a complexidade temporal assintótica (`Big-O`) de cada um dos 3 excertos Java seguintes em função de `n`, justificando o número de iterações de cada ciclo:

```java
// Excerto A
int sum = 0;
for (int i = 0; i < n; i++) {
    for (int j = i; j < n; j++) {
        sum++;
    }
}

// Excerto B
int passos = 0;
for (int i = 1; i < n; i = i * 2) {
    for (int j = 0; j < n; j++) {
        passos++;
    }
}

// Excerto C (sabendo que calc(n) executa return n * (n + 1) / 2;)
int total = 0;
for (int i = 0; i < n; i++) {
    total += calc(n);
}
```

**Q7. [Exceções Verificadas nos ADTs do Projeto — `DataStructures/src/datastructures/exceptions`]**
Escreva em Java a interface `ColecaoSimplesADT<T>` (com métodos `adicionar(T elem)`, `remover()` e `isEmpty()`) e a classe de exceção `EmptyCollectionException` tal como usada no projeto da UC.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)**
  - **Tipo de Dados Abstrato (ADT):** É um modelo matemático/conceptual de uma coleção de dados definido exclusivamente pelos valores que pode assumir e pelo **conjunto de operações** sobre esses dados (o *quê* faz e o seu comportamento esperado), independentemente de qualquer linguagem ou representação interna.
  - **Estrutura de Dados:** É a **implementação física e concreta** de um ADT numa linguagem de programação (o *como* é guardado e manipulado em memória, usando arrays contíguos, nós ligados por referências, etc.). Exemplo: `StackADT` é o ADT; `ArrayStack` e `LinkedStack` são duas estruturas de dados distintas que implementam o mesmo ADT.
- **b)** Dizer que `ListADT`, `StackADT` e `QueueADT` são interfaces Java que representam ADTs significa que expõem apenas as assinaturas públicas das operações permitidas. Graças ao **encapsulamento**:
  1. **Proteção da integridade (ocultação de informação):** O código cliente não consegue aceder diretamente ao array interno ou aos nós (`LinearNode`) e violar invariantes (como remover do meio de uma `Stack` ou `Queue`).
  2. **Independência e substituibilidade (polimorfismo):** Podemos trocar `new ArrayStack<>()` por `new LinkedStack<>()` numa variável do tipo `StackADT<T>` sem alterar uma única linha do resto da aplicação.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **Estruturas de Dados Lineares:** Organizam os elementos numa **sequência linear** onde cada elemento (exceto o primeiro e o último) tem um único antecessor e um único sucessor:
  1. **Listas (`Lists`):** Sequências flexíveis que permitem inserção, remoção e consulta em várias posições; dividem-se em **Ordenadas** (ordem intrínseca dos elementos via `Comparable`), **Não Ordenadas** (ordem escolhida pelo cliente: início, fim, após elemento) e **Indexadas** (acesso por índice inteiro).
  2. **Pilhas (`Stacks`):** Seguem a política **LIFO** (*Last-In, First-Out*); inserções (`push`) e remoções (`pop`) ocorrem exclusivamente numa extremidade (`top`), sem operações de pesquisa.
  3. **Filas (`Queues`):** Seguem a política **FIFO** (*First-In, First-Out*); inserções (`enqueue`) ocorrem na traseira (`rear`) e remoções (`dequeue`) na frente (`front`), sem operações de pesquisa.
- **Estruturas de Dados Não Lineares:** Organizam os elementos sem uma ordem sequencial única (um elemento pode ligar-se a vários outros de forma hierárquica, em rede ou por dispersão):
  1. **Árvores Gerais e Árvores Binárias:** Estruturas hierárquicas com um nó **raiz** e subárvores filhas (sem ciclos); numa árvore binária cada nó tem no máximo 2 filhos (esquerdo e direito).
  2. **Árvores Binárias de Pesquisa (`BST`) e `AVL`:** Árvores binárias ordenadas onde subárvore esquerda `< nó <=` subárvore direita, permitindo pesquisa eficiente (`O(log n)` quando equilibradas, como nas AVL).
  3. **Heaps:** Árvores binárias completas com ordenação parcial entre pai e filhos (`MinHeap` ou `MaxHeap`), ideais para implementar **Filas de Prioridade**.
  4. **Grafos (`Graphs` / `Networks`):** Conjunto de vértices ligados por arestas (direcionadas ou não direcionadas, com ou sem pesos) para modelar relações arbitrárias em rede.
  5. **Tabelas de Hash (`Hash Tables`):** Armazenam elementos mapeando chaves diretamente para índices (buckets) através de uma **função de hash**, permitindo acesso médio em `O(1)`.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a)** Frequentemente podemos tornar um algoritmo mais rápido gastando mais memória (ou poupar memória gastando mais tempo de CPU). Exemplo da `Stack` (`Aula 02`):
  - Se **não** guardarmos o atributo `int count` (poupando 4 bytes por instância), calcular `size()` exige desempilhar todos os `n` elementos para uma stack auxiliar contando-os e voltar a empilhá-los: **Tempo `O(n)`**.
  - Se guardarmos um atributo extra `int count` atualizado em cada `push`/`pop`, gastamos `O(1)` memória extra fixa por stack mas `size()` passa a ser instantâneo: **Tempo `O(1)`**. (Outro exemplo clássico são as Tabelas de Hash, que alocam espaço extra com células vazias para atingir pesquisas `O(1)`).
- **b)**
  - **Melhor caso:** Menor custo possível para um input favorável de tamanho `n` (ex.: elemento procurado está na 1.ª posição — `O(1)`). Raramente representativo.
  - **Pior caso:** Limite superior máximo de operações para qualquer input de tamanho `n`. É **indispensável em sistemas críticos / tempo real** (aviação, saúde, segurança contra *Denial-of-Service*), pois dá uma garantia absoluta de que o tempo nunca excederá esse teto.
  - **Caso médio:** Desempenho esperado assumindo uma distribuição típica dos inputs. É geralmente **o mais relevante na prática quotidiana** quando o pior caso é patológico/raro (ex.: `QuickSort` tem pior caso `O(n²)` mas caso médio `O(n log n)` muito rápido; Tabelas de Hash têm pior caso `O(n)` mas caso médio `O(1)`).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a)**
  - **`O(g(n))` (Big-O — Limite Superior Assintótico):** A função `f(n)` não cresce mais depressa do que um múltiplo constante de `g(n)` a partir de um certo `n₀` (`f(n) <= c · g(n)`).
  - **`Ω(g(n))` (Ómega — Limite Inferior Assintótico):** A função `f(n)` cresce pelo menos tão depressa quanto um múltiplo constante de `g(n)` (`f(n) >= c · g(n)`).
  - **`Θ(g(n))` (Theta — Limite Restrito/Exato Assintótico):** `f(n)` é simultaneamente `O(g(n))` e `Ω(g(n))`, crescendo exatamente à mesma ordem que `g(n)`.
- **b)** Ignorando constantes multiplicativas e termos de menor ordem quando `n → ∞`:
  1. `f1(n) = 15n² + 45n + 120` → termo dominante `15n²` → **`O(n²)`**
  2. `f2(n) = 4n log₂(n) + 200n` → como `n log n` cresce mais depressa que `n`, termo dominante `4n log₂(n)` → **`O(n log n)`**
  3. `f3(n) = 5000` → não depende de `n` → **`O(1)`** (constante)
  4. `f4(n) = 2ⁿ + n³` → exponencial domina qualquer polinómio → **`O(2ⁿ)`**
- **c)** Ordem crescente de complexidade (da mais rápida para a mais lenta):
  `O(1)` < `O(log n)` < `O(n)` < `O(n log n)` < `O(n²)` < `O(n³)` < `O(2ⁿ)`
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) `Queue` (`QueueADT`):** Garante política estrita **FIFO** (*First-In, First-Out*) com inserção (`enqueue`) e remoção (`dequeue`) em **`O(1)`**, impedindo acessos ou remoções indevidas a meio da fila.
- **b) `Stack` (`StackADT`):** A última ação realizada pelo utilizador tem de ser a primeira a ser desfeita (**LIFO**), com `push` e `pop` em **`O(1)`**.
- **c) `PriorityQueue` implementada com `Heap` (`MinHeap`/`MaxHeap`):** Permite consultar o elemento de maior prioridade em **`O(1)`** (`findMin`/`findMax`) e inserir novos doentes ou atender o mais urgente em **`O(log n)`** garantido no pior caso (desempatando prioridades iguais por ordem FIFO).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

- **Excerto A — `O(n²)`:**
  - Quando `i = 0`, o ciclo interno executa `n` vezes; quando `i = 1`, `n - 1` vezes; ...; quando `i = n - 1`, `1` vez.
  - Total de iterações = `n + (n - 1) + ... + 1 = n(n + 1)/2 = (1/2)n² + (1/2)n` → **`O(n²)`**.
- **Excerto B — `O(n log n)`:**
  - O ciclo externo multiplica `i` por `2` em cada passo (`1, 2, 4, 8, ..., 2^k < n`), executando **`⌈log₂ n⌉` vezes** (`O(log n)`).
  - Em cada iteração do ciclo externo, o ciclo interno executa `n` vezes (`O(n)`).
  - Produto dos ciclos independentes: `O(log n) × O(n)` = **`O(n log n)`**.
- **Excerto C — `O(n)`:**
  - O método `calc(n)` calcula uma fórmula aritmética direta sem ciclos nem recursão, logo custa **`O(1)`**.
  - O ciclo `for` executa `n` chamadas de custo `O(1)` → `n × O(1)` = **`O(n)`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q7</strong></summary>

```java
public class EmptyCollectionException extends Exception {
    public EmptyCollectionException() {
        super();
    }

    public EmptyCollectionException(String message) {
        super(message);
    }
}

public interface ColecaoSimplesADT<T> {
    public void adicionar(T elem);
    public T remover() throws EmptyCollectionException;
    public boolean isEmpty();
}
```
</details>
