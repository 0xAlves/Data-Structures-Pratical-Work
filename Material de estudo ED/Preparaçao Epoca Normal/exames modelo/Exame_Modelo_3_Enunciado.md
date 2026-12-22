# Exame Modelo 3 — Estruturas de Dados (2026/2027)

- **Unidade Curricular:** Estruturas de Dados (LEI / LSIRC — ESTG / P.Porto)
- **Duração:** 2h 00m | **Observações:** Sem consulta
- **Cotação Total:** 20,0 valores (**PARTE 1: 14,0 valores [Q1–Q7]** | **PARTE 2: 6,0 valores [Q1–Q3]**)

---

## PARTE 1 (14 valores)

### 1. (1,5 valores)
Qual a complexidade assintótica (`Big-O`) para o fragmento de código apresentado de seguida? **Apresentar uma justificação.**
```java
int count = 0;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        if ((j % 2) == 0) {
            for (int k = 1; k < n; k = k * 2) {
                count++;
            }
        } else {
            count++;
        }
    }
}
```

---

### 2. (2,0 valores)
Vamos supor que pretende implementar a hierarquia de pastas e ficheiros de um sistema operativo (onde a raiz contém pastas, cada pasta pode conter um número variável de subpastas e ficheiros, e assim sucessivamente). De todos os ADTs que estudámos ao longo do semestre qual seria o mais apropriado? Justifique a sua resposta.

---

### 3. (2,0 valores)
Considere a seguinte árvore binária completa:
```text
          4
        /   \
      15     7
     /  \   /
    9   18 11
```
a) A árvore representa uma **`minHeap`** que implementa uma fila de prioridade, mas a `minHeap` está num **estado intermédio inconsistente**: está a ser executada no momento uma operação da fila de prioridade, mas a operação ainda não foi concluída. Qual é essa operação? Justifique.
b) Desenhe a árvore original antes do início da operação e a árvore final após a conclusão da operação. Se existirem várias possibilidades, basta escolher uma.

---

### 4. (2,0 valores)
Apresente a travessia **pré-ordem**, **em-ordem** e **pós-ordem** da seguinte árvore binária:
```text
              R
           /     \
          G       W
         / \       \
        C   K       Z
       /   /       /
      A   J       Y
```

---

### 5. (2,5 valores)
Liste a sequência de nós visitados pelas travessias em profundidade e em largura do **grafo não direcionado** apresentado de seguida tendo início no nó **`A`**. Quando existir uma escolha arbitrária a ser feita em qualquer uma das travessias, expanda os nós segundo a **ordem alfabética**:
```text
      F --- G --- A --- J
      |     |   /   \
      D --- B /       C
      |     |         |
      K --- H --- E - I
```
*(Arestas exatas: `A-B`, `A-C`, `A-G`, `A-J`, `B-D`, `B-G`, `B-H`, `C-I`, `D-F`, `D-K`, `E-H`, `E-I`, `F-G`, `H-K`).*

a) Travessia em profundidade (`DFS`)
b) Travessia em largura (`BFS`)

---

### 6. (1,5 valores)
Desenhe a **árvore geradora de custo mínimo (MST)** para o seguinte grafo pesado não direcionado e indique o seu peso total:
```text
          (4)
     A --------- B
     | \       / |
  (2)| (5)  (1)  |(6)
     |   \  /    |
     |    \/     |
     |    /\     |
     |  /    \   |
     C --(3)-- D |
      \         \|
       \---(7)---E
            (D-E: 2)
```
**Grafo com 5 vértices `{A, B, C, D, E}` e arestas pesadas:**
- `A - B : 4` | `A - C : 2` | `A - D : 5`
- `B - C : 1` | `B - E : 6`
- `C - D : 3` | `C - E : 7`
- `D - E : 2`

---

### 7. (2,5 valores)
Considere a seguinte **árvore AVL**:
```text
          25
         /  \
       10    35
      /  \
     5   18
```
Agora suponha que inserimos um novo nó contendo **`20`** nesta árvore.
a) Desenhe a árvore resultante com o novo nó `20` antes de qualquer rotação ser feita para reequilibrar a árvore.
b) Supondo que a árvore resultante em a) ficou desequilibrada, apresente **todos os passos das rotações** que seriam realizadas para restaurar a propriedade AVL, desenhando os diagramas sucessivos das rotações realizadas.

---

## PARTE 2 (6 valores)

Dois símbolos são iguais (`equals`) se tiverem o mesmo nome. As interfaces das ADT da UC podem ser estendidas, mas não alteradas.

```java
public interface Acorde {
    String getId();
    boolean podeDesfazer();     // false se for um marco gravado (checkpoint)
    void aplicar(Editor e);
    void reverter(Editor e);
}

public interface Simbolo extends Comparable<Simbolo> {
    String getNome();           // compareTo ordena alfabeticamente por getNome()
    int getLinhaDeclaracao();
}

public class Editor {
    private int alteracoesAtivas;
    private StackADT<Acorde> historicoUndo;    // toString lista do topo para a base
    private StackADT<Acorde> historicoRedo;    // ações desfeitas disponíveis para refazer
    private OrderedListADT<Simbolo> tabelaSimbolos;
}
```

No `Editor`, cada nova ação executada entra em `historicoUndo` (LIFO: a última ação feita é a primeira a ser desfeita) e **invalida qualquer histórico de *Redo* anterior** (esvaziando `historicoRedo`).
- Em `desfazer()`, se a ação no topo de `historicoUndo` tiver `podeDesfazer() == false` (é um *checkpoint* gravado), **não pode ser desfeita**: nada muda nas pilhas nem em `alteracoesAtivas`, devolvendo `false`.
- Caso contrário, a ação sai de `historicoUndo`, chama `reverter(this)` (que decrementa `alteracoesAtivas` em `1`), passa para `historicoRedo` e devolve `true`.

Considere a seguinte implementação:
```java
public void executarNova(Acorde a) {
    a.aplicar(this); // incrementa alteracoesAtivas em 1
    historicoUndo.push(a);
}

public boolean desfazer() throws EmptyCollectionException {
    Acorde a = historicoUndo.pop();
    historicoRedo.push(a);
    if (!a.podeDesfazer()) { return false; }
    a.reverter(this);
    return true;
}
```

### 1) (2 valores)
Considere `alteracoesAtivas = 0`, `historicoUndo` e `historicoRedo` vazios, uma ação normal `a1` (`podeDesfazer() == true`), um *checkpoint* `cp` (`podeDesfazer() == false`) e outra ação normal `a2` (`podeDesfazer() == true`):
```java
executarNova(a1);
desfazer();                   // (1)
executarNova(cp);             // (2)
boolean ok = desfazer();      // (3)
```
a) Indique, após cada um dos passos `(1)`, `(2)` e `(3)`, o valor devolvido (em `1` e `3`), o `toString` de `historicoUndo`, o `toString` de `historicoRedo` e o valor de `alteracoesAtivas`.
b) Explique os **dois erros** existentes nos métodos `executarNova` e `desfazer` e que regras do enunciado foram violadas.
c) Apresente uma correção em Java para `executarNova` e `desfazer`.
d) Com a implementação corrigida, qual seria o estado de `historicoUndo`, `historicoRedo` e `alteracoesAtivas` no final do passo `(3)`?

---

### 2) (2 valores)
Para implementar o catálogo ordenado de identificadores (`tabelaSimbolos`) onde o IDE pesquisa, insere, remove e lista todos os símbolos por ordem alfabética, considere duas abordagens:
- **A.** Guardar os símbolos numa `ArrayOrderedList<Simbolo>` (implementando `OrderedListADT<Simbolo>`).
- **B.** Guardar os símbolos numa **Árvore AVL** (`BinarySearchTreeADT<Simbolo>` auto-balanceada).

a) Na abordagem **B**, qual dos quatro iteradores de `BinaryTreeADT` (`PreOrder`, `InOrder`, `PostOrder`, `LevelOrder`) tem obrigatoriamente de ser usado para listar os símbolos por ordem alfabética? Justifique.
b) O que aconteceria ao desempenho da abordagem **B** se, em vez de uma Árvore AVL, fosse usada uma `LinkedBinarySearchTree` (BST simples sem rotações) e o utilizador declarasse variáveis por ordem alfabética (`"a1", "a2", "a3", ...`)?
c) Indique a complexidade temporal, no pior caso, de **inserir um símbolo**, **verificar se um símbolo existe** e **listar todos os `n` símbolos por ordem alfabética**, nas abordagens **A** e **B (AVL)**.
d) Para um ficheiro grande com dezenas de milhares de símbolos editados continuamente em tempo real, qual das duas abordagens escolheria? Justifique.

---

### 3) (2 valores)
No final da compilação, pretende-se remover de `OrderedListADT<Simbolo> tabelaSimbolos` todos os símbolos declarados na linha `0` (símbolos temporários gerados pelo compilador). Analise o método:
```java
public void limparTemporarios() throws ElementNotFoundException, EmptyCollectionException {
    for (Simbolo s : tabelaSimbolos) {
        if (s.getLinhaDeclaracao() == 0) {
            tabelaSimbolos.remove(s);
        }
    }
}
```
a) Explique o que acontece ao executar `limparTemporarios()` quando existem 4 símbolos na lista e o segundo tem `getLinhaDeclaracao() == 0`, indicando o mecanismo interno que é acionado.
b) Apresente uma implementação correta para `limparTemporarios()` usando apenas as operações das interfaces ADT da UC.
