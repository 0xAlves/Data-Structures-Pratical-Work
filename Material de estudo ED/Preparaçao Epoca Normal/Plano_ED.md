# Plano de Estudo — Estruturas de Dados (Exame: 7 de janeiro de 2027)

- **Data de início original:** 21 de dezembro de 2026 | **Reorganizado em:** **28 de dezembro de 2026** *(10 dias até ao exame — zero temas cortados!)*
- **Data do exame:** 7 de janeiro de 2027 (**duração oficial: 2h00**, sem consulta)
- **Estrutura Oficial do Exame 2026/2027:** **PARTE 1: 14 valores** (7 questões tipo 22/23 e 23/24, com `Min-Heaps`) + **PARTE 2: 6 valores** (3 questões × 2v sobre um mini-sistema prático usando as interfaces ADT da UC)
- **Fonte exclusiva:** Pasta `Material de estudo ED` (`Apontamentos`, `Slides`, `DataStructures`, `Fichas`, `Preparaçao Epoca Normal`, `Questões e Respostas Modelo`, `Exames Anos Anteriores`)
- **Linguagem do material:** **Java**

---

## 1. Mapa Completo de Temas e Ficheiros (Ordem de Dependência)

| # | Tema | Apontamentos | Slides | Fichas | Código (`DataStructures/src`) | Questões Modelo / Resumo |
|---|---|---|---|---|---|---|
| **T1** | **Plataforma de Coleções do Java (JCF) e Genéricos** (tipos parametrizados, *bounds*, *wildcards*, *type erasure*, invariância vs. covariância) | `Apontamentos_ED_CAP1_2.pdf` (Cap. 1–2) | `2024.ED.Aula01.pdf` | `ED.FP01.pdf` | Uso transversal de `<T>` e `Comparable` | `Dia01_21Dez_T1_JCF_e_Genericos.md`, `Resumo_Nei.md` |
| **T2** | **Tipos de Dados Abstratos (ADTs), ED Lineares vs. Não Lineares e Análise Assintótica** (tempo vs. espaço, caso médio vs. pior caso, `O`, `Ω`, `Θ`) | `Apontamentos_ED_CAP3_4.pdf` (Cap. 3–4) | `2024.ED.Aula02.pdf` | `ED.FP06.pdf` (Ex. 7) | Pacotes `ADTs/` e `exceptions/` (`EmptyCollectionException.java`, `ElementNotFoundException.java`) | `Dia01_21Dez_T2_ADTs_e_Complexidade_Assintotica.md`, `Resumo_Nei.md` |
| **T3** | **Referências e Estruturas Ligadas** (listas simplesmente ligadas, duplamente ligadas, circulares e nós sentinela) | `Apontamentos_ED_CAP5.pdf` (Cap. 5) | `2024.ED.Aula03.pdf` | `ED.FP02.pdf`, `ED.FP06.pdf` (Ex. 4–7) | `nodes/LinearNode.java`, `nodes/DoubleLinearNode.java` | `Dia01_21Dez_T3_Referencias_e_Estruturas_Ligadas.md`, `Resumo_Nei.md` |
| **T4** | **Pilhas — Stacks (LIFO)** (`StackADT`, `ArrayStack`, `LinkedStack`, `SmackStack`, avaliação Postfix, validação de parênteses/tags) | `Apontamentos_ED_CAP6.pdf` (Cap. 6) | `2024.ED.Aula04.pdf` | `ED.FP03.pdf`, `ED.FP06.pdf` (Ex. 1, 3, 8) | `ADTs/StackADT.java`, `ADTs/SmackStackADT.java`, `stack/ArrayStack.java`, `stack/ArraySmackStack.java`, `stack/LinkedStack.java` ⚠️ | `Dia02_22Dez_T4_Stacks_Pilhas.md`, `Resumo_Nei.md` |
| **T5** | **Filas — Queues (FIFO)** (`QueueADT`, `LinkedQueue`, `DoubleLinkedQueue`, `CircularArrayQueue`, cifra de César com chave repetida, Queue com 2 Stacks) | `Apontamentos_ED_CAP7.pdf` (Cap. 7) | `2024.ED.Aula05.pdf` | `ED.FP04.pdf`, `ED.FP06.pdf` (Ex. 2, 3) | `ADTs/QueueADT.java`, `queue/LinkedQueue.java`, `queue/DoubleLinkedQueue.java`, `queue/CircularArrayQueue.java` ⚠️ | `Dia02_22Dez_T5_Queues_Filas.md`, `Resumo_Nei.md` |
| **T6** | **Listas e Padrão Iterator** (`ListADT`, `OrderedListADT`, `UnorderedListADT`, listas indexadas, `Iterable`/`Iterator`, `modCount` / *fail-fast*) | `Apontamentos_ED_CAP8.pdf` (Cap. 8) | `2024.ED.Aula06.pdf` | `ED.FP05.pdf` | `ADTs/ListADT.java`, `OrderedListADT.java`, `UnorderedListADT.java`, `lists/ArrayList.java`, `ArrayOrderedList.java` ⚠️, `ArrayUnorderedList.java` ⚠️, `DoubleLinkedList.java` ⚠️, `DoubleLinkedOrderedList.java`, `DoubleLinkedUnorderedList.java` | `Dia03_23Dez_T6_Listas_e_Iteradores.md`, `Resumo_Nei.md` |
| **T7** | **Recursividade** (direta e indireta, pilha de execução, somatório, Fibonacci, Torres de Hanói, métodos recursivos em listas ligadas) | `Apontamentos_ED_CAP9.pdf` (Cap. 9) | `2024.ED.Aula07.pdf` | `ED.FP07.pdf` | *(Sem classe dedicada em `src`; código nos Apontamentos/Slides)* | `Dia03_23Dez_T7_Recursividade.md`, `Resumo_Nei.md` |
| **T8** | **Pesquisas e Ordenações** (Pesquisa Linear e Binária; `Bubble Sort`, `Selection Sort`, `Insertion Sort`, `Merge Sort`, `Quick Sort`) | `Apontamentos_ED_CAP10_11.pdf` (Cap. 10–11) | `2024.ED.Aula08.pdf` | `ED.FP08.pdf` | *(Sem classe dedicada em `src`; código nos Apontamentos/Slides)* | `Dia06_26Dez_T8_Pesquisas_e_Ordenacoes.md`, `Resumo_Nei.md` |
| **T9** | **Árvores Gerais e Árvores Binárias** (propriedades, altura/níveis, cheia vs. completa, array computacional vs. ligada, 4 travessias e reconstrução) | `Apontamentos_ED_CAP12.pdf` (Cap. 12) | `2024.ED.Aula09.pdf` | `ED.FP09.pdf` | `ADTs/BinaryTreeADT.java`, `nodes/BinaryTreeNode.java`, `tree/LinkedBinaryTree.java` ⚠️, `tree/ArrayBinaryTree.java` ⚠️ | `Dia07_27Dez_T9_Arvores_Gerais_e_Binarias.md`, `Resumo_Nei.md` |
| **T10** | **Árvores Binárias de Pesquisa (BST) e Árvores AVL** (inserção, remoção com sucessor *in-order*, degeneração, fator de equilíbrio e 4 rotações: LL, RR, LR, RL) | `Apontamentos_ED_CAP13.pdf` (Cap. 13) | `2024.ED.Aula10.pdf` | `ED.FP10.pdf` | `ADTs/BinarySearchTreeADT.java`, `ADTs/AvlTreeADT.java`, `nodes/AvlTreeNode.java`, `tree/LinkedBinarySearchTree.java`, `tree/ArrayBinarySearchTree.java` ⚠️, `tree/LinkedAvlTree.java` ⚠️, `tests/Demo.java` | `Dia08_28Dez_T10_Arvores_Binarias_Pesquisa_e_AVL.md`, `Resumo_Nei.md` |
| **T11** | **Heaps e Filas de Prioridade** (MinHeap/MaxHeap, `ArrayHeap`, `LinkedHeap`, *heapify up/down*, `Heap Sort`, `PriorityQueue`, Heap vs. BST) | `Apontamentos_ED_CAP14.pdf` (Cap. 14) | `2024.ED.Aula11.pdf` | `ED.FP11.pdf` | `ADTs/HeapADT.java`, `nodes/HeapNode.java`, `nodes/PriorityQueueNode.java`, `tree/ArrayHeap.java` ⚠️, `tree/LinkedHeap.java`, `queue/ArrayPriorityQueue.java` | `Dia09_29Dez_T11_Heaps_e_Filas_de_Prioridade.md`, `Resumo_Nei.md` |
| **T12** | **Grafos e Redes** (`GraphADT`, `NetworkADT`, matriz vs. lista de adjacências, BFS, DFS, caminho mais curto, **Dijkstra** e **MST / Prim**) | `Apontamentos_ED_CAP15.pdf` (Cap. 15) | `2024.ED.Aula12.pdf`, `2026.ED.Aula12_Capitulo_Gafos.pdf` | `ED.FP12.pdf` | `tests/GraphADT.java`, `tests/NetworkADT.java`, `tests/GraphAdjMatrix.java` ⚠️, `tests/GraphAdjList.java` (vazio) | `Dia09_29Dez_T12_Parte1_Grafos_Representacoes_BFS_DFS.md`, `Dia10_30Dez_T12_Parte2_Dijkstra_e_MST.md` |
| **T13** | **Tabelas de Hash e Hashing** (funções de hash, primos, fator de carga, colisões: encadeamento vs. endereçamento aberto, sondagem linear/quadrática, hash duplo, *tombstones* e *rehashing*) | `Apontamentos_ED_CAP16.pdf` (Cap. 16) | `2024.ED.Aula13.pdf` | `ED.FP13.pdf` *(nova 2026/27)* | *(Sem classe dedicada em `src`; código nos Apontamentos/Slides)* | `Dia10_30Dez_T13_Tabelas_de_Hash.md`, `Resumo_Nei.md` |

> **Nota (`⚠️`):** Classes em `DataStructures/src` com pequenos *bugs* ou métodos incompletos identificados na leitura inicial; durante as aulas diárias estudaremos sempre a versão correta segundo os `Apontamentos` e `Slides` e assinalaremos os erros a evitar.

---

## 2. Calendário Reorganizado — Plano Intensivo de 10 Dias (28 de dezembro de 2026 a 7 de janeiro de 2027)

> **Estratégia Reorganizada (Sem Cortar Nenhum Tema):**
> - **5 Dias de Aprendizagem Direta + Prática Tipo Exame (28 dez a 1 jan):** Estudo curto pelos dois resumos (`Resumo_Apontamentos_ED.pdf` + `Preparação para Exame - ED.pdf` págs. 6–39) seguido logo de exercícios tipo **Parte 1 (14v)** e treino de sintaxe Java das ADTs da **Parte 2 (6v)** todos os dias.
> - **5 Dias de Simulação Intensiva de Exames (2 a 6 jan):** Exames reais recentes (`22/23`, `23/24`, `24/25`) + **3 Exames Modelo** no formato oficial `Parte 1 + Parte 2` de 2026/2027.

### Fase 1 — Todos os Temas + Sintaxe Java das ADTs (28 de dezembro a 1 de janeiro)

| Data | Duração | Temas do Dia (T1 a T13 completos) | Foco Parte 1 (14v) & Parte 2 (6v — Sintaxe Java) | Material de Treino | Estado |
|---|---|---|---|---|---|
| **28 dez (seg)** | ~5h | **T1 a T6:** Genéricos/JCF, ADTs, **`Big-O`**, Listas Ligadas (Simples/Duplas/Circulares/Sentinelas), `Stacks`, `Queues` e `Listas` + **`Iterator` (`modCount`)** | **P1:** Tabelas `Big-O` de listas/filas e escolha de ADT<br>**P2 (Sintaxe Java):** Métodos de `StackADT`, `QueueADT`, `UnorderedListADT`, `OrderedListADT` e `for-each`/`Iterator` (resolver Parte 2 do `Exame Modelo Oficial`) | `Resumo_Apontamentos_ED.pdf` (Cap. 1–8) + `Dia01` a `Dia03` + `ExameModelo` Oficial | ⏳ Hoje |
| **29 dez (ter)** | ~5h | **T7 + T8:** **Recursividade** (*Call Stack*, Fibonacci, Hanói) + **Pesquisas** (Linear/Binária) e **Ordenações** (`Bubble`, `Selection`, `Insertion`, `Merge`, `Quick Sort`) | **P1:** Ciclos `for` aninhados (`Big-O`), pior caso/pivô do `Quicksort`, comparação de ordenações e pesquisa binária em listas ligadas<br>**P2:** Leitura/traçagem de métodos recursivos e listas ordenadas | `Resumo_Apontamentos_ED.pdf` (Cap. 9–11) + `Dia03_T7` e `Dia06_T8` | ⏳ Pendente |
| **30 dez (qua)** | ~5h | **T9 + T10:** **Árvores Gerais e Binárias** (fórmulas `d` e `n`, Cheia vs. Completa, 4 Travessias, Reconstrução) + **BST** e **Árvores AVL** (4 Rotações!) | **P1 (~5 val. certos no exame!):** Travessias, reconstruir árvore (`Pré + Em-ordem`), remoção em BST (sucessor *in-order*) e **treino intensivo das 4 Rotações AVL**<br>**P2:** `BinarySearchTreeADT` e `iteratorInOrder()` | `Resumo_Apontamentos_ED.pdf` (Cap. 12–13) + `Preparação` (págs. 37–39) + `Dia07_T9` e `Dia08_T10` | ⏳ Pendente |
| **31 dez (qui)** *(Ano Novo)* | ~2h30–3h | **T11:** **`Min-Heaps` e Filas de Prioridade** *(destaque explícito do professor!)* | **P1:** Inserção (*bubble-up*), `removeMin()` (*sink-down*), diagnosticar `Min-Heap` a meio de uma operação inconsistente e comparar `Min-Heap` vs. `BST`<br>**P2:** Sintaxe Java de `HeapADT` (`findMin` antes de `removeMin`!) | `Resumo_Apontamentos_ED.pdf` (Cap. 14) + `Dia09_T11` | ⏳ Pendente |
| **1 jan (sex)** *(início mais tarde)* | ~3h30 | **T12 + T13:** **Grafos** (Lista/Matriz de Adjacências, `BFS`, `DFS`, `MST`, `Dijkstra`) + **Tabelas de Hash** (`λ`, primos, Encadeamento vs. Sondagem Linear/Hash Duplo, *tombstones*)<br>*(Fim de 100% da matéria!)* | **P1 (~3–5 val. no exame!):** `BFS`/`DFS` por ordem alfabética, converter Lista ↔ Matriz, desenhar `MST` e `Dijkstra`, colisões em Hashing<br>**P2:** `GraphADT` / `NetworkADT` (`BFS` vs. `Dijkstra`) | `Resumo_Apontamentos_ED.pdf` (Cap. 15–16) + `Dia09_T12` e `Dia10_T12..T13` | ⏳ Pendente |

---

### Fase 2 — Simulação Real de Exames e Exames Modelo (2 a 6 de janeiro de 2027)

> **Regra desta fase:** Exames feitos com **tempo contado e sem consulta**. Corrijo dando nota separada para **Parte 1 (/14)** e **Parte 2 (/6)** e revemos só o que errares! *(Nota: evita ler as págs. 40–44 de `Preparação para Exame - ED.pdf` até dia 5 jan, pois contêm o Exame EN 24/25 resolvido!).*

| Data | Exame Principal (Real Recente) | Exame Modelo Completo (2h: Parte 1 + Parte 2) | Foco | Estado |
|---|---|---|---|---|
| **2 jan (sáb)** | `Exames Anos Anteriores/EN/Exame_EN_ED_22_23.pdf` | `exames modelo/Exame_Modelo_1_Enunciado.pdf` | Primeiro teste completo `14v + 6v` | 🔒 Reservado |
| **3 jan (dom)** | `Exames Anos Anteriores/EN/Exame_EN_ED_23_24.pdf` | `exames modelo/Exame_Modelo_2_Enunciado.pdf` | `Quicksort`, `Heap`, `AVL`, `Grafos` e P2 | 🔒 Reservado |
| **4 jan (seg)** | `Exames Anos Anteriores/ER/Exame_ER_ED_23_24.pdf` | `exames modelo/Exame_Modelo_3_Enunciado.pdf` | Casos-limite (`Heap` intermédia, `MST`, `AVL` dupla, P2) | 🔒 Reservado |
| **5 jan (ter)** | `Exames Anos Anteriores/EN/Exame_EN_ED_24_25.pdf` | `Exames Anos Anteriores/EN/Exame_EN_ED_12_13.pdf` *(extra)* | Revisão teórica alargada + `Dijkstra` | 🔒 Reservado |
| **6 jan (qua)** | `Exames Anos Anteriores/ER/Exame_ER_ED_24_25.pdf` | Revisão cirúrgica final de erros + catálogo de métodos ADT | Afinar detalhes finais antes do exame | 🔒 Reservado |
| **7 jan (qui)** | 🎯 **EXAME OFICIAL DE ESTRUTURAS DE DADOS** | **2026/2027 (2h: Parte 1 [14v] + Parte 2 [6v])** | — | 🎯 Dia D |

---

## 3. Estrutura de Cada Dia de Estudo (Adaptada a 14v Teórico + 6v Prático) e Regras de Reorganização

Como o exame deste ano vale **14 valores de componente teórica (70%)** e **6 valores de componente prática (30%)**, cada dia de estudo equilibra o treino nessa mesma proporção:

1. **Revisão curta inicial (15–20 min):** Focada nos erros/dificuldades do dia anterior (exceto no Dia 1).
2. **Explicação simples + Exemplo + Código Java:**
   - **Foco Teórico (peso 14/20):** Definições precisas, propriedades, *trade-offs* (memória vs. tempo), comparações diretas entre estruturas/algoritmos, escolha justificada do ADT ideal e traçagens passo a passo (árvores, AVL, heaps, grafos, ordenações).
   - **Foco Prático (peso 6/20):** Implementação em **Java** dos métodos-chave (manipulação de nós/apontadores, recursividade, ADTs, iteradores, funções de hash), usando a terminologia dos `Apontamentos`/`Slides` e alertando para os *bugs* em `DataStructures/src`.
3. **Tabela de Complexidades Assintóticas:** Tempo (melhor/médio/pior caso) e espaço das operações principais — fundamental para os 14 valores teóricos.
4. **Prática Ativa (Teórica + Prática):** Exercícios conceptuais/traçagem (estilo 14v) + exercícios de código Java das `Fichas` e questões modelo/propostas (estilo 6v) — **espero sempre pela tua resposta antes de mostrar a solução**.
5. **Fecho do Dia:** 5 perguntas rápidas de verificação (predominância teórica/comparativa + leitura/escrita rápida de código) + atualização da secção **Registo Diário** abaixo.
6. **Fase de Exames (1 a 6 jan):** Na correção de cada exame, além da cotação original do enunciado, darei também a **nota estimada reponderada para a escala 14v Teórico + 6v Prático** para saberes exatamente onde estás em cada componente.
7. **Contingência (se falhares um dia):** Nenhum tema é cortado — redistribuímos a carga pelos dias seguintes (aproveitando margem nos dias 24/31 dez ou alargando ~45–60 min nos dias úteis seguintes) mantendo todos os 13 temas concluídos antes da Fase de Exames.

---

## 4. Registo Diário de Progresso e Dificuldades (Plano Reorganizado 28 dez – 6 jan)

*(Esta secção será atualizada no final de cada sessão de estudo)*

- **21 a 27 dez:** *(Ausente — todos os temas reagendados para 28 dez – 1 jan sem cortes)*
- **28 dez (T1–T6 + Sintaxe Java Parte 2):** *(Por iniciar)*
- **29 dez (T7–T8 Recursividade e Ordenações):** *(Por iniciar)*
- **30 dez (T9–T10 Árvores, BST e AVL):** *(Por iniciar)*
- **31 dez (T11 Min-Heaps e PriorityQueue):** *(Por iniciar)*
- **1 jan (T12–T13 Grafos e Hashing):** *(Por iniciar)*
- **2–6 jan (Fase de Exames):** *(Por iniciar)*
