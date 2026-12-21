### Introdução

- O que é uma classe?
    
    > Uma classe é uma estrutura de dados que define operações, dados e estado para um determinado tipo de objeto. Uma classe é usada para criar objetos, que são instâncias da classe. Os objetos fornecem serviços através do uso das operações definidas na classe.
    
- O que é uma classe abstrata?
    
    > Uma classe abstrata é uma classe que contém pelo menos um método abstrato. Um método abstrato é um método que não tem implementação e é definido apenas pelo seu método assinatura, ou seja, o tipo de parâmetros e o tipo de retorno. Esta classe não pode ser instanciada, mas pode ser usada como base para outras classes que herdam dela. Estas classes herdadas devem ter a implementação dos métodos abstratos, para que possam ser instanciadas.
    
- O que é o iterator?
    
    > Iterator é uma interface que fornece um mecanismo padronizado para percorrer uma estrutura de dados sem que seja necessário saber como ela está implementada. A interface Iterator contém os métodos hasNext, next e remove que permitem percorrer a estrutura de dados de forma controlada.
    
- Motivos de extender o iterator do java em vez de criar um
    
    > Utilizamos a interface do Iterator do Java e não uma nossa devido a certas limitações e necessidades extra visto ser necessário mexer com coisas do Java internas
    
- O que é a interface Comparable?
    
    > Interface Comparable é uma interface do Java que deve ser extendida por uma entidade que necessita de ser comparada. A interface Comparable contém o método compareTo() que é usado para comparar dois objetos e retornar um inteiro, que indica se o objeto é maior (1), igual (0) ou menor (-1). Esta interface é usada para ordenar um conjunto de objetos de forma consistente.
    
- O que é a interface Iterable?
    
    > Interface Iterable é uma interface do Java que fornece a capacidade de iterar sobre uma estrutura de dados. Esta interface contém o método iterator(), que retorna um objeto Iterator para permitir a iteração sobre a estrutura de dados. Esta interface também contém o método forEach() que é usado para percorrer os elementos de uma estrutura de dados usando o padrão de programação orientada a função. Esta interface é usada para percorrer as classes que implementam a interface Iterator.
    
- O que são os genéricos e os wildcards do java?
    
    > Genéricos e Wildcards são mecanismos de tipagem existentes no Java que permitem trabalhar com tipos de dados sem especificar o tipo concreto. Os genéricos permitem declarar classes, interfaces e métodos que trabalham com tipos de dados genéricos, enquanto que os wildcards são usados para limitar os tipos de dados que um método, classe ou interface pode aceitar. Os genéricos e wildcards são usados para prevenir erros de runtime e permitem que o compilador remova toda a informação sobre os genéricos ao compilar, deixando apenas a classe que irá receber ou a que limita. Os genéricos não podem ser tipos primitivos e é possível definir limites superiores ou inferiores. É possível por exemplo especificar se tem de extender a interface Comparable.
    
- Estrutura da Coleção do Java
    
    > Inicialmente o Java apenas tinha Arrays e Tabelas de Hash
    
    > Na versão JDK 1.2 foi introduzida uma plataforma de coleções em que oferece uma API consistente que é a que conhecemos atualmente
    
    > A interface Map está presente na plataforma de coleções mas não faz parte da hierarquia das coleções (não extende Collection)
    
    > As restantes coleções extendem a Collection
    
- O que é uma estrutura de dados?
    
    > Uma estrutura de dados é um modo organizado de armazenar e manipular dados de modo a permitir que sejam encontrados, ordenados, filtrados e manipulados de forma eficaz. Existem diferentes estruturas de dados, como listas, árvores, grafos, tabelas hash, matrizes, etc. Estas estruturas podem ser usadas para armazenar diferentes tipos de dados, como inteiros, strings, objetos, etc.
    
- O que são estruturas lineares e não lineares? Indique e descreva sucintamente as que conhece.
    
    > Estruturas lineares são estruturas de dados que armazenam dados de forma sequencial. As principais estruturas lineares são listas, pilhas e filas. Uma lista é uma estrutura de dados que contém elementos que são ligados por ligações. Uma pilha é uma estrutura de dados onde os elementos são adicionados e removidos apenas do topo. Uma fila é uma estrutura de dados onde os elementos são inseridos e removidos seguindo o princípio de primeiro a entrar, primeiro a sair (FIFO).
    
    > Estruturas não lineares são estruturas de dados que armazenam dados de forma não sequencial. As principais estruturas não lineares são árvores, grafos, árvores de pesquisa binária e tabelas hash. Uma árvore é uma estrutura de dados que contém um nó raiz, que é o nó de partida, e vários nós descendentes. Uma árvore de pesquisa binária é uma árvore binária onde os elementos são armazenados de forma ordenada. Um grafo é uma estrutura de dados que contém um conjunto de nós e ligações entre estes nós. Uma tabela hash é uma estrutura de dados que armazena elementos de forma a permitir uma pesquisa rápida.
    

### Listas

- O que é uma lista não ordenada?
    
    > Uma lista não ordenada é uma estrutura de dados que permite armazenar elementos de forma desordenada. Os elementos de uma lista não ordenada podem ser acedidos e manipulados de forma aleatória, ou seja, não existe uma ordem definida para os elementos da lista. Esta estrutura de dados é útil quando não é necessário que os elementos estejam ordenados de alguma forma específica.
    
- O que é uma lista ordenada?
    
    > Uma lista ordenada é uma estrutura de dados que permite armazenar elementos de forma ordenada. Os elementos de uma lista ordenada são armazenados de acordo com uma regra específica, como por exemplo o tamanho ou o valor. Esta estrutura de dados é útil quando é necessário que os elementos estejam ordenados de alguma forma específica.
    
- Qual a lógica do método para adicionar um elemento em uma lista ordenada?
    
    > A lógica do método para adicionar um elemento em uma lista ordenada é percorrer a lista do início ao fim até que o elemento seja maior que o elemento atual. Quando esse elemento for encontrado, o novo elemento é inserido nesse local. Esta lógica garante que a lista continue ordenada.
    
- É mais eficiente uma classe de lista baseada em array ou uma classe de lista baseada numa lista ligada na implementação da interface Iterator? Explique a sua resposta.
    
    > É mais eficiente a implementação da lista baseada em lista ligada visto que é muito mais eficiente ao efetuar remoções. Enquanto que na lista ligada basta colocar o elemento anterior a apontar para o próximo, na lista baseada em array é necessário puxar todos os elementos que se encontram a seguir tornando a implementação mais lenta. Isto para não falar que a implementação em array necessita de ocupar mais espaço que o necessário e quando fica cheio é necessário copiar os elementos todos para uma lista nova enquanto que na lista ligada nada disto é necessário.
    
- Comente a seguinte afirmação: “É possível concatenar duas listas ligadas com uma eficiência de O(1)”
    
    > A afirmação está correta mas depende do tipo de lista que estamos a utilizar. Para ser possível concatenar duas listas com uma eficiência de O(1) é necessário estar a trabalhar com uma implementação de lista que tenha uma referência para o primeiro e último elemento (como a nossa implementação de lista duplamente ligada) visto ser necessário apontar o último elemento da lista para o primeiro da lista a concatenar.
    
- Considere a seguinte estrutura linear:
    - Admitindo que existe a classe LinearNode escreva o código necessário para adicionar um elemento específico numa lista ordenada.
        1. Criar um Node com o valor do elemento
        2. Colocar o next do Node a apontar para o front
        3. Colocar o front a apontar para o novo Node
    - Escreva o código necessário para remover um elemento específico na lista.
        1. Ir até o elemento anterior (verificar sempre o seguinte a partir do atual.next)
        2. Colocar o next do atual igual ao next do elemento seguinte
    - Qual o melhor algoritmo de pesquisa para verificar que o elemento já não está efetivamente na lista? Apresentar e explicar o algoritmo
        
        > Visto que a lista é provavelmente não ordenada uma forma é percorrer a lista do início ao fim
        

### Queues

- O que é uma Queue?
    
    > Uma Queue é uma estrutura de dados que utiliza o princípio de Primeiro a Entrar, Primeiro a Sair (FIFO). É uma estrutura de dados linear onde os elementos são inseridos e removidos seguindo esse princípio. Esta estrutura de dados é útil quando é necessário garantir que os elementos são processados na ordem em que foram inseridos.
    
- Qual são as possíveis implementações de Queue e qual a mais eficiente?
    
    > Existem duas implementações possíveis para uma Queue: uma baseada em array e uma baseada em lista ligada. A implementação baseada em array é mais eficiente quando se trata de acesso aos elementos, no entanto, pode ser menos eficiente quando se trata de inserção e remoção de elementos. A implementação baseada em lista ligada é mais eficiente quando se trata de inserção e remoção de elementos, pois não é necessário deslocar todos os elementos seguintes quando se adiciona ou remove um elemento da lista.
    > 
    > Existem outras implementações como em uma das aulas práticas que implementámos uma Queue com base em duas Stacks mas não é eficiente visto ser necessário passar os elementos de uma stack para a outra, etc.
    
- É possível implementar uma Queue com estruturas de dados como por exemplo árvores, árvores binárias, heaps, grafos ou tabelas de hash?
    
    > Não é possível implementar uma Queue com estruturas de dados como árvores, árvores binárias, heaps, grafos ou tabelas de hash. Estas estruturas de dados não seguem o princípio de Primeiro a Entrar, Primeiro a Sair e não são ideais para implementações de Queues. Estas estruturas de dados são mais adequadas para operações de pesquisa e armazenamento de dados.
    

### Stacks

- O que é uma Stack?
    
    > Uma Stack é uma estrutura de dados que utiliza o princípio de Último a Entrar, Primeiro a Sair (LIFO). É uma estrutura de dados linear onde os elementos são inseridos e removidos seguindo esse princípio. Esta estrutura de dados é útil quando é necessário garantir que o último elemento inserido seja o primeiro a ser processado.
    
- Vamos usar uma lista ligada para implementar uma stack (operações: push, pop, top, isEmpty). Devemos usar uma lista ligada simples, uma lista duplamente ligada ou não há diferença? Explique a sua resposta.
    
    > Não há diferença, apesar de não existir necessidade de recorrer a uma lista duplamente ligada visto que uma lista simplesmente ligada consegue fazer as funções necessárias para tal. Para adicionar um elemento, o elemento novo simplesmente necessita de apontar para o elemento que se encontra no topo e mudar o ponteiro do topo para o novo elemento. Já para remover um elemento, basta o ponteiro do topo passar a apontar para o próximo elemento.
    
- Posso implementar uma stack com qualquer estrutura de dados? Justifique e exemplifique a sua resposta.
    
    > Uma stack apenas pode ser implementada como uma lista ligada, uma lista simplesmente ligada, uma lista duplamente ligada, uma lista circular ou mesmo como uma array. Cada uma destas estruturas de dados tem as suas vantagens e desvantagens, por isso é importante avaliar quais são as necessidades específicas do programa e escolher a estrutura de dados mais adequada.
    
- Que tipos de estruturas de dados podem ser usadas para representar uma Stack? Enuncie as várias alternativas que conhece e explique o seu funcionamento assim como as vantagens e desvantagens da sua utilização.
    
    > As estruturas de dados que podem ser usadas para representar uma stack incluem:
    
    > Array: é uma estrutura de dados sequencial onde os elementos são armazenados um ao lado do outro. O funcionamento da stack baseia-se na inserção de elementos no final do array e na remoção dos elementos na ordem inversa, seguindo o princípio LIFO (Last In First Out). Vantagem: é simples e fácil de implementar. Desvantagem: é necessário redimensionar o array se a stack crescer além do seu tamanho inicial.
    
    > Lista ligada: é uma estrutura de dados dinâmica que permite a inserção e remoção de elementos em qualquer posição. O funcionamento da stack baseia-se em adicionar elementos ao início da lista e remover elementos da cabeça da lista. Vantagem: é fácil de implementar e não precisa de redimensionamento. Desvantagem: a remoção e inserção de elementos pode ser mais lenta comparada a um array.
    
    > Array Dinâmico: é uma estrutura de dados similar ao array, mas que permite o redimensionamento dinâmico. O funcionamento da stack baseia-se na inserção de elementos no final do array e na remoção dos elementos na ordem inversa, seguindo o princípio LIFO. Vantagem: permite o redimensionamento dinâmico. Desvantagem: a redimensionação pode ser lenta.
    
    > Cada estrutura de dados tem as suas vantagens e desvantagens, e a escolha da melhor opção dependerá do contexto em que a stack será utilizada.
    
- É possível implementar uma Stack com estruturas de dados como por exemplo árvores, árvores binárias, heaps, grafos ou tabelas de hash?
    
    > Não é possivel. (mesma coisa que Queue)
    
- Qual a diferença entre uma Stack e uma SmackStack
    
    A principal diferença entre uma Stack e uma SmackStack é a forma como os elementos são armazenados. Uma Stack é uma estrutura de dados Last-In-First-Out (LIFO), o que significa que o último elemento adicionado é o primeiro a ser removido. Por outro lado, a SmackStack é uma estrutura de dados First-In-Last-Out (FILO), o que significa que o primeiro elemento adicionado é o último a ser removido.
    

### Recursividade

- O que é a recursividade?
    
    > A recursividade é um método de programação que consiste em usar uma função para chamar a si mesma. É um método importante de programação pois permite que resolvamos problemas complexos de uma forma simples e eficiente. A recursividade é usada com frequência em problemas de backtracking, ordenação e busca.
    
- Que tipos de recursividade existem?
    
    > Existem dois tipos de recursividade: a recursividade direta e a recursividade indireta. Na recursividade direta, uma função chama a si mesma até que a condição de parada seja atingida. Na recursividade indireta, a função chama outras funções até que seja atingida a condição de parada. Ambas as formas são usadas para resolver problemas complexos de forma eficiente.
    
- Que estrutura de dados é usada para realizar a recursividade?
    
    > As estruturas de dados usadas para realizar a recursividade são, principalmente, árvores e grafos. Estas estruturas são frequentemente definidas de forma recursiva, como por exemplo uma árvore binária, que pode ser definida como sendo uma estrutura de dados recursiva que contém uma raiz, um nó esquerdo e um nó direito. O nó esquerdo e o nó direito também podem ser definidos como árvores binárias.
    
    ---
    
    A estrutura de dados usada para realizar a recursividade é uma pilha. Cada chamada da função recursiva é colocada na pilha como um novo elemento. Quando uma chamada recursiva retorna, o elemento correspondente é retirado da pilha. A pilha mantém a ordem de retorno das chamadas recursivas, permitindo a realização da recursividade.
    
- Uma estrutura de dados pode ser definida de forma recursiva? Que cuidados a ter? Apresente um exemplo.
    
    > Sim, uma estrutura de dados pode ser definida de forma recursiva. No entanto, é importante tomar cuidado para evitar ciclos infinitos, pois estes podem levar ao uso excessivo de memória e a um programa que nunca termina. Por exemplo, uma árvore binária pode ser definida de forma recursiva como sendo uma estrutura de dados que contém uma raiz, um nó esquerdo e um nó direito. O nó esquerdo e o nó direito também podem ser definidos como árvores binárias.
    
    ---
    
    > Sim, uma estrutura de dados pode ser definida de forma recursiva. Em geral, estruturas de dados como árvores e grafos são frequentemente definidas de forma recursiva.
    
    > Ao implementar uma estrutura de dados recursiva, é importante tomar cuidado com a recursão para evitar loops infinitos e para garantir que a recursão se encerre de forma adequada. Além disso, é importante considerar o consumo de memória, já que a recursão pode requerer uma grande quantidade de memória se não for implementada corretamente.
    
    > Um exemplo de uma estrutura de dados definida de forma recursiva é uma árvore binária. Uma árvore binária pode ser definida como sendo uma estrutura de dados recursiva que contém uma raiz, um nó esquerdo e um nó direito. O nó esquerdo e o nó direito também podem ser definidos como árvores binárias.
    

### Pesquisas

- O que é a pesquisa linear?
    
    > A pesquisa linear é um algoritmo de pesquisa que procura um elemento específico percorrendo sequencialmente todos os elementos de uma lista. É um algoritmo simples e fácil de implementar, mas tem a desvantagem de ser bastante ineficiente, pois pode ser necessário percorrer todos os elementos da lista até encontrar o elemento desejado.
    
- O que é a pesquisa binária?
    
    > A pesquisa binária é um algoritmo de pesquisa que procura um elemento específico percorrendo a lista de forma eficiente. O algoritmo divide a lista ao meio e compara o elemento desejado com o elemento no meio da lista. Em seguida, o algoritmo determina se o elemento desejado está à esquerda ou à direita da lista e repete o processo até encontrar o elemento desejado ou determinar que o elemento não está presente na lista. Esta forma de pesquisa é muito eficiente, pois é possível encontrar um elemento específico em apenas alguns passos. Para isto a lista tem de ser ordenada.
    
- É preferível ter uma lista baseada em array ou ligada para efetuar uma pesquisa binária?
    
    > É preferível ter uma lista baseada em array para efetuar uma pesquisa binária, pois é necessário que a lista esteja ordenada. O algoritmo divide a lista ao meio e compara o elemento desejado com o elemento no meio da lista. Uma lista baseada em array permite acesso direto a qualquer elemento da lista, enquanto que uma lista ligada necessita de percorrer todos os elementos da lista até ao elemento desejado. Esta característica torna a lista baseada em array muito mais eficiente para pesquisas binárias.
    
- Como devemos contornar esse facto?
    
    > A melhor forma de contornar este facto de ter de utilizar uma lista baseada em array é talvez utilizar uma lista ligada ordenada ou uma estrutura mais complexa como árvores.
    

  

[https://www.tutorialspoint.com/data_structures_algorithms/](https://www.tutorialspoint.com/data_structures_algorithms/)

### Ordenações

- Considere o seguinte problema de ordenação: reordenar os elementos de um array de números de modo a que os números ímpares estejam em posições ímpares e os pares em posições pares. Se houver mais elementos ímpares (ou vice-versa), estes, devem ser agrupados no final. Por exemplo, para um array inicial: {50, 47, 92, 78, 76, 7, 60, 36, 59, 30, 50, 43} o resultado poderia ser: {47, 50, 7, 78, 59, 76, 43, 92, 36, 60, 30, 50}
    
    > Para resolver esse problema, você pode usar dois ponteiros. Um para percorrer os elementos ímpares no array e outro para percorrer os elementos pares. Inicialmente, você pode colocar o ponteiro para elementos ímpares no índice 1 e o ponteiro para elementos pares no índice 0. Ao mesmo tempo, você pode comparar os elementos nas posições atuais dos dois ponteiros e colocar o menor elemento nas posições pares e o maior elemento nas posições ímpares. Então, você pode mover os ponteiros para as posições subsequentes. Isso continuará até que todos os elementos tenham sido classificados corretamente. Esse é um exemplo de uma abordagem in-place, o que significa que você não precisa criar outra estrutura de dados para armazenar o resultado.
    
    - Exemplo de código java:
        
        ```
        public static int[] reorderArray(int[] arr)
        {
            int i = 1, j = 0;
            while (i < arr.length && j < arr.length)
            {
                while (i < arr.length && arr[i] % 2 != 0)
                    i += 2;
        
                while (j < arr.length && arr[j] % 2 == 0)
                    j += 2;
        
                if (i < arr.length && j < arr.length)
                {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            return arr;
        }
        ```
        

**Bubble Sort**

- O que é o algoritmo Bubble Sort?
    
    > O algoritmo Bubble Sort é um algoritmo de ordenação que compara cada elemento do array com o elemento seguinte e insere-o na posição apropriada. O algoritmo é executado até que o array esteja totalmente ordenado. O algoritmo Bubble Sort é considerado ineficiente para arrays grandes, pois pode ser necessário percorrer todos os elementos até que o array esteja ordenado. No entanto, é fácil de implementar e pode ser usado para ordenar pequenas quantidades de dados.
    
- Explique a lógica por detrás do algoritmo Bubble Sort.
    
    > O algoritmo Bubble Sort funciona percorrendo cada elemento do array e comparando-o com o elemento seguinte. Se o elemento subsequente for menor do que o elemento atual, os elementos são trocados de lugar. Esse processo é repetido até que todos os elementos estejam na posição apropriada. Ao final do processo, o array estará totalmente ordenado.
    
- Faça a traçagem do seguinte conjunto de elementos com o algoritmo Bubble Sort: 3 40 1 9 8 10 19 20 50 4 32
    
    > Traçagem do Algoritmo Bubble Sort:
    > 
    > 1. {3, 40, 1, 9, 8, 10, 19, 20, 50, 4, 32}
    > 2. {3, 1, 9, 8, 10, 19, 20, 40, 4, 32, 50}
    > 3. {3, 1, 8, 9, 10, 19, 20, 4, 32, 40, 50}
    > 4. {1, 3, 8, 9, 10, 19, 4, 20, 32, 40, 50}
    > 5. {1, 3, 8, 9, 10, 4, 19, 20, 32, 40, 50}
    > 6. {1, 3, 8, 9, 4, 10, 19, 20, 32, 40, 50}
    > 7. {1, 3, 8, 4, 9, 10, 19, 20, 32, 40, 50}
    > 8. {1, 3, 4, 8, 9, 10, 19, 20, 32, 40, 50}
    > 9. {1, 3, 4, 8, 9, 10, 19, 20, 32, 40, 50}
    
- Dada a seguinte lista desordenada de números: 15 70 7 9 1 35 33 49 5 14 pretende-se que implemente o algoritmo BubbleSort e de seguida realize a traçagem da ordenação da lista através do algoritmo implementado passo a passo.
    
    > Implementação do Algoritmo BubbleSort:
    
    ```
    public static int[] bubbleSort(int[] arr)
    {
        int n = arr.length;
        for (int i = 0; i < n-1; i++)
            for (int j = 0; j < n-i-1; j++)
                if (arr[j] > arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
        return arr;
    }
    ```
    
    > Traçagem do Algoritmo Bubble Sort:
    > 
    > 1. {15, 70, 7, 9, 1, 35, 33, 49, 5, 14}
    > 2. {7, 15, 70, 9, 1, 35, 33, 5, 14, 49}
    > 3. {7, 9, 15, 70, 1, 35, 5, 14, 33, 49}
    > 4. {7, 9, 1, 15, 70, 5, 14, 33, 35, 49}
    > 5. {7, 1, 9, 15, 5, 14, 33, 35, 49, 70}
    > 6. {1, 7, 9, 5, 14, 15, 33, 35, 49, 70}
    > 7. {1, 5, 7, 9, 14, 15, 33, 35, 49, 70}
    > 8. {1, 5, 7, 9, 14, 15, 33, 35, 49, 70}
    > 9. {1, 5, 7, 9, 14, 15, 33, 35, 49, 70}
    

**Selection Sort**

- O que é o algoritmo Selection Sort?
    
    > O algoritmo Selection Sort é um algoritmo de ordenação que procura o elemento menor no array e troca-o com o primeiro elemento do array. Em seguida, o algoritmo procura o segundo menor elemento no array, e troca-o com o segundo elemento, e assim por diante. O algoritmo continua assim até que o array esteja ordenado. O algoritmo Selection Sort é relativamente simples de implementar, mas é considerado ineficiente para arrays grandes, pois pode ser necessário percorrer todos os elementos até que o array seja ordenado.
    
- Faça a traçagem do seguinte conjunto de elementos com o algoritmo Selection Sort: 3 40 1 9 8 10 19 20 50 4 32
    
    Traçagem do Algoritmo Selection Sort:
    
    1. {3, 40, 1, 9, 8, 10, 19, 20, 50, 4, 32}
    2. {1, 40, 3, 9, 8, 10, 19, 20, 50, 4, 32}
    3. {1, 3, 40, 9, 8, 10, 19, 20, 50, 4, 32}
    4. {1, 3, 8, 40, 9, 10, 19, 20, 50, 4, 32}
    5. {1, 3, 8, 9, 40, 10, 19, 20, 50, 4, 32}
    6. {1, 3, 8, 9, 10, 40, 19, 20, 50, 4, 32}
    7. {1, 3, 8, 9, 10, 19, 40, 20, 50, 4, 32}
    8. {1, 3, 8, 9, 10, 19, 20, 40, 50, 4, 32}
    9. {1, 3, 8, 9, 10, 19, 20, 4, 50, 40, 32}
    10. {1, 3, 8, 9, 10, 19, 20, 4, 32, 50, 40}
- Compare o algoritmo bubble sort com o selection sort
    
    O bubble sort e o selection sort são dois algoritmos de ordenação muito conhecidos e amplamente utilizados. O bubble sort é um algoritmo de ordenação baseado na comparação. Ele começa no início do array e compara cada par de elementos adjacentes, trocando-os se estiverem fora de ordem. Esse processo é repetido até que o array esteja ordenado. A vantagem do bubble sort é que ele é fácil de implementar e entender. No entanto, o bubble sort tem uma complexidade de tempo O(n²) e é muito ineficiente para grandes arrays.
    
    O selection sort é um algoritmo de ordenação baseado na seleção. Ele começa no início do array e procura o menor elemento, movendo-o para a posição correta. Em seguida, procura o segundo menor elemento, movendo-o para a próxima posição correta. Esse processo é repetido até que o array esteja ordenado. A vantagem do selection sort é que ele tem uma complexidade de tempo O(n²), o que o torna mais eficiente que o bubble sort para grandes arrays. No entanto, o selection sort é menos eficiente do que o bubble sort para array pequenos.
    

**Insertion Sort**

- O que é o algoritmo Insertion Sort?
    
    O algoritmo Insertion Sort é um algoritmo de ordenação baseado no princípio de inserção. Ele começa no início do array e considera o elemento como já ordenado. Em seguida, o algoritmo é executado até que todos os elementos do array estejam ordenados. Para cada elemento, o algoritmo compara-o com os elementos anteriores e insere-o na posição apropriada. O insertion sort é considerado eficiente para array pequenos, pois tem uma complexidade de tempo O(n). No entanto, para grandes arrays, pode ser ineficiente pois pode ser necessário percorrer todos os elementos até que o array esteja ordenado.
    
- Dada a seguinte lista desordenada de números: 15 70 7 9 1 35 33 49 5 14 pretende-se que implemente o algoritmo Insertion Sort e de seguida realize a traçagem da ordenação da lista através do algoritmo implementado passo a passo.
    
      
    
    Implementação do Algoritmo Insertion Sort:
    
    ```
    public static int[] insertionSort(int[] arr)
    {
        for (int i = 1; i < arr.length; i++)
        {
            int current = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > current)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }
        return arr;
    }
    
    ```
    
    Traçagem do Algoritmo Insertion Sort:
    
    1. {15, 70, 7, 9, 1, 35, 33, 49, 5, 14}
    2. {7, 15, 70, 9, 1, 35, 33, 49, 5, 14}
    3. {7, 9, 15, 70, 1, 35, 33, 49, 5, 14}
    4. {1, 7, 9, 15, 70, 35, 33, 49, 5, 14}
    5. {1, 7, 9, 15, 35, 70, 33, 49, 5, 14}
    6. {1, 7, 9, 15, 33, 35, 70, 49, 5, 14}
    7. {1, 7, 9, 15, 33, 35, 49, 70, 5, 14}
    8. {1, 5, 7, 9, 15, 33, 35, 49, 70, 14}
    9. {1, 5, 7, 9, 14, 15, 33, 35, 49, 70}
- Dada a seguinte lista desordenada de números: 47 3 2 1 100 35 73 89 50 1 4 pretende-se que implemente o algoritmo Insertion Sort de seguida realize a traçagem da ordenação da lista através do algoritmo implementado passo a passo.
    
    Aqui está o algoritmo Insertion Sort em pseudocódigo:
    
    ```
    Procedure InsertionSort(A: lista de elementos)
      para i = 1 até tamanho da lista - 1 faça
        x = A[i]
        j = i - 1
        enquanto j >= 0 e A[j] > x faça
          A[j + 1] = A[j]
          j = j - 1
        fim enquanto
        A[j + 1] = x
      fim para
    fim procedure
    ```
    
    E aqui está a traçagem para a lista {47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4}:
    
    ```
    Passo 1: {47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4}
    Passo 2: {3, 47, 2, 1, 100, 35, 73, 89, 50, 1, 4}
    Passo 3: {3, 2, 47, 1, 100, 35, 73, 89, 50, 1, 4}
    Passo 4: {2, 3, 1, 47, 100, 35, 73, 89, 50, 1, 4}
    Passo 5: {1, 2, 3, 47, 100, 35, 73, 89, 50, 1, 4}
    Passo 6: {1, 2, 3, 47, 100, 35, 73, 89, 50, 1, 4}
    Passo 7: {1, 2, 3, 35, 47, 100, 73, 89, 50, 1, 4}
    Passo 8: {1, 2, 3, 35, 47, 73, 100, 89, 50, 1, 4}
    Passo 9: {1, 2, 3, 35, 47, 73, 89, 100, 50, 1, 4}
    Passo 10: {1, 2, 3, 35, 47, 50, 73, 89, 100, 1, 4}
    Passo 11: {1, 1, 2, 3, 35, 47, 50, 73, 89, 100, 4}
    Passo 12: {1, 1, 2, 3, 35, 47, 50, 4, 73, 89, 100}
    Passo 13: {1, 1, 2, 3, 35, 4, 47, 50, 73, 89, 100}
    Passo 14: {1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100}
    Passo 15: {1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100}
    ```
    
    E finalmente, a lista ordenada é: {1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100}
    
- Escreva o algoritmo Insertion Sort e a respetiva traçagem para o conjunto de elementos apresentados de seguida: {50, 47, 92, 78, 76, 7, 60, 36, 59, 30, 50, 43}
    
    Algoritmo Insertion Sort:
    
    1. Comece por definir uma variável "i" para percorrer o array.
    2. Dado um elemento "j" na posição "i", inicie um ciclo "while" enquanto j > 0 e o elemento anterior a j (na posição j-1) for maior que j.
    3. Se o elemento anterior a j for maior que j, então troque os valores de j e j-1.
    4. Diminua j em 1.
    5. Quando o ciclo while terminar, incremente i em 1.
    6. Repita o ciclo enquanto i < tamanho do array.
    
    Traçagem:
    
    1. i = 1: array = [50, 47, 92, 78, 76, 7, 60, 36, 59, 30, 50, 43].
    2. j = 1: j > 0, e 50 > 47, troque: array = [47, 50, 92, 78, 76, 7, 60, 36, 59, 30, 50, 43].
    3. i = 2: array = [47, 50, 92, 78, 76, 7, 60, 36, 59, 30, 50, 43].
    4. j = 2: j > 0, e 92 > 50, continue.
    5. i = 3: array = [47, 50, 92, 78, 76, 7, 60, 36, 59, 30, 50, 43].
    6. j = 3: j > 0, e 78 > 92, troque: array = [47, 50, 78, 92, 76, 7, 60, 36, 59, 30, 50, 43].
    7. j = 2: j > 0, e 78 > 50, troque: array = [47, 50, 50, 92, 76, 7, 60, 36, 59, 30, 78, 43].
    8. j = 1: j > 0, e 50 > 47, troque: array = [47, 47, 50, 92, 76, 7, 60, 36, 59, 30, 78, 43].
    9. i = 4: array = [47, 47, 50, 92, 76, 7, 60, 36, 59, 30, 78, 43].
    10. Repita o processo até que i seja igual ao tamanho do array.
- Compare o algoritmo bubble sort com o insertion sort
    
    O algoritmo de bubble sort e o insertion sort são dois algoritmos de ordenação muito conhecidos e amplamente utilizados. O bubble sort é um algoritmo de ordenação baseado na comparação. Ele começa no início do array e compara cada par de elementos adjacentes, trocando-os se estiverem fora de ordem. Esse processo é repetido até que o array esteja ordenado. O insertion sort é um algoritmo de ordenação baseado na inserção. Ele começa no segundo elemento do array e compara-o com o elemento anterior, movendo-o para a posição correta se necessário. Em seguida, compara o terceiro elemento com os dois anteriores, movendo-o para a posição correta se necessário. Esse processo é repetido até que o array esteja ordenado.
    
    A principal diferença entre o bubble sort e o insertion sort é a forma como os elementos são organizados na estrutura. O bubble sort é baseado na comparação, enquanto o insertion sort é baseado na inserção. Além disso, o bubble sort tem uma complexidade de tempo O(n²) e é muito ineficiente para grandes arrays, enquanto o insertion sort tem uma complexidade de tempo O(n) e é mais eficiente para arrays pequenos.
    

**Merge Sort**

- O que é o algoritmo Merge Sort?
    
    O algoritmo Merge Sort é um algoritmo de ordenação baseado na divisão e conquista que usa uma abordagem recursiva para ordenar os elementos de um array. Ele divide o array a ser ordenado ao meio, ordena cada metade separadamente e, em seguida, funde as duas metades ordenadas para produzir um array totalmente ordenado. O Merge Sort tem uma complexidade de tempo O(n log n), tornando-o eficiente para ordenar grandes arrays.
    
- Considere a seguinte lista de palavras: apple, tree, car, dog, yellow, frog, gun, harp. Apresente a traçagem da utilização do algoritmo merge-sort.
    
    Site para visualizar algortimo
    
    [https://www.hackerearth.com/practice/algorithms/sorting/merge-sort/visualize/](https://www.hackerearth.com/practice/algorithms/sorting/merge-sort/visualize/)
    
    Resposta do chat:
    
    ```
    Input: [apple, tree, car, dog, yellow, frog, gun, harp]
    
    Passo 1: Dividir a lista em duas metades iguais
      Lista 1: [apple, tree, car, dog]
      Lista 2: [yellow, frog, gun, harp]
    
    Passo 2: Aplicar o merge-sort nas duas listas
      Lista 1:
        Passo 2.1: Dividir a lista em duas metades iguais
          Lista 1.1: [apple, tree]
          Lista 1.2: [car, dog]
        Passo 2.2: Aplicar o merge-sort nas duas listas
          Lista 1.1:
            Passo 2.2.1: Dividir a lista em duas metades iguais
              Lista 1.1.1: [apple]
              Lista 1.1.2: [tree]
            Passo 2.2.2: As listas são de tamanho 1, retornar sem aplicar o merge-sort
          Lista 1.2:
            Passo 2.2.1: Dividir a lista em duas metades iguais
              Lista 1.2.1: [car]
              Lista 1.2.2: [dog]
            Passo 2.2.2: As listas são de tamanho 1, retornar sem aplicar o merge-sort
        Passo 2.3: Intercalar as duas listas
          Lista 1: [apple, tree, car, dog]
      Lista 2:
        Passo 2.1: Dividir a lista em duas metades iguais
          Lista 2.1: [yellow, frog]
          Lista 2.2: [gun, harp]
        Passo 2.2: Aplicar o merge-sort nas duas listas
          Lista 2.1:
            Passo 2.2.1: Dividir a lista em duas metades iguais
              Lista 2.1.1: [yellow]
              Lista 2.1.2: [frog]
            Passo 2.2.2: As listas são de tamanho 1, retornar sem aplicar o merge-sort
          Lista 2.2:
            Passo 2.2.1: Dividir a lista em duas metades iguais
              Lista 2.2.1: [gun]
              Lista 2.2.2: [harp]
            Passo 2.2.2: As listas são de tamanho 1, retornar sem aplicar o merge-sort
        Passo 2.3: Intercalar as duas listas
          Lista 2: [yellow, frog, gun, harp]
    
    Passo 3: Intercalar as duas listas
      Output: [apple, car, dog, frog, gun, harp, tree, yellow]
    ```
    
- Dada a seguinte lista desordenada de números: 47 3 2 1 100 35 73 89 50 1 4 pretende-se que implemente o algoritmo Merge Sort e de seguida realize a traçagem da ordenação da lista através do algoritmo implementado passo a passo.
    
    A seguir está a traçagem da ordenação da lista através do algoritmo implementado passo a passo:
    
    1. Primeiro passo: array original = [47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4]
    2. Aplicamos o mergeSort ao array, dividindo-o em duas metades: [47, 3, 2, 1], [100, 35, 73, 89, 50, 1, 4]
    3. Aplicamos o mergeSort a [47, 3, 2, 1], resultando em [1, 2, 3, 47]
    4. Aplicamos o mergeSort a [100, 35, 73, 89, 50, 1, 4], resultando em [1, 4, 35, 50, 73, 89, 100]
    5. Juntamos as metades resultantes, aplicando o método merge: result = merge([1, 2, 3, 47], [1, 4, 35, 50, 73, 89, 100])
    6. O resultado da junção é [1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100]
    7. O array final ordenado é [1, 1, 2, 3, 4, 35, 47, 50, 73, 89, 100]

**Quick Sort**

- O que é o algoritmo Quick Sort?
    
    O algoritmo Quick Sort é um algoritmo de ordenação baseado na divisão e conquista. Ele usa uma abordagem recursiva para ordenar os elementos de um array, escolhendo um elemento de pivô e colocando os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. O Quick Sort tem uma complexidade de tempo O(n log n), tornando-o eficiente para ordenar grandes arrays.
    
- Dada a seguinte lista desordenada de números: 47 3 2 1 100 35 73 89 50 1 4 pretende-se que implemente o algoritmo Quick Sort e de seguida realize a traçagem da ordenação da lista através do algoritmo implementado passo a passo.
    
    A seguir está a traçagem da ordenação da lista através do algoritmo implementado passo a passo:
    
    1. Primeiro passo: array original = [47, 3, 2, 1, 100, 35, 73, 89, 50, 1, 4]
    2. Escolhemos o elemento 47 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [3, 2, 1, 1, 35, 4, 50, 73, 89, 100, 47]
    3. Aplicamos o Quick Sort ao subarray esquerdo: [3, 2, 1, 1, 35, 4]
    4. Escolhemos o elemento 3 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [2, 1, 1, 3, 35, 4]
    5. Aplicamos o Quick Sort ao subarray esquerdo: [2, 1, 1]
    6. Escolhemos o elemento 2 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [1, 1, 2]
    7. Aplicamos o Quick Sort ao subarray esquerdo: [1]
    8. O array é de tamanho 1, portanto retornamos sem aplicar o Quick Sort.
    9. Aplicamos o Quick Sort ao subarray direito: [35, 4]
    10. Escolhemos o elemento 35 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [4, 35]
    11. Aplicamos o Quick Sort ao subarray esquerdo: [4]
    12. O array é de tamanho 1, portanto retornamos sem aplicar o Quick Sort.
    13. Intercalamos os elementos dos subarrays esquerdo e direito de cada pivô: [1, 1, 2, 3, 4, 35]
    14. Aplicamos o Quick Sort ao subarray direito: [50, 73, 89, 100, 47]
    15. Escolhemos o elemento 50 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [47, 73, 89, 100, 50]
    16. Aplicamos o Quick Sort ao subarray esquerdo: [47, 73]
    17. Escolhemos o elemento 47 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [47, 73]
    18. Aplicamos o Quick Sort ao subarray esquerdo: [47]
    19. O array é de tamanho 1, portanto retornamos sem aplicar o Quick Sort.
    20. Aplicamos o Quick Sort ao subarray direito: [89, 100]
    21. Escolhemos o elemento 89 como elemento de pivô, e colocamos os elementos menores do que o pivô à sua esquerda e os elementos maiores do que o pivô à sua direita. Array resultante = [89, 100]
    22. Aplicamos o Quick Sort ao subarray esquerdo: [89]
    23. O array é de tamanho 1, portanto retornamos sem aplicar o Quick Sort.
    24. Intercalamos os elementos dos subarrays esquerdo e direito de cada pivô: [47, 73, 89, 100, 50]
    25. O array final ordenado é [1, 1, 2, 3, 3, 4, 35, 47, 50, 73, 89, 100]
- Compare o algoritmo merge sort com o quick sort.
    
    > O merge sort e o quick sort são dois algoritmos de ordenação muito conhecidos e amplamente utilizados. Ambas as técnicas são de complexidade O(n log n), o que significa que o tempo de execução é proporcional ao logaritmo do número de elementos a serem ordenados. No entanto, há diferenças significativas entre os dois algoritmos que determinam o seu uso em diferentes situações.
    
    > O merge sort é um algoritmo de ordenação baseado em divisão e conquista. O array é dividido em subarrays menores até que cada subarray consista apenas em um elemento. Em seguida, os subarrays são combinados de volta para formar um array ordenado. Este processo é repetido até que o array inteiro esteja ordenado. A vantagem deste algoritmo é que ele é estável (mantém a ordem original de elementos iguais) e é fácil de entender e implementar. No entanto, o merge sort tem uma complexidade espacial desfavorável, pois precisa de memória extra para armazenar os subarrays.
    
    > O quick sort é um algoritmo de ordenação baseado em escolha. Este algoritmo escolhe um elemento do array como pivot e, em seguida, reorganiza os elementos em torno do pivot de tal forma que todos os elementos menores que o pivot sejam colocados antes dele e todos os elementos maiores sejam colocados depois dele. O processo é repetido recursivamente para cada subarray até que todo o array esteja ordenado. A vantagem do quick sort é que ele tem uma complexidade espacial favorável, pois não precisa de memória extra. No entanto, o quick sort pode ser menos eficiente do que o merge sort em situações em que o pivot escolhido não é ótimo, o que resulta em listas mal-balanceadas.
    
    > Em resumo, a escolha entre o merge sort e o quick sort depende de uma série de fatores, incluindo a complexidade espacial, a estabilidade e a eficiência para dados específicos.
    

### Árvores

- O que é uma árvore?
    
    Uma árvore é uma estrutura de dados em forma de árvore que tem um nó raiz e zero ou mais nós filhos. Cada nó filho pode ter zero ou mais nós filhos, formando assim sub-árvores. As árvores são usadas para representar relações hierárquicas entre elementos. Alguns exemplos de usos de árvores são a implementação de estruturas de dados como árvores binárias de busca, árvores de expressões, árvores de decisão, árvores de caminhos mínimos, etc.
    
- Porquê que uma árvore deve estar balanceada?
    
    > Uma árvore deve estar balanceada para garantir uma melhor eficiência na procura e inserção de elementos. Em uma árvore desequilibrada, pode haver ramos muito longos, o que significa que é necessário percorrer muitos nós para encontrar ou inserir um elemento. Isso pode levar a tempo de execução desnecessariamente longo. Além disso, uma árvore desequilibrada também pode causar problemas de memória, já que pode ser necessário alocar muito espaço para armazenar a árvore desequilibrada. Ao mantê-la balanceada, garantimos que a árvore tenha uma altura ótima e, portanto, uma boa eficiência em todas as operações.
    
- Quais são as propriedades das árvores?
    
    > As árvores têm várias propriedades importantes. Uma das principais é que elas são hierarquicamente organizadas, o que significa que cada elemento tem um nó pai e zero ou mais nós filhos. Outra propriedade importante é que cada nó, exceto o nó raiz, tem exatamente um nó pai. Além disso, as árvores também são estruturas não-lineares, o que significa que os elementos não estão necessariamente ordenados. Elas também são estruturas de dados auto-referentes, o que significa que os elementos em uma árvore podem se referir a outros elementos na mesma árvore.
    

### Árvores Binárias

- O que é uma árvore binária?
    
    Uma árvore binária é uma estrutura de dados hierárquica em que cada nó pode ter no máximo dois filhos. O nó raiz é o nó no topo da árvore, enquanto os nós filhos são os nós abaixo do nó raiz. Os nós filhos podem ser divididos em dois grupos: nós filhos esquerdos e nós filhos direitos. O nó à esquerda sempre tem um valor menor do que o nó raiz, enquanto o nó à direita tem um valor maior do que o nó raiz. Uma árvore binária é usada para representar relações hierárquicas entre elementos e para a implementação de estruturas de dados como árvores binárias de busca.
    
- O que entende por árvore binária completa?
    
    Uma árvore binária completa é uma árvore binária onde todos os níveis da árvore são completamente preenchidos, exceto talvez o último nível, que é preenchido da esquerda para a direita. Isto significa que se uma árvore binária tem h níveis, então pode ter no máximo 2^h - 1 nós. Além disso, em uma árvore binária completa, cada nó tem 0 ou 2 filhos, não havendo nós com apenas um filho.
    
- Quais são as propriedades das árvores binárias?
    
    As propriedades das árvores binárias incluem:
    
    1. Raiz: Cada árvore binária tem uma única raiz, que é o primeiro nó.
    2. Nós internos e folhas: Os nós da árvore que possuem filhos são chamados nós internos e os nós que não possuem filhos são chamados folhas.
    3. Filhos: Cada nó pode ter até dois filhos, um à esquerda e outro à direita.
    4. Caminho: Cada caminho de um nó a uma folha é chamado caminho.
    5. Altura: A altura de uma árvore é o número máximo de caminhos de uma raiz a uma folha.
    6. Balanço: O equilíbrio das árvores binárias é importante para garantir que as operações sejam executadas com eficiência.
    7. Ordem de visita: O tipo de árvore binária determina a ordem em que os nós são visitados durante uma travessia. Por exemplo, uma árvore binária em ordem visita os nós em ordem crescente.
- Durante as aulas práticas foi implementada a travessia in-order na LinkedBinaryTree através do método iteratorInOrder. 
    
    - Porquê que fazemos uso de um ArrayUnorderedList?
        
        > A implementação de uma travessia in-order em uma LinkedBinaryTree usando um ArrayUnorderedList permite armazenar os nós visitados durante a travessia antes de retorná-los ao invocador da travessia. O ArrayUnorderedList é utilizado para armazenar os nós porque é uma estrutura de dados que permite adição e remoção de elementos em tempos constantes. Além disso, o ArrayUnorderedList permite o armazenamento de elementos em qualquer ordem, o que é útil neste caso, pois os nós são adicionados à lista na ordem em que são visitados na travessia in-order.
        

### Árvores Binárias de Pesquisa

- O que é uma Árvore Binária de Pesquisa?
    
    > Uma Árvore Binária de Pesquisa é uma estrutura de dados que é baseada em árvores binárias. Esta árvore é usada para armazenar e pesquisar elementos em tempo O(log n), onde n é o número de elementos na árvore. A árvore binária de pesquisa tem a seguinte propriedade: todos os elementos do nó à esquerda são menores que o nó raiz e todos os elementos do nó à direita são maiores que o nó raiz. Esta propriedade permite que a árvore binária de pesquisa seja usada para pesquisar rapidamente elementos em sua estrutura.
    
- O que entende por árvore binária de pesquisa?
    
    > Uma árvore binária de pesquisa é uma árvore binária em que todos os nós têm um valor que é maior do que o seu nó da esquerda e menor do que o seu nó da direita. Além disso, uma árvore binária de pesquisa deve satisfazer a propriedade de busca binária, o que significa que, para qualquer nó, todos os seus filhos à esquerda devem ter valores mais baixos do que o seu próprio valor e todos os seus filhos à direita devem ter valores mais elevados.
    
- Porquê que é importante manter a árvore binária de pesquisa balanceada?
    
    > Manter a árvore binária de pesquisa balanceada é importante para garantir uma boa eficiência nas operações de busca, inserção e remoção. Se a árvore não estiver balanceada, o tempo de execução dessas operações pode ser significativamente maior do que o necessário. Além disso, manter a árvore balanceada também ajuda a minimizar os problemas de memória, pois a árvore não precisa de muito espaço para armazená-la.
    

### Árvores AVL

- O que é uma Árvore AVL?
    
    > Uma Árvore AVL é uma árvore binária de pesquisa auto-balanceada em que cada nó tem um valor de balanceamento que é o número de níveis entre o nó e os seus nós folha. Esta árvore mantém o equilíbrio por meio de rotações, que são operações que mudam a estrutura da árvore e mantêm a propriedade de busca binária. Esta árvore garante que todas as operações de busca, inserção e remoção sejam executadas em tempo de execução logarítmico, o que significa que o tempo de execução não cresce linearmente com o tamanho da árvore.
    
- O que são árvores AVL?
    
    > Uma árvore AVL é uma árvore binária de pesquisa auto-balanceada. Esta árvore é chamada de auto-balanceada porque ela mantém um equilíbrio dinâmico, ajustando a árvore a cada inserção ou remoção. Isso é conseguido através da verificação de fatores de balanceamento em cada nó da árvore. Se o fator de balanceamento de um nó for maior do que +1 ou menor do que -1, então a árvore está desequilibrada e deve ser ajustada para restaurar o equilíbrio. Este procedimento de ajuste é conhecido como rotação.
    
- Porquê que é importante manter a árvore AVL balanceada?
    
    > Manter a árvore AVL balanceada é importante para garantir uma boa eficiência nas operações de busca, inserção e remoção. Se a árvore não estiver balanceada, o tempo de execução dessas operações pode ser significativamente maior do que o necessário. Além disso, manter a árvore balanceada também ajuda a minimizar os problemas de memória, pois a árvore não precisa de muito espaço para armazená-la.
    
- Quais são as possíveis rotações e qual a lógica por trás de cada uma?
    
    > As rotações possíveis em uma árvore AVL são rotação simples à direita, rotação simples à esquerda, rotação dupla à direita e rotação dupla à esquerda. A lógica por trás de cada rotação é a seguinte:
    > 
    > - Rotação simples à direita: Esta rotação é usada quando o nó filho da esquerda do nó raiz tem um fator de balanceamento maior do que +1. Ela envolve a remoção do nó filho da esquerda, a adição desse nó como filho direito do nó filho da esquerda e a adição do nó raiz como filho esquerdo do novo nó filho da esquerda.
    > - Rotação simples à esquerda: Esta rotação é usada quando o nó filho da direita do nó raiz tem um fator de balanceamento menor do que -1. Ela envolve a remoção do nó filho da direita, a adição desse nó como filho esquerdo do nó filho da direita e a adição do nó raiz como filho direito do novo nó filho da direita.
    > - Rotação dupla à direita: Esta rotação é usada quando o nó filho da esquerda do nó raiz tem um fator de balanceamento menor do que -1. Ela envolve as seguintes etapas: uma rotação simples à direita no nó filho da esquerda, seguida de uma rotação simples à esquerda no nó raiz.
    > - Rotação dupla à esquerda: Esta rotação é usada quando o nó filho da direita do nó raiz tem um fator de balanceamento maior do que +1. Ela envolve as seguintes etapas: uma rotação simples à esquerda no nó filho da direita, seguida de uma rotação simples à direita no nó raiz.
    > 
    > Portanto, as rotações são usadas para reequilibrar a árvore AVL e garantir que as operações de busca, inserção e remoção sejam executadas em tempo de execução logarítmico.
    

### Heaps

- O que é uma Heap?
    
    > Uma Heap é uma árvore binária que segue os seguintes princípios: o nó raiz tem o maior valor (ou o menor valor em um Heap Min) e todos os nós filhos têm valores maiores (ou menores em um Heap Min) do que os nós pais. Esta propriedade torna a Heap útil para implementar estruturas de dados como filas de prioridade, onde os elementos com maior prioridade devem ser processados primeiro. Outras aplicações de Heaps incluem a implementação de algoritmos de ordenação, como o Heapsort.
    
- Desenhe a minheap binária resultante da inserção de 7, 5, 6, 3, 8, 1 nessa ordem em numa minheap binária inicialmente vazia. Não precisa mostrar a representação em array da heap. Precisa apenas apresentar as várias iterações da construção da árvore até à final.
    
    1. Raiz: 7
    2. Adiciona 5 mas troca o 5 pelo 7 visto ser menor (esquerda da raiz)
    3. Adiciona 6 e fica à direita da raiz
    4. Adiciona 3 à esquerda do 7 mas vai passar a ser a raiz
    5. Adiciona 8 à direita do 5
    6. Adiciona 1 à esquerda do 6 mas vai passar a ser raiz
    
    [https://www.cs.usfca.edu/~galles/visualization/Heap.html](https://www.cs.usfca.edu/~galles/visualization/Heap.html)
    
    
- Explique o funcionamento de uma MinHeap.
    
    > Uma MinHeap é uma árvore binária que é implementada como uma estrutura de dados baseada em heap, com a propriedade de que cada nó pai é sempre menor do que seus filhos. Isso significa que o nó raiz de uma MinHeap sempre será o menor valor na árvore. Além disso, as sub-árvores de cada nó também são MinHeaps. Esta propriedade permite que a MinHeap seja usada para implementar estruturas de dados como filas de prioridade, onde o próximo item a ser processado é sempre o item com a menor prioridade.
    
    > A implementação de uma MinHeap geralmente é realizada como um array, onde cada nó é representado por uma posição no array e os filhos de um nó são representados pelas posições seguintes no array. Quando um novo elemento é adicionado na MinHeap, é colocado no final da lista e, em seguida, realiza-se uma operação de "bubble-up" para garantir que a propriedade de que o nó pai é sempre menor do que seus filhos é mantida. Quando um elemento é removido da MinHeap, o elemento na raiz é substituído pelo último elemento no array e, em seguida, uma operação de "sink-down" é realizada para garantir que a propriedade de MinHeap é mantida.
    
- Qual a diferença entre uma Heap e uma árvore binária de pesquisa?
    
    > A principal diferença entre uma Heap e uma Árvore Binária de Pesquisa (ABP) é o modo como as chaves são organizadas na estrutura.
    
    > Uma Heap é uma árvore binária onde o nó pai é sempre menor ou maior que seus filhos, dependendo se é uma min-heap ou uma max-heap, respectivamente. Além disso, uma heap garante a propriedade de completez, o que significa que a árvore é completamente preenchida exceto a última camada, que é preenchida da esquerda para a direita.
    
    > Por outro lado, uma ABP é uma árvore binária onde cada nó tem uma chave e todas as chaves dos nós na esquerda são menores que a chave do nó raiz, enquanto todas as chaves dos nós na direita são maiores. A ABP é usada para implementar operações de pesquisa, inserção e exclusão em tempo logarítmico.
    
    > Em resumo, a Heap é projetada para garantir propriedades de ordem mínimo ou máximo, enquanto a ABP é projetada para garantir propriedades de ordem para implementar operações de pesquisa eficientes.
    

### Filas de Prioridade

- O que é uma Fila de Prioridade?
    
    > Uma Fila de Prioridade é uma estrutura de dados usada para armazenar elementos de acordo com um determinado critério de prioridade. Um elemento de maior prioridade é sempre processado antes de um elemento de baixa prioridade. Uma Fila de Prioridade pode ser implementada como uma Heap, onde cada nó tem um valor de prioridade associado a ele. Quando um novo elemento é adicionado, é colocado na posição correta para manter a propriedade de que o nó pai é sempre maior do que seus filhos. Quando um elemento é removido, o elemento na raiz é substituído pelo último elemento e uma operação de "sink-down" é realizada para garantir que a propriedade de Heap é mantida.
    
- O que é uma fila de prioridade?
    
    > Uma fila de prioridade é uma estrutura de dados que suporta operações inserir, remover e consultar o elemento com a maior prioridade. Esta estrutura de dados geralmente é implementada como uma árvore binária de heap, onde os elementos são inseridos e removidos de acordo com sua prioridade. Por exemplo, numa fila de prioridade com prioridades crescentes, o elemento com o maior valor de prioridade é o próximo elemento a ser removido.
    
- Quais são as operações básicas de uma fila de prioridade?
    
    > Operações básicas de uma fila de prioridade:
    > 
    > - Inserir: adicionar um elemento à fila de prioridade com uma determinada prioridade
    > - Remover: remove o elemento com a maior prioridade da fila
    > - Consultar: retorna o valor do elemento com a maior prioridade, mas não o remove da fila
    
- Quais são as aplicações de uma fila de prioridade?
    
    > Uma fila de prioridade pode ser usada para implementar:
    > 
    > - Algoritmos de busca, como busca A*
    > - Sistemas de escalonamento de processos
    > - Filas de impressão
    > - Otimização de problemas de programação linear
    > - Aplicações de inteligência artificial, como algoritmos genéticos
    
- Quais são as vantagens de usar uma fila de prioridade?
    
    > As principais vantagens de usar uma fila de prioridade incluem:
    > 
    > - A capacidade de processar elementos de acordo com sua prioridade, garantindo que os elementos mais importantes sejam processados primeiro.
    > - A operação de consultar o elemento com a maior prioridade pode ser executada em tempo constante.
    > - A operação de inserir e remover elementos pode ser executada em tempo logarítmico.
    

### Grafos

- O que é um Grafo?
    
    > Um Grafo é uma estrutura de dados usada para representar relações entre elementos. É geralmente representado como um conjunto de nós conectados por arestas. Cada nó representa um elemento e as arestas representam as relações entre os elementos. Grafos podem ser usados em uma variedade de aplicações, como caminho mais curto, detecção de ciclos, representação de redes e muito mais.
    
- Para cada um dos cenários apresentados devemos usar uma travessia DFS ou BFS?
    - Temos um grafo com todas as cidades de Portugal como nós e as conexões entre as cidades como arestas. Queremos encontrar um percurso entre Felgueiras e Guimarães.
        
        > Tanto um como o outro dava mas depende do pretendido. O BFS permite obter o caminho mais curto já o DFS permite percorrer vários locais (penso que daria para percorrer todas as cidades e fazer o percurso completo)
        
    - Desejamos rotear pacotes contendo um vídeo de um computador para outro através de uma rede usando o menor número de conexões.
        
        > BFS visto querermos o caminho mais curto
        
- Se tivesse que implementar um algoritmo de caminho mais curto qual a travessia que mais se aplicaria? Porquê?
    
    A travessia mais adequada para implementar um algoritmo de caminho mais curto é a BFS (Busca em Largura). Isso porque a BFS percorre todos os nós adjacentes ao nó atual antes de avançar para nós mais distantes. Desta forma, é garantido que o primeiro caminho encontrado será o de menor comprimento. Além disso, a BFS garante que todos os caminhos sejam percorridos antes de considerar soluções mais complexas e com menor eficiência.
    
- Que vantagens temos em usar uma travessia depth-first traversal (DFS) em vez de uma breadth-first traversal (BFS)? Porquê?
    
    > A vantagem principal de usar uma travessia DFS em vez de uma BFS é que a DFS pode ser mais eficiente em termos de memória, pois só mantém na memória uma quantidade limitada de nós ao mesmo tempo. Isto pode ser útil em situações em que o espaço de memória é limitado ou quando precisamos procurar um objetivo profundo na árvore.
    
    > Outra vantagem da DFS é que ela é geralmente mais eficiente na procura de soluções para problemas que envolvem caminhos mínimos ou para problemas que têm soluções ótimas profundas na árvore. Por exemplo, o algoritmo de busca em profundidade pode ser usado para resolver o problema do labirinto ou o problema do quebra-cabeças, em que é necessário procurar a solução profunda na árvore.
    
    > Em resumo, as vantagens de usar uma travessia DFS em vez de uma BFS dependem do problema específico que estamos a tentar resolver e da árvore que estamos a explorar. Em alguns casos, a DFS pode ser mais eficiente, enquanto que, em outros casos, a BFS pode ser a melhor escolha.
    
- Considere o seguinte grafo:
    
    ![[Untitled 10.png]]
    
    - Apresente o resultado da travessia BFS
    - Apresente o resultado da travessia DFS
    
- Sabendo que é um grafo dirigido:
    - Implemente um algoritmo para a procura do caminho mais curto
    - Faça a traçagem com o algoritmo apresentado. Na traçagem terá que apresentar qual a instrução/função que está a ser executada
- Exercício para apresentar o grafo resultante de uma lista de adjacências
    
    Exexmplo de lista:
    
    ```
    1 -> 2, 3
    2 -> 4, 5
    3 -> 5, 6
    4 -> 6, 7
    5 -> 7
    6 -> 8
    7 -> 8
    ```
    
    Grafo:
    
    ```
    1 
      | 
      2 ---- 3
      | \   /
      4 - 5
        /  \
       6    7
       |
       8
    ```
    
    Cada nó representa um vértice e cada seta representa uma aresta. Neste exemplo, o nó 1 está conectado aos nós 2 e 3, o nó 2 está conectado aos nós 4 e 5, etc.

### Tabelas de Hash

- O que é uma Tabela de Hash?
    
    > Uma Tabela de Hash é uma estrutura de dados que armazena dados de forma eficiente, usando a função hash para calcular o índice para um dado item. O índice é usado para acessar o item desejado diretamente na tabela. Isso torna buscas e inserções de dados mais rápidas do que outras estruturas de dados, pois não é necessário percorrer todos os elementos da tabela. A tabela de hash também pode ser usada para armazenar e recuperar dados em tempo constante, o que torna a tabela de hash ideal para aplicações que necessitam de uma recuperação rápida de dados.
    
- Quais são as vantagens de se usar tabelas de hash em vez de estruturas de dados comuns como listas ou árvores?
    
    > As principais vantagens de se usar tabelas de hash em vez de estruturas de dados comuns são a velocidade e a eficiência. As tabelas de hash permitem que os dados sejam acedidos e pesquisados instantaneamente, pois as chaves são mapeadas diretamente para as posições de memória onde os dados são armazenados.
    > 
    > As tabelas de hash também são úteis para armazenar dados de tamanho variável, como strings ou registros, pois não há limites para o tamanho dos dados armazenados. Além disso, as tabelas de hash são flexíveis e permitem que os dados sejam facilmente adicionados, removidos ou alterados.
    
- Quais são as limitações das tabelas de hash?
    
    > As principais limitações das tabelas de hash são a limitação de espaço e a possibilidade de colisão. A limitação de espaço diz respeito à quantidade de dados que podem ser armazenados numa tabela de hash, que é determinada pelo tamanho da tabela. Quando a tabela está cheia, não é possível adicionar mais dados. A possibilidade de colisão refere-se à possibilidade de duas chaves mapearem para a mesma posição de memória. Isso pode levar a resultados incorretos e lentidão na recuperação de dados. Além disso, as tabelas de hash são menos eficientes para grandes conjuntos de dados.
    
- Qual é o tempo de acesso médio aos dados em uma tabela de hash?
    
    > O tempo de acesso médio aos dados em uma tabela de hash é determinado pelo tamanho da tabela e pelo número de elementos armazenados. Em geral, o tempo de acesso é constante, o que significa que o tempo para acessar os dados é o mesmo para qualquer elemento da tabela. No entanto, em caso de colisão, o tempo de acesso aumenta.
    
- Como são tratadas as colisões na tabela de hash?
    
    > As colisões podem ser tratadas de várias formas. Uma das maneiras é usar o método de encadeamento, no qual cada posição da tabela é associada a uma lista ou tabela encadeada, onde os elementos que têm a mesma chave são armazenados. Outra forma é usar o método de encaminhamento aberto, no qual a tabela é expandida quando as colisões ocorrem. O encaminhamento aberto pode ser mais eficiente do que o encadeamento quando a tabela é grande.
    

### Perguntas Repetidas

- Perguntas iguais que já saíram mais de 2 vezes
    - O que são estruturas lineares e não lineares? Indique e descreva sucintamente as que conhece.
    - Qual a diferença entre uma Heap e uma árvore binária de pesquisa?
    - Se tivesse que implementar um algoritmo de caminho mais curto qual a travessia que mais se aplicaria? Porquê?
    - Nos mais antigos pedia para implementar um algoritmo de ordenação e realizar a traçagem dele
    - DFS e BFS
    - Saber o que é árvore cheia, completa etc
    - Caminho mais curto