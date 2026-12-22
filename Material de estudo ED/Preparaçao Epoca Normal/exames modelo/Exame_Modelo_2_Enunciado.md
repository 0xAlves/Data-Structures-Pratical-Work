# Exame Modelo 2 — Estruturas de Dados (2026/2027)

- **Unidade Curricular:** Estruturas de Dados (LEI / LSIRC — ESTG / P.Porto)
- **Duração:** 2h 00m | **Observações:** Sem consulta
- **Cotação Total:** 20,0 valores (**PARTE 1: 14,0 valores [Q1–Q7]** | **PARTE 2: 6,0 valores [Q1–Q3]**)

---

## PARTE 1 (14 valores)

### 1. (1,5 valores)
Preencha a seguinte tabela de complexidades assintóticas (`Big-O` no pior caso, sem redimensionamento) para cada uma das estruturas e operações fornecidas. **Deverá copiar a tabela para a folha de resposta.**

| Operação | Lista simplesmente ligada ordenada | `ArrayOrderedList` | Lista duplamente ligada ordenada |
|---|---|---|---|
| Encontrar o menor elemento | | | |
| Encontrar o maior elemento | | | |
| Pesquisar por um determinado elemento | | | |
| Remover um determinado elemento (sem incluir o custo de o encontrar) | | | |
| Inserir um novo elemento mantendo a ordem | | | |

*Nota: Assuma que em todas as estruturas os elementos estão ordenados do mais pequeno para o maior, que na **lista simplesmente ligada ordenada** não existe referência para a cauda (`rear`), e que na **lista duplamente ligada ordenada** existem referências `front` e `rear`.*

---

### 2. (2,0 valores)
Durante as aulas explorámos a ordenação **`Quicksort`**, em que a escolha do elemento partição (pivô) tem muita importância. Suponha que a escolha do elemento partição é realizada escolhendo sempre o primeiro elemento do intervalo:
```java
partitionelement = data[min];
```
Explique em que situações concretas este `Quicksort` exibe a complexidade do pior caso (`O(n²)`), porquê, e como a técnica da **mediana de três** resolve este problema.

---

### 3. (2,0 valores)
Vamos supor que pretende implementar o catálogo de imóveis de uma agência imobiliária, onde novos imóveis são constantemente adicionados e vendidos (removidos), existindo a necessidade frequente de listar todos os imóveis ordenados por preço crescente. De todos os ADTs que estudámos ao longo do semestre qual seria o mais apropriado? Justifique a sua resposta.

---

### 4. (2,0 valores)
Como sabe, numa árvore binária um nó pode ter 0, 1 ou 2 filhos. Nas questões a seguir sobre árvores binárias, a altura de uma árvore é o comprimento (número de arestas) do caminho mais longo. Uma árvore que consiste em apenas um nó tem altura `0`.
a) Qual é o número máximo de nós numa árvore binária de altura `d`?
b) Qual é o número mínimo de nós numa árvore binária de altura `d`?
c) Qual é a altura máxima de uma árvore binária com `n` nós?
d) Qual é a altura mínima de uma árvore binária com `n` nós?

---

### 5. (2,0 valores)
Desenhe uma **árvore binária** com os seus nós corretamente identificados de forma a que tenha simultaneamente as duas seguintes travessias:
- **Pré-ordem:** `M E B K R P D W`
- **Em-ordem:** `B E K M D P R W`

---

### 6. (2,0 valores)
Dada a seguinte **`minHeap`**, desenhe passo a passo a `minHeap` que resultaria após **duas remoções consecutivas** do elemento mínimo (`removeMin()`):
```text
              4
           /     \
          7       11
         / \     /  \
       12   9   16  14
      /  \
    25   19
```

---

### 7. (2,5 valores)
De seguida está uma representação de **lista de adjacências** de um **grafo direcionado**:
- `A -> [ B ] -> [ D ]`
- `B -> [ C ] -> [ E ]`
- `C -> [ A ] -> [ D ]`
- `D -> [ E ]`
- `E -> (null)`

a) Desenhe o grafo direcionado resultante da lista de adjacências apresentada.
b) Outra forma de representar um grafo é através de uma matriz de adjacências. Desenhe a **matriz de adjacências** para este grafo.
c) O que é uma **árvore geradora** (*spanning tree*) de um grafo não direcionado conexo? Dê uma definição precisa.

---

## PARTE 2 (6 valores)

Duas encomendas são iguais (`equals`) se tiverem o mesmo código. As interfaces das ADT da UC podem ser estendidas, mas não alteradas.

```java
public interface Estacao {
    String getCodigo();
}

public interface Encomenda {
    String getCodigo();
    double getPeso();       // em kg
    Estacao getDestino();
}

public class CentroLogistico {
    private Estacao estacaoLocal;
    private double cargaMaximaDrone;
    private QueueADT<Encomenda> filaEnvio;          // FIFO (da frente para o fim no toString)
    private UnorderedListADT<Encomenda> enviadas;
    private NetworkADT<Estacao> redeRotas;          // grafo pesado (distâncias em km)

    /** Devolve o peso total das encomendas ainda na filaEnvio. */
    public double pesoTotalEmFila() { ... }
}
```

As encomendas recebidas entram em `QueueADT<Encomenda> filaEnvio` (`enqueue`, `dequeue`, `first`, `isEmpty`, `size`, `toString`): **a primeira encomenda a chegar tem obrigatoriamente de ser a primeira a ser despachada**.
- Se a encomenda da frente da fila tiver `getPeso() > cargaMaximaDrone`, o drone atual **não a pode levar**: a operação falha (`false`) e **nada muda na fila** (aguardando que chegue um drone de carga pesada).
- Caso contrário, a encomenda sai da fila, é adicionada a `enviadas` e o método devolve `true`.

Considere a seguinte tentativa de implementação:
```java
public boolean despacharProxima() throws EmptyCollectionException {
    Encomenda e = filaEnvio.dequeue();
    if (e.getPeso() > cargaMaximaDrone) {
        filaEnvio.enqueue(e);
        return false;
    }
    enviadas.addToRear(e);
    return true;
}
```

### 1) (2 valores)
Considere `cargaMaximaDrone = 5.0`, `filaEnvio` vazia, a encomenda `e1` (`8.0` kg) e a encomenda `e2` (`3.0` kg), e a seguinte sequência:
```java
filaEnvio.enqueue(e1);
filaEnvio.enqueue(e2);
boolean ok1 = despacharProxima();          // (1)
boolean ok2 = despacharProxima();          // (2)
double pesoRestante = pesoTotalEmFila();   // (3)
```
a) Indique o valor devolvido em `(1)`, `(2)` e `(3)` e o `toString` de `filaEnvio` (da frente para o fim) após cada passo.
b) Explique o que está errado em `despacharProxima()` e que regra do enunciado foi violada.
c) Apresente uma correção para `despacharProxima()`.
d) Com a implementação corrigida, o que devolveriam `(1)`, `(2)` e `(3)`? O que teria de acontecer para `e2` poder ser despachada?

---

### 2) (2 valores)
Considere duas abordagens para implementar `pesoTotalEmFila()` sem perder nenhuma encomenda de `filaEnvio`:
- **A.** Usar apenas as operações da própria `QueueADT<Encomenda>` (`size`, `dequeue`, `enqueue`), rodando os elementos sem criar nenhuma estrutura auxiliar.
- **B.** Desenfileirar todos os elementos de `filaEnvio` para uma `StackADT<Encomenda> aux`, somando os pesos, e depois desempilhar tudo de `aux` fazendo `enqueue` de volta em `filaEnvio`.

a) Escreva ou descreva passo a passo o algoritmo de `pesoTotalEmFila()` na abordagem **A**.
b) Mostre o que aconteceria à `filaEnvio` `[e1, e2, e3]` se usássemos a abordagem **B**, e que consequência isso teria nas regras do centro logístico.
c) Indique a complexidade temporal e espacial extra, no pior caso, de `pesoTotalEmFila()` na abordagem **A** (assumindo `filaEnvio` implementada como `LinkedQueue`).

---

### 3) (2 valores)
Para escolher a rota do drone entre `estacaoLocal` e `e.getDestino()` em `NetworkADT<Estacao> redeRotas`, um colega sugeriu usar `redeRotas.iteratorBFS(estacaoLocal)` em vez de `redeRotas.iteratorShortestPath(estacaoLocal, e.getDestino())` (baseado no algoritmo de Dijkstra).
a) Explique a diferença entre o que a `BFS` minimiza e o que o algoritmo de `Dijkstra` minimiza nesta rede.
b) Apresente um pequeno exemplo com 3 estações (`A`, `B`, `C`) e pesos em km onde a rota escolhida pela `BFS` de `A` a `C` percorre mais quilómetros do que a rota ótima de `Dijkstra`.
