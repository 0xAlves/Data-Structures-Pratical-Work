# Exame Modelo 1 — Estruturas de Dados (2026/2027)

- **Unidade Curricular:** Estruturas de Dados (LEI / LSIRC — ESTG / P.Porto)
- **Duração:** 2h 00m | **Observações:** Sem consulta
- **Cotação Total:** 20,0 valores (**PARTE 1: 14,0 valores [Q1–Q7]** | **PARTE 2: 6,0 valores [Q1–Q3]**)

---

## PARTE 1 (14 valores)

### 1. (1,5 valores)
O que entende por **Tipo de Dados Abstrato (ADT)**?

---

### 2. (2,0 valores)
Considere uma **lista ordenada duplamente ligada e circular** em que o elemento à cabeça (`head`) aponta para o menor elemento da lista.
a) Qual é a complexidade assintótica de encontrar o menor elemento da lista?
b) Qual é a complexidade assintótica de encontrar o maior elemento da lista?
c) Qual é a complexidade assintótica de determinar se um dado elemento `e` aparece na lista?
d) Qual é a complexidade assintótica de encontrar o elemento mediano na lista?
e) Qual é a complexidade assintótica de excluir um determinado elemento `e` na lista (sem incluir o custo de encontrá-lo)?

---

### 3. (2,0 valores)
Vamos supor que pretende implementar uma aplicação para uma farmácia hospitalar onde existe a necessidade de pesquisar instantaneamente a ficha de um medicamento através do seu código nacional único (sem necessidade de listar medicamentos por ordem crescente de código). De todos os ADTs que estudámos ao longo do semestre qual seria o mais apropriado? Justifique a sua resposta.

---

### 4. (2,0 valores)
Liste a sequência de nós visitados pelas travessias de **pré-ordem**, **em-ordem** e **pós-ordem** da seguinte árvore binária:
```text
              P
           /     \
          F       T
         / \       \
        B   H       Z
           / \     /
          G   K   W
```

---

### 5. (2,0 valores)
Considere a seguinte lista de elementos:
`18, 9, 24, 5, 12, 3, 15`

a) Segundo a ordem apresentada, construa uma **`minHeap`**. Desenhe cada passo completo da inserção de um elemento.
b) Remova o menor elemento da `minHeap` obtida em a). Desenhe todos os passos até à `minHeap` resultante.

---

### 6. (2,0 valores)
Considere o seguinte **grafo direcionado** (onde todas as arestas apontam de cima para baixo, conforme as setas):
```text
            A
          / | \
         v  v  v
        B   C-->E
        |  / \  |
        v v   v v
         D     F
          \   /
           v v
            G
```
*(Arestas direcionadas exatas: `A→B`, `A→C`, `A→E`, `B→D`, `C→D`, `C→F`, `E→F`, `D→G`, `F→G`).*

a) Liste os nós na ordem em que seriam visitados numa **travessia em profundidade (`DFS`)** do grafo a partir do vértice **`A`**. Ao escolher um nó para explorar a seguir, desempate em favor do menor em ordem alfabética.
b) Liste os nós na ordem em que seriam visitados numa **travessia em largura (`BFS`)** do grafo a partir do vértice **`A`**. Ao escolher um nó para explorar a seguir, desempate em favor do menor em ordem alfabética.

---

### 7. (2,5 valores)
Digamos que a árvore apresentada de seguida foi obtida ao inserir o elemento **`36`** numa **árvore AVL**:
```text
          30
         /  \
       15    45
            /  \
          38    60
         /
       36
```
Sabendo que a árvore resultante não está balanceada, explique o que é necessário fazer e apresente todos os passos das rotações até à árvore resultante.

---

## PARTE 2 (6 valores)

Dois doentes são iguais (`equals`) se tiverem o mesmo identificador. As interfaces das ADT da UC podem ser estendidas, mas não alteradas.

```java
public interface Doente extends Comparable<Doente> {
    String getId();
    int getPrioridade();              // 1 (emergência máxima) a 5 (pouco urgente)
    boolean precisaEspecialista();    // true se exigir médico especialista
    int getMinutosAtendimento();
}

public class TriagemHospitalar {
    private boolean especialistaDeServico;
    private int tempoTotalOcupado;
    private HeapADT<Doente> espera;           // Min-Heap ordenada por compareTo (menor prioridade = mais urgente)
    private UnorderedListADT<Doente> atendidos;

    /** Conta quantos doentes continuam na sala de espera. */
    public int totalEmEspera() { return espera.size(); }
}
```

Os doentes registados entram em `HeapADT<Doente> espera` (`Min-Heap`: `addElement`, `removeMin`, `findMin`, `isEmpty`, `size`), saindo sempre primeiro o de menor valor em `getPrioridade()`.
- Se o doente mais urgente precisar de especialista (`precisaEspecialista() == true`) e **não** houver especialista de serviço (`especialistaDeServico == false`), o atendimento **não pode avançar**: nada muda na sala de espera e o método devolve `false`.
- Caso contrário, o doente é retirado de `espera`, soma-se `getMinutosAtendimento()` a `tempoTotalOcupado`, regista-se em `atendidos` e devolve `true`.

Considere a seguinte implementação de `chamarProximo()`:
```java
public boolean chamarProximo() throws EmptyCollectionException {
    Doente d = espera.removeMin();
    if (d.precisaEspecialista() && !especialistaDeServico) { return false; }
    tempoTotalOcupado += d.getMinutosAtendimento();
    atendidos.addToRear(d);
    return true;
}
```

### 1) (2 valores)
Considere que `especialistaDeServico` é `false`, `tempoTotalOcupado` é `10`, `espera` está vazia e temos dois doentes:
- `d1`: prioridade `1`, `precisaEspecialista() == true`, `20` minutos;
- `d2`: prioridade `3`, `precisaEspecialista() == false`, `15` minutos.

Considere a seguinte sequência:
```java
espera.addElement(d2);
espera.addElement(d1);
boolean ok1 = chamarProximo();   // (1)
boolean ok2 = chamarProximo();   // (2)
int restantes = totalEmEspera(); // (3)
```
a) Indique o valor devolvido em `(1)`, `(2)` e `(3)`, os doentes presentes em `espera` e `tempoTotalOcupado` depois de cada passo.
b) Explique o que está errado em `chamarProximo()` e que regra do enunciado foi violada.
c) Apresente uma correção para `chamarProximo()`.
d) Com a implementação corrigida, o que devolveriam `(1)`, `(2)` e `(3)`? O que teria de acontecer no hospital para `d2` conseguir ser atendido?

---

### 2) (2 valores)
O ecrã da sala de espera precisa de mostrar a lista de todos os doentes em espera sem os perder, considerando duas abordagens:
- **A.** `SalaEsperaADT extends HeapADT<Doente>` acrescenta `UnorderedListADT<Doente> listar()`, implementado apenas com `addElement`, `removeMin`, `isEmpty` e uma estrutura auxiliar.
- **B.** A classe `SalaEspera` usa internamente `ArrayHeap<Doente>` (que herda de `ArrayBinaryTree<Doente>`, dispondo de `iteratorLevelOrder()`), percorrendo os elementos com o iterador sem remover nós.

a) Descreva o algoritmo de `listar()` na abordagem **A** (garantindo que no final todos os doentes voltam a estar em `espera`) e indique por que ordem os doentes aparecem na lista devolvida.
b) Indique a complexidade temporal, no pior caso, de registar um doente, chamar o próximo e `listar()` os `n` doentes em espera, em cada abordagem (**A** e **B**).
c) Sabendo que o ecrã da sala de espera atualiza a listagem a cada 30 segundos, qual das abordagens escolheria? Justifique.

---

### 3) (2 valores)
Para remover do histórico de `atendidos` todos os registos de um dado doente `alvo`, um programador escreveu:
```java
public void apagarDoHistorico(Doente alvo) throws ElementNotFoundException, EmptyCollectionException {
    for (Doente d : atendidos) {
        if (d.equals(alvo)) {
            atendidos.remove(d);
        }
    }
}
```
a) Explique o que acontece em tempo de execução quando `atendidos` tem 3 doentes e o primeiro é igual a `alvo` (referindo o mecanismo interno do iterador que o provoca).
b) Reescreva o método corretamente em Java sem violar as regras de iteração.
