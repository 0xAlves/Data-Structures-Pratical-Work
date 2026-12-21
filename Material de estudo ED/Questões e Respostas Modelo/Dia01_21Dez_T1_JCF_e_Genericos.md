# Dia 1 (21 dez) — Tema 1: Plataforma de Coleções do Java (JCF) e Genéricos

**Fontes do material:** `Apontamentos_ED_CAP1_2.pdf` (Cap. 1 e 2) | `2024.ED.Aula01.pdf` | `ED.FP01.pdf` | `Resumo_Nei.md`

---

## Parte 1 — Enunciados (Tenta responder antes de abrir as soluções!)

### Grupo I — Componente Teórica (foco 14 valores)

**Q1. [JCF e Hierarquia — Apontamentos Cap. 1 / Resumo]**
a) Que estruturas de agrupamento existiam no Java antes do JDK 1.2 e quais as principais vantagens introduzidas pela *Java Collections Framework* (JCF)?
b) Explique porque é que a interface `Map` faz parte da plataforma de coleções do Java mas **não** herda da interface `Collection` (nem de `Iterable`).
c) Distinga `Interface`, `Classe Abstrata` e `Classe Concreta` no desenho de coleções.

**Q2. [Genéricos e *Type Erasure* — Cap. 2 / Aula 01]**
a) Que problema prático ocorria quando se guardavam objetos numa coleção não genérica baseada em `Object` (pré-Java 5)? Dê um exemplo do erro que surgia em *runtime*.
b) O que é a **Eliminação de Tipo** (*Type Erasure*) em Java e que consequências práticas tem (por exemplo, porque não podemos escrever `new T()` nem `new T[100]`, nem usar tipos primitivos como `Box<int>`)?

**Q3. [Covariância em Arrays vs. Invariância em Genéricos — Ficha FP01 Parte II Ex. 2 e 3]**
Compare os dois fragmentos seguintes (assumindo `Point extends Object`):
- **Fragmento A (Arrays):**
  ```java
  Point[] a = new Point[10];
  Object[] b = a;
  b[0] = "Texto";
  ```
- **Fragmento B (Genéricos):**
  ```java
  ArrayList<Point> a = new ArrayList<Point>();
  ArrayList<Object> b = a;
  ```
Qual deles compila? Qual falha em tempo de compilação e qual lança exceção em tempo de execução (e que exceção)? Justifique o motivo desta decisão no Java.

**Q4. [Limites (*Bounds*) e *Wildcards* — Cap. 2.5–2.7 / Aula 01]**
a) Qual a diferença entre um limite superior (`<? extends Number>`), um limite inferior (`<? super Integer>`) e um *wildcard* ilimitado (`<?>`)?
b) Porque é que o compilador proíbe fazer `list.add(10)` numa variável declarada como `List<? extends Number> list`?
c) Na declaração de múltiplos limites `<T extends Number & Comparable<T>>`, que regra sintática é obrigatória quanto à ordem de `Number` e `Comparable`?

**Q5. [`Comparable` vs. `Iterable` — Resumo / Cap. 1 e 8]**
Distinga a finalidade e o método principal das interfaces `Comparable<T>` e `Iterable<T>` do Java.

---

### Grupo II — Componente Prática / Código Java (foco 6 valores)

**Q6. [Instanciação de Arrays Genéricos e `Comparable` — Cap. 2.10 / Aula 01]**
Escreva em Java uma classe genérica `ParOrdenado<T extends Comparable<T>>` que guarde dois elementos (`primeiro` e `segundo`) do tipo `T`, garantindo no construtor que `primeiro <= segundo` (usando `compareTo`). Inclua um método `boolean elementosIguais()` e um método estático genérico `<E> void trocarEmArray(E[] arr, int i, int j)` que troque dois elementos num array.

**Q7. [Criação de Array Interno numa Estrutura Genérica — Cap. 2.10 / `ArrayStack.java`]**
Numa estrutura de dados genérica baseada em array (ex.: `CaixaArray<T>`), como se declara e instancia corretamente em Java um array interno de capacidade `cap` sem erro de compilação? Escreva o construtor.

---

## Parte 2 — Respostas Modelo

<details>
<summary><strong>Ver Resposta Modelo — Q1</strong></summary>

- **a)** Antes do JDK 1.2 existiam apenas `Arrays`, `Vector` e `Hashtable`, sem uma interface comum consistente. A JCF introduziu:
  1. **API consistente e unificada** (operações padronizadas entre listas, conjuntos, filas);
  2. **Redução do esforço de programação** (foco na lógica da aplicação em vez de reimplementar estruturas base e facilitar interoperabilidade entre APIs);
  3. **Aumento de desempenho e qualidade** (implementações otimizadas e testadas para estruturas dinâmicas).
- **b)** `Collection<E>` modela um agrupamento de **elementos individuais** (`add(E)`, `iterator()`), enquanto `Map<K, V>` modela **associações chave–valor** (`put(K, V)`, `get(K)`). Como um par `(chave, valor)` não é um elemento único compatível com o contrato semântico de `Collection`, `Map` forma uma hierarquia paralela (oferecendo vistas `keySet()`, `values()` e `entrySet()` que, essas sim, são `Collection`/`Set`).
- **c)**
  - **Interface:** Define apenas o **contrato** (assinaturas dos métodos do ADT, sem estado/atributos de instância). Não pode ser instanciada.
  - **Classe Abstrata:** Implementa parcialmente uma interface (partilhando atributos e métodos comuns, como `count` e `isEmpty()` em `ArrayList<T>`), deixando métodos específicos abstratos (`add`). Não pode ser instanciada diretamente.
  - **Classe Concreta:** Implementa todos os métodos (ex.: `ArrayOrderedList<T>`) e pode ser instanciada com `new`.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q2</strong></summary>

- **a)** Sem genéricos, a coleção armazenava referências `Object`, obrigando a *downcasts* explícitos ao recuperar elementos (ex.: `String s = (String) lista.get(0);`). Se alguém inserisse acidentalmente um `Integer` nessa coleção, o compilador **não detetava o erro**, ocorrendo uma **`ClassCastException` em tempo de execução (*runtime*)**.
- **b)** **Eliminação de Tipo (*Type Erasure*)** é o processo pelo qual o compilador Java verifica os tipos genéricos em tempo de compilação e, de seguida, **apaga os parâmetros de tipo** no *bytecode*, substituindo `T` por `Object` (ou pelo seu primeiro limite superior, ex.: `Number` em `<T extends Number>`) e inserindo *casts* automáticos seguros.
  - **Consequências:**
    1. Em *runtime* não existe informação sobre `T`, logo **não é possível fazer `new T()` nem `new T[100]`** (arrays exigem conhecer o tipo concreto dos elementos em *runtime*).
    2. **Não aceita tipos primitivos** (`int`, `double`), pois após o *erasure* tudo é tratado como referência `Object`; usam-se *wrapper classes* (`Integer`, `Double`) com *autoboxing* e *unboxing* automáticos.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q3</strong></summary>

- **Fragmento A (Arrays — Covariantes):** **Compila sem erros**, porque em Java `Point[]` é considerado subtipo de `Object[]` (covariância). Contudo, em **tempo de execução**, a instrução `b[0] = "Texto";` lança **`ArrayStoreException`**, porque o objeto array real em memória sabe que só aceita instâncias de `Point`.
- **Fragmento B (Genéricos — Invariantes):** **Falha logo em tempo de compilação** na linha `ArrayList<Object> b = a;` (*incompatible types*). `ArrayList<Point>` **não é** subtipo de `ArrayList<Object>`.
- **Justificação:** Devido ao *Type Erasure*, em *runtime* um `ArrayList` guarda apenas `Object[]` e não conseguiria lançar `ArrayStoreException` no momento da inserção; se `b = a` fosse permitido, poderíamos fazer `b.add("Texto")` sem erro e só mais tarde rebentaria com `ClassCastException` ao ler de `a`, destruindo a segurança de tipos em tempo de compilação que é o principal objetivo dos Genéricos.
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q4</strong></summary>

- **a)**
  - `<? extends Number>` (**Limite superior**): aceita coleções parametrizadas com `Number` ou qualquer **subclasse** de `Number` (`Integer`, `Double`, `Float`). Ideal para **ler/consumir** números.
  - `<? super Integer>` (**Limite inferior**): aceita coleções parametrizadas com `Integer` ou qualquer **superclasse** de `Integer` (`Number`, `Object`). Ideal para **inserir/escrever** objetos `Integer`.
  - `<?>` (**Ilimitado**): aceita qualquer tipo `List<T>` quando o método apenas usa operações independentes de `T` (ex.: `size()`, `Object` `toString()`).
- **b)** Porque `List<? extends Number>` pode estar a apontar em *runtime* para um `ArrayList<Double>`. Se o compilador permitisse `list.add(10)` (um `Integer`), estaria a inserir um `Integer` numa lista de `Double`! Por isso, numa coleção `<? extends ...>` apenas é permitido adicionar `null`.
- **c)** Se um dos limites for uma **classe** (como `Number`) e os outros forem **interfaces** (como `Comparable`), **a classe tem obrigatoriamente de aparecer em primeiro lugar** após `extends`, seguida das interfaces separadas por `&` (já que o Java só suporta herança simples de classes).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q5</strong></summary>

- **`Comparable<T>`** (`java.lang`): Implementada pelos **elementos** que possuem uma ordem natural intrínseca. Define o método **`int compareTo(T outro)`**, que devolve um inteiro negativo (`< 0`) se `this < outro`, `0` se `this == outro`, ou positivo (`> 0`) se `this > outro`. Essencial em `OrderedList`, `BinarySearchTree`, `Heap` e algoritmos de pesquisa/ordenação.
- **`Iterable<T>`** (`java.lang`): Implementada pelas **coleções/estruturas de dados** que podem ser percorridas elemento a elemento (e usadas num ciclo `for-each`). Define o método **`Iterator<T> iterator()`**, que devolve um objeto `Iterator<T>` (`hasNext()`, `next()`, `remove()`).
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q6</strong></summary>

```java
public class ParOrdenado<T extends Comparable<T>> {
    private T primeiro;
    private T segundo;

    public ParOrdenado(T a, T b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Os elementos não podem ser null.");
        }
        if (a.compareTo(b) <= 0) {
            this.primeiro = a;
            this.segundo = b;
        } else {
            this.primeiro = b;
            this.segundo = a;
        }
    }

    public T getPrimeiro() {
        return primeiro;
    }

    public T getSegundo() {
        return segundo;
    }

    public boolean elementosIguais() {
        return primeiro.compareTo(segundo) == 0; // ou primeiro.equals(segundo)
    }

    public static <E> void trocarEmArray(E[] arr, int i, int j) {
        E temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
```
</details>

<details>
<summary><strong>Ver Resposta Modelo — Q7</strong></summary>

Como `new T[cap]` não compila devido ao *Type Erasure*, instancia-se um array de `Object[]` e faz-se um *cast* explícito para `(T[])`:

```java
public class CaixaArray<T> {
    private static final int DEFAULT_CAPACITY = 100;
    private T[] elementos;
    private int count;

    @SuppressWarnings("unchecked")
    public CaixaArray(int cap) {
        this.elementos = (T[]) (new Object[cap]);
        this.count = 0;
    }

    public CaixaArray() {
        this(DEFAULT_CAPACITY);
    }
}
```
*(Nota: se `T` tivesse um limite superior como `<T extends Comparable<T>>`, o array teria de ser instanciado como `(T[]) (new Comparable[cap])` porque após o Type Erasure o tipo de `elementos` passa a ser `Comparable[]` e não `Object[]`!)*
</details>
