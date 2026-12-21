# Dia 3 (23 dez) — Tema 7: Recursividade

**Fontes do material:** `Apontamentos_ED_CAP9.pdf` (Cap. 9) | `2024.ED.Aula07.pdf` | `ED.FP07.pdf` | Exames `EN 14/15` Q2, `EN 15/16` Q3

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica e Traçagem (foco 14 valores)

**Q1. [Fundamentos e Perguntas Reais de Exame — `EN 14/15` Q2 e `EN 15/16` Q3 / FP07 Parte II]**
a) Quais são as duas componentes obrigatórias de qualquer definição ou método recursivo válido? O que acontece se uma delas falhar?
b) Distinga **recursividade direta** de **recursividade indireta**.
c) **[`EN 15/16` Q3]** Que estrutura de dados é usada internamente pelo sistema/JVM para suportar a execução da recursividade e o que é guardado nela em cada chamada?
d) **[`EN 14/15` Q2]** Uma **estrutura de dados** pode ser definida de forma recursiva? Que cuidados há a ter e apresente um exemplo concreto.

**Q2. [Recursividade vs. Iteração e Árvore de Chamadas de Fibonacci — Cap. 9.2 / FP07 Parte II Ex. 2]**
a) Devemos usar sempre recursividade para resolver problemas? Compare soluções recursivas e iterativas quanto a legibilidade, consumo de memória e sobrecarga (*overhead*) de execução, indicando os riscos do uso excessivo de recursividade.
b) Apresente a **árvore de chamadas recursivas** de `fib(4)` para a definição clássica `fib(n) = fib(n-1) + fib(n-2)` (com casos base `fib(0) = 0, fib(1) = 1` ou `fib(1) = 1, fib(2) = 1` — indique a convenção escolhida) e explique porque é que esta versão recursiva ingénua é altamente ineficiente (`O(2ⁿ)`).

**Q3. [Problema das Torres de Hanói — Cap. 9.4 / Aula 07 / FP07 Parte I Ex. 3]**
a) Explique a estratégia recursiva para mover `N` discos da torre `Origem` para a torre `Destino` usando a torre `Auxiliar`, respeitando as regras das Torres de Hanói.
b) Porque é que a solução recursiva das Torres de Hanói é muito mais elegante e simples de compreender do que uma solução iterativa?
c) Quantos movimentos de discos são executados para `N = 3` (liste-os!) e qual é a fórmula exata e a complexidade assintótica `Big-O` para `N` discos?

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q4. [Substituição e Impressão Inversa Recursiva em Lista Simplesmente Ligada — Ficha FP07 Parte I Ex. 1 e Parte II Ex. 4]**
Considere uma lista simplesmente ligada com atributo `LinearNode<T> front`:
a) Escreva um método público `public void replace(T existingElement, T newElement)` (e o respetivo método auxiliar privado recursivo) que substitui todas as ocorrências de `existingElement` por `newElement` sem usar ciclos `while`/`for`.
b) Escreva um método recursivo `private void printReverse(LinearNode<T> node)` que imprime os elementos de uma **lista simplesmente ligada** do **último para o primeiro**, explicando porque funciona sem ponteiros `previous`.

**Q5. [Inversão e Remoção Recursiva *In-Place* numa Lista Simplesmente Ligada — Ficha FP07 Parte II Ex. 5 / Padrão Clássico de Exame]**
Dada a classe `LinearNode<T>` (`getElement()`, `getNext()`, `setNext(...)`):
a) Escreva um método recursivo `private LinearNode<T> inverterLista(LinearNode<T> head)` que inverte *in-place* as ligações `next` de uma lista simplesmente ligada e devolve a nova cabeça.
b) Escreva um método recursivo `private LinearNode<T> removerPrimeiraOcorrencia(LinearNode<T> node, T target)` que remove apenas a **primeira ocorrência** de `target` na lista ligada iniciada em `node` e devolve a cabeça da lista resultante.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)**
  1. **Caso Base (condição de paragem):** Pelo menos um caso simples resolvido diretamente **sem** nova chamada recursiva.
  2. **Parte / Passo Recursivo:** A função chama-se a si própria com argumentos que **convergem/progridem estritamente em direção ao caso base** (ex.: `n - 1`, `node.getNext()`).
  - Se faltar o caso base ou se o passo recursivo não convergir para ele, ocorre **recursão infinita**, esgotando a memória da pilha de execução e lançando **`StackOverflowError`**.
- **b)** Na **recursividade direta**, um método `m1` chama diretamente `m1`. Na **recursividade indireta** (ou mútua), `m1` chama outro método `m2` (que pode chamar `m3`...), acabando a cadeia por voltar a chamar `m1` (`m1 → m2 → m1`).
- **c) [`EN 15/16` Q3]** A estrutura de dados usada internamente pela JVM/CPU para executar a recursividade é uma **Pilha (`Stack` — a *Call Stack* ou Pilha de Execução)**. Em cada invocação é empilhado (`push`) um **registo de ativação (*stack frame*)** com os parâmetros da chamada, variáveis locais e endereço de retorno; quando a chamada atinge o caso base e retorna, o seu *frame* é desempilhado (`pop`), retomando a execução da chamada anterior pela ordem LIFO exata.
- **d) [`EN 14/15` Q2]** **Sim**, muitas estruturas de dados têm definição naturalmente recursiva.
  - *Exemplos:* Uma **Lista Ligada** é vazia (`null`) ou um nó seguido de uma Lista Ligada (`LinearNode` com referência `LinearNode<T> next`); uma **Árvore Binária** é vazia (`null`) ou um nó raiz ligado a duas Árvores Binárias (subárvore esquerda e subárvore direita).
  - *Cuidados a ter:* Garantir sempre a existência da referência terminal `null` (caso base estrutural) e **evitar referências circulares involuntárias** (ciclos), que provocariam loops/recursão infinita e `StackOverflowError` ao percorrer a estrutura.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a)** **Não** se deve usar sempre recursividade.
  - *Vantagens da recursividade:* Código muito mais claro, conciso e natural em estruturas recursivas (árvores, grafos DFS) e algoritmos de Divisão e Conquista (`MergeSort`, `QuickSort`, Torres de Hanói).
  - *Desvantagens e riscos do uso excessivo:*
    1. **Consumo de memória espacial `O(profundidade)` na *Call Stack***, podendo causar **`StackOverflowError`** para inputs grandes (ex.: percorrer recursivamente uma lista ligada com 100.000 nós, onde um ciclo `while` gastaria `O(1)` memória!);
    2. **Sobrecarga temporal (*overhead*)** de criação e destruição de *stack frames*;
    3. **Recálculo exponencial de subproblemas repetidos** quando as chamadas se sobrepõem (como em Fibonacci recursivo simples).
- **b) Árvore de chamadas de `fib(4)`** (convenção `fib(0) = 0, fib(1) = 1`, logo sequência `0, 1, 1, 2, 3, 5...`):
  ```text
                fib(4) = 3
               /          \
         fib(3) = 2      fib(2) = 1
          /      \        /      \
     fib(2)=1  fib(1)=1 fib(1)=1 fib(0)=0
      /    \
  fib(1)=1 fib(0)=0
  ```
  *(Se usar a convenção dos Apontamentos `fib(1) = 1, fib(2) = 1`, para `fib(5) = 5` obtém-se exatamente a mesma árvore deslocada de +1 nos argumentos: `fib(5) -> fib(4) + fib(3)`, onde `fib(3)` é calculado 2 vezes e `fib(2)` 3 vezes).*
  - **Porquê `O(2ⁿ)`:** Como os ramos recalculam repetidamente os mesmos valores (`fib(2)` é calculado do zero em ambos os lados!) em vez de os reutilizar, o número de chamadas duplica aproximadamente a cada unidade de `n` (**`O(2ⁿ)`**), enquanto uma versão iterativa calcula `fib(n)` em tempo **`O(n)`** e espaço **`O(1)`**.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **a) Estratégia recursiva para `moveTower(N, Origem, Destino, Auxiliar)`:**
  - **Caso base (`N == 1`):** Mover diretamente o único disco de `Origem` para `Destino`.
  - **Caso recursivo (`N > 1`):**
    1. Mover recursivamente a sub-torre de `N - 1` discos de `Origem` para `Auxiliar` (usando `Destino` como apoio);
    2. Mover o maior disco (`1` disco da base) de `Origem` para `Destino`;
    3. Mover recursivamente os `N - 1` discos de `Auxiliar` para `Destino` (usando `Origem` como apoio).
- **b)** Porque a recursividade abstrai os `N - 1` discos superiores como um único subproblema idêntico mais pequeno, utilizando implicitamente a *Call Stack* para recordar todos os estados intermédios; numa versão iterativa seria necessário gerir explicitamente uma pilha ou regras modulares de paridade muito menos intuitivas.
- **c) Para `N = 3` discos (`A` = Origem, `C` = Destino, `B` = Auxiliar) — `2³ - 1 = 7` movimentos:**
  1. Disco 1: `A → C`
  2. Disco 2: `A → B`
  3. Disco 1: `C → B` *(2 discos em B)*
  4. Disco 3: `A → C` *(maior disco no destino!)*
  5. Disco 1: `B → A`
  6. Disco 2: `B → C`
  7. Disco 1: `A → C`
  - **Fórmula geral:** `T(N) = 2·T(N - 1) + 1 = 2ᴺ - 1` movimentos → **Complexidade `O(2ⁿ)`** (exponencial).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a) `replace` recursivo:**
```java
public void replace(T existingElement, T newElement) {
    replaceRec(this.front, existingElement, newElement);
}

private void replaceRec(LinearNode<T> current, T existingElement, T newElement) {
    // Caso base: fim da lista
    if (current == null) {
        return;
    }
    if (existingElement.equals(current.getElement())) {
        current.setElement(newElement);
    }
    // Passo recursivo: avançar para o resto da lista
    replaceRec(current.getNext(), existingElement, newElement);
}
```
- **b) `printReverse` recursivo em lista simplesmente ligada:**
```java
private void printReverse(LinearNode<T> node) {
    if (node == null) {
        return; // Caso base
    }
    printReverse(node.getNext());          // 1.º Mergulha até ao fim da lista
    System.out.println(node.getElement()); // 2.º Imprime no regresso (desempilhamento LIFO)!
}
```
*Explicação:* Como o `println` é colocado **depois** da chamada recursiva, as chamadas são empilhadas na *Call Stack* até chegar ao último nó e só imprimem durante o retorno (ordem LIFO), simulando uma travessia de trás para a frente sem ponteiros `previous` (custo `O(n)` tempo e `O(n)` espaço na *Call Stack*).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **a) Inversão recursiva *in-place* de lista simplesmente ligada:**
```java
private LinearNode<T> inverterLista(LinearNode<T> head) {
    // Caso base: lista vazia ou com 1 só nó já está invertida
    if (head == null || head.getNext() == null) {
        return head;
    }

    // Inverte recursivamente a sublista a partir do 2.º nó
    LinearNode<T> novaCabeca = inverterLista(head.getNext());

    // O nó que vinha a seguir a head (head.getNext()) é agora o último da sublista invertida:
    // fazemo-lo apontar de volta para head!
    head.getNext().setNext(head);
    head.setNext(null); // head passa a ser a nova cauda

    return novaCabeca;
}
```
- **b) Remoção recursiva da primeira ocorrência:**
```java
private LinearNode<T> removerPrimeiraOcorrencia(LinearNode<T> node, T target) {
    // Caso base 1: chegou ao fim sem encontrar
    if (node == null) {
        return null;
    }

    // Caso base 2: encontrou o elemento neste nó -> salta este nó devolvendo node.getNext()!
    // (Não faz nova chamada recursiva porque só queremos remover a 1.ª ocorrência)
    if (target.equals(node.getElement())) {
        return node.getNext();
    }

    // Passo recursivo: mantém o nó atual e atualiza o seu next com o resultado da remoção no resto
    node.setNext(removerPrimeiraOcorrencia(node.getNext(), target));
    return node;
}
```
</details>
