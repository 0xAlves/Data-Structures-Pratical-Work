# Resolução e Critérios de Correção — Exame Modelo 3

- **Cotação Total:** 20,0 valores (**PARTE 1 [Q1–Q7]: 14,0 val.** | **PARTE 2 [Q1–Q3]: 6,0 val.**)

---

## PARTE 1 (14,0 valores)

### 1. (1,5 valores)
- O ciclo externo `i` executa **`n` vezes**.
- Por cada iteração de `i`, o ciclo `j` executa **`n` vezes**:
  - Em metade das iterações de `j` (`n / 2` vezes, quando `j` é par), corre o ciclo `k` que duplica `k` a cada passo (`1, 2, 4, ..., < n`), realizando **`⌈log₂(n)⌉` operações** → `(n / 2) · log₂(n)`.
  - Na outra metade (`n / 2` vezes, quando `j` é ímpar), executa `1` operação constante → `n / 2`.
- Multiplicando pelas `n` iterações do ciclo externo `i`:
  `T(n) = n · [ (n / 2) log₂(n) + (n / 2) ] = (1/2) n² log₂(n) + (1/2) n²`.
- Retendo o termo dominante e ignorando constantes: **`O(n² log n)`**.

---

### 2. (2,0 valores)
O ADT mais apropriado é uma **Árvore Geral** (*General Tree* / árvore `n`-ária).
- **Justificação:** Uma árvore de pastas e ficheiros possui uma relação estritamente **hierárquica** (cada pasta/ficheiro tem uma única pasta-mãe, exceto a diretoria raiz, sem ciclos) e cada pasta pode conter um **número arbitrário (`0, 1, 2, ..., k`) de subpastas/ficheiros**, o que não caberia diretamente numa árvore binária simples nem numa estrutura linear.

---

### 3. (2,0 valores)
- **a) (1,00 val.)** O nó `15` viola a propriedade de `minHeap` face ao seu filho esquerdo `9` (`15 > 9`). A operação em curso é **`removeMin()`** (a meio da descida *heapifyRemove / sink-down*), pois se fosse uma inserção (`addElement`), o novo elemento teria entrado na última folha da árvore completa (`11`, à esquerda de `7`) e só poderia subir pelo caminho `11 → 7 → 4`, sendo impossível gerar uma violação no ramo esquerdo `15 → 9`.
- **b) (1,00 val.)**
  - **Árvore original antes de `removeMin()`** *(qualquer raiz `< 4`, p. ex. `2`, tendo `15` como antiga 7.ª folha à direita de `7`)*:
    ```text
               2
            /     \
           4       7
          / \     / \
         9  18   11 15
    ```
    *(Ao remover `2`, `15` subiu à raiz e no 1.º passo trocou com o menor filho `4`, dando a árvore do enunciado).*
  - **Árvore final após concluir `removeMin()`** *(`15` troca com o seu menor filho `9`)*:
    ```text
               4
            /     \
           9       7
          / \     /
        15  18   11
    ```

---

### 4. (2,0 valores)
- **Pré-ordem (`Raiz -> Esq -> Dir`):** **`R, G, C, A, K, J, W, Z, Y`** *(0,70 val.)*
- **Em-ordem (`Esq -> Raiz -> Dir`):** **`A, C, G, J, K, R, W, Y, Z`** *(0,65 val.)*
- **Pós-ordem (`Esq -> Dir -> Raiz`):** **`A, C, J, K, G, Y, Z, W, R`** *(0,65 val.)*

---

### 5. (2,5 valores — 1,25 val. por alínea)
Vizinhos ordenados alfabeticamente:
`A:[B, C, G, J]`, `B:[A, D, G, H]`, `C:[A, I]`, `D:[B, F, K]`, `E:[H, I]`, `F:[D, G]`, `G:[A, B, F]`, `H:[B, E, K]`, `I:[C, E]`, `J:[A]`, `K:[D, H]`.

- **a) Travessia em profundidade (`DFS`) a partir de `A`:**
  `A → B → D → F → G` *(vizinhos A, B, F já visitados → backtrack a D)* `→ K → H → E → I → C` *(vizinhos A, I já visitados → backtrack até A)* `→ J`.
  - **Ordem DFS:** **`A, B, D, F, G, K, H, E, I, C, J`**
- **b) Travessia em largura (`BFS`) a partir de `A`:**
  - Nível 0: `A`
  - Nível 1 (de `A`): `B, C, G, J`
  - Nível 2: de `B` entram `D, H`; de `C` entra `I`; de `G` entra `F`; de `J` nada → `D, H, I, F`
  - Nível 3: de `D` entra `K`; de `H` entra `E` → `K, E`
  - **Ordem BFS:** **`A, B, C, G, J, D, H, I, F, K, E`**

---

### 6. (1,5 valores)
Para `|V| = 5` vértices, a MST tem `|V| - 1 = 4` arestas de peso total mínimo sem formar ciclos:
1. `B - C` (peso **`1`**)
2. `A - C` (peso **`2`**)
3. `D - E` (peso **`2`**)
4. `C - D` (peso **`3`**) *(liga `{A, B, C}` a `{D, E}`; notar que `A-B(4)` criaria ciclo `A-B-C`)*
- **Árvore MST:**
  ```text
       A ---(2)--- C ---(3)--- D ---(2)--- E
                   |
                  (1)
                   |
                   B
  ```
- **Peso Total Mínimo:** `1 + 2 + 3 + 2` = **`8`**.

---

### 7. (2,5 valores)
- **a) (0,75 val.) Árvore após inserir `20` antes de rotações:** (`20` entra à direita de `18`)
  ```text
            25
           /  \
         10    35
        /  \
       5   18
             \
             20
  ```
- **b) (1,75 val.) Rotações para restaurar a propriedade AVL:**
  Com `FE = h(dir) - h(esq)`, a raiz `25` fica com **`FE(25) = -2`** e o seu filho esquerdo `10` tem **`FE(10) = +1`** (ziguezague **Esquerda-Direita** → **Rotação Dupla Esquerda-Direita**):
  - **Passo 1 — Rotação Simples à Esquerda no filho esquerdo (`10`):**
    ```text
              25
             /  \
           18    35
          /  \
        10   20
       /
      5
    ```
  - **Passo 2 — Rotação Simples à Direita na raiz (`25`):** (`18` sobe a nova raiz; `25` desce para a direita de `18` e adota `20` como filho esquerdo!)
    ```text
                18
              /    \
            10      25
           /       /  \
          5       20  35
    ```

---

## PARTE 2 (6,0 valores)

### 1) (2,0 valores)
Após `executarNova(a1)`: `historicoUndo = [a1]`, `historicoRedo = []`, `alteracoesAtivas = 1`.
- **a) Estado após `(1)`, `(2)` e `(3)` com o código original:**
  - **`(1)` `desfazer()`:** Retira `a1` de `Undo`, empilha em `Redo`, `a1.podeDesfazer()` é `true`, reverte `a1` (`alteracoesAtivas = 0`), **devolve `true`**. *Estado:* `Undo = []`, `Redo = [a1]`, `alteracoesAtivas = 0`.
  - **`(2)` `executarNova(cp)`:** Aplica `cp` (`alteracoesAtivas = 1`), empilha `cp` em `Undo`, **mas esquece-se de limpar `Redo`!** *Estado:* `Undo = [cp]`, `Redo = [a1]`, `alteracoesAtivas = 1`.
  - **`(3)` `ok = desfazer()`:** Faz `pop()` de `cp` de `Undo` e `push(cp)` para `Redo` **antes** de verificar `cp.podeDesfazer()`! Vê `false` e **devolve `ok = false`**, deixando o *checkpoint* removido de `Undo` e metido em `Redo` por cima do `a1` antigo! *Estado:* `Undo = []`, `Redo = [cp, a1]`, `alteracoesAtivas = 1`.
- **b) Dois erros e regras violadas:**
  1. `executarNova` não esvazia `historicoRedo`, violando *"cada nova ação executada invalida qualquer histórico de Redo anterior"*.
  2. `desfazer` faz `historicoUndo.pop()` e `historicoRedo.push(a)` **antes** de verificar `a.podeDesfazer()`, violando *"se não puder ser desfeita, nada muda nas pilhas"*.
- **c) Correção em Java:**
```java
public void executarNova(Acorde a) throws EmptyCollectionException {
    a.aplicar(this);
    historicoUndo.push(a);
    while (!historicoRedo.isEmpty()) {
        historicoRedo.pop(); // Esvazia histórico Redo obsoleto!
    }
}

public boolean desfazer() throws EmptyCollectionException {
    Acorde a = historicoUndo.peek(); // Consulta topo SEM remover!
    if (!a.podeDesfazer()) {
        return false;                // Nada muda nas pilhas
    }
    historicoUndo.pop();
    a.reverter(this);
    historicoRedo.push(a);
    return true;
}
```
- **d) Estado final após `(3)` com a correção:** `ok = false`, **`historicoUndo = [cp]`**, **`historicoRedo = []` (vazia)** e **`alteracoesAtivas = 1`**.

---

### 2) (2,0 valores)
- **a)** Tem obrigatoriamente de usar **`iteratorInOrder()`** (`Esquerda -> Raiz -> Direita`), pois numa Árvore Binária de Pesquisa todos os menores que cada nó estão à esquerda e os maiores à direita, visitando os elementos por ordem estritamente crescente em `O(n)`.
- **b)** Inserir chaves já ordenadas (`"a1", "a2", "a3"...`) numa BST sem auto-balanceamento cria apenas filhos direitos, gerando uma **árvore degenerada** de altura `n - 1` (equivalente a uma lista ligada) onde inserir, pesquisar e remover degradam de `O(log n)` para **`O(n)`**!
- **c) Complexidade no pior caso:**
  - *Inserir símbolo:* **A (`ArrayOrderedList`) = `O(n)`** (deslocamentos) | **B (`AVL`) = `O(log n)`**.
  - *Verificar se existe:* **A = `O(log n)`** (se usar pesquisa binária no array ordenado; `O(n)` se linear) | **B (`AVL`) = `O(log n)`**.
  - *Listar todos ordenados:* **A = `O(n)`** | **B (`AVL`) = `O(n)`** (travessia *in-order*).
- **d) Escolha:** **Abordagem B (Árvore AVL)**, porque com dezenas de milhares de edições contínuas (inserções e remoções de símbolos), a `ArrayOrderedList` sofre deslocamentos `O(n)` em cada edição, enquanto a Árvore AVL garante inserções, remoções e pesquisas em **`O(log n)` no pior caso** mantendo a listagem ordenada em `O(n)`.

---

### 3) (2,0 valores)
- **a)** O ciclo `for-each` utiliza um `Iterator<Simbolo>` cujo `expectedModCount` foi inicializado com o `modCount` da lista. Ao chamar `tabelaSimbolos.remove(s)` diretamente no 2.º símbolo, a lista incrementa `modCount++` sem atualizar o `expectedModCount` do iterador; logo na transição para o 3.º elemento, `iterator.next()` deteta `modCount != expectedModCount` e lança **`ConcurrentModificationException`** (*fail-fast*).
- **b) Correção em Java:**
```java
public void limparTemporarios() throws ElementNotFoundException, EmptyCollectionException {
    UnorderedListADT<Simbolo> aRemover = new ArrayUnorderedList<>();
    for (Simbolo s : tabelaSimbolos) {
        if (s.getLinhaDeclaracao() == 0) {
            aRemover.addToRear(s);
        }
    }
    for (Simbolo s : aRemover) {
        tabelaSimbolos.remove(s); // Remove após terminar a iteração sobre tabelaSimbolos!
    }
}
```
