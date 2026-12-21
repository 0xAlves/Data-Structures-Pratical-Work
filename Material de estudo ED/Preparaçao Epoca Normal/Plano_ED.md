# Plano de Estudo — Estruturas de Dados (Exame: 7 de janeiro de 2027)

- **Data de início:** 21 de dezembro de 2026
- **Data do exame:** 7 de janeiro de 2027 (duração típica das provas: **1h30m**, sem consulta)
- **Estrutura do Exame 2026/2027:** **14 valores Teórico (70%) + 6 valores Prático (30%)**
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

## 2. Calendário de Estudo (21 de dezembro de 2026 a 7 de janeiro de 2027)

### Fase 1 — Aprendizagem e Prática de Todos os Temas (21 a 31 de dezembro)

| Data | Tipo de Dia | Duração | Temas e Foco Principal | Prática (Fichas + Questões) | Estado |
|---|---|---|---|---|---|
| **21 dez (seg)** | Estudo normal | ~5h | **T1 + T2 (2h):** JCF, Genéricos, ADTs, ED Lineares vs. Não Lineares e Complexidade Assintótica (`O`, `Ω`, `Θ`)<br>**T3 (3h):** Referências, Listas Simplesmente/Duplamente Ligadas, Circulares e Nós Sentinela | `ED.FP01`, `ED.FP02`, `ED.FP06` (Ex. 4–7) + `Dia01_21Dez_T1..T3.md` | ⏳ Pendente |
| **22 dez (ter)** | Estudo normal | ~5h | *Revisão Dia 1 (20m)*<br>**T4 (2h20):** Stacks (`ArrayStack`, `LinkedStack`, `SmackStack`, Postfix, Validação de Parênteses/Tags)<br>**T5 (2h20):** Queues (`LinkedQueue`, `CircularArrayQueue`, Cifra, Queue com 2 Stacks, Merge) | `ED.FP03`, `ED.FP04`, `ED.FP06` (Ex. 1–3, 8) + `Dia02_22Dez_T4..T5.md` | ⏳ Pendente |
| **23 dez (qua)** | Estudo normal | ~5h | *Revisão Dia 2 (20m)*<br>**T6 (2h40):** Listas (`Ordered`, `Unordered`, `Indexed`) e Padrão `Iterator` (`modCount` / *fail-fast*)<br>**T7 (2h00):** Recursividade (Call Stack, Fibonacci, Torres de Hanói, Métodos Recursivos em Listas Ligadas) | `ED.FP05`, `ED.FP07` + `Dia03_23Dez_T6..T7.md` | ⏳ Pendente |
| **24 dez (qui)** | Revisão leve | 1h | **Consolidação do Bloco Linear e Recursivo (T1–T7):** Revisão dos pontos de dificuldade registados nos Dias 1–3 e treino rápido de tabelas de complexidade | `Dia04_24Dez_Revisao_Bloco_Linear_e_Recursivo.md` | ⏳ Pendente |
| **25 dez (sex)** | **Folga (Natal)** | 0h | Descanso total | — | 🎄 Folga |
| **26 dez (sáb)** | Estudo normal | ~5h | *Revisão pós-Natal (20m)*<br>**T8 (4h40):** Pesquisa Linear e Binária (array vs. lista ligada) + Ordenações (`Bubble`, `Selection`, `Insertion`, `Merge Sort`, `Quick Sort`: pivôs, pior caso, estabilidade, espaço vs. tempo) | `ED.FP08` + `Dia06_26Dez_T8_Pesquisas_e_Ordenacoes.md` | ⏳ Pendente |
| **27 dez (dom)** | Estudo normal | ~5h | *Revisão Dia 6 (20m)*<br>**T9 (4h40):** Árvores Gerais e Binárias (propriedades matemáticas, altura/nós, cheia vs. completa, `LinkedBinaryTree` vs. `ArrayBinaryTree`, 4 travessias e reconstrução de árvores) | `ED.FP09` + `Dia07_27Dez_T9_Arvores_Gerais_e_Binarias.md` | ⏳ Pendente |
| **28 dez (seg)** | Estudo normal | ~5h | *Revisão Dia 7 (20m)*<br>**T10 — Parte 1 (2h10):** Árvores Binárias de Pesquisa (BST: inserção, remoção com sucessor *in-order*, degeneração)<br>**T10 — Parte 2 (2h30):** Árvores AVL (fator de equilíbrio e treino intensivo das 4 rotações simples e duplas) | `ED.FP10` + `Dia08_28Dez_T10_Arvores_Binarias_Pesquisa_e_AVL.md` | ⏳ Pendente |
| **29 dez (ter)** | Estudo normal | ~5h | *Revisão Dia 8 (20m)*<br>**T11 (2h40):** Heaps (Min/MaxHeap, `ArrayHeap`, `LinkedHeap`, *heapify*, `Heap Sort`), `PriorityQueue` e comparação Heap vs. BST<br>**T12 — Parte 1 (2h00):** Grafos Base (terminologia, Matriz vs. Lista de Adjacências, complexidades, BFS e DFS) | `ED.FP11`, `ED.FP12` (Ex. 1–2) + `Dia09_29Dez_T11..T12_Parte1.md` | ⏳ Pendente |
| **30 dez (qua)** | Estudo normal | ~5h | *Revisão Dia 9 (20m)*<br>**T12 — Parte 2 (2h30):** Caminho mais curto (BFS e **Algoritmo de Dijkstra**) e Árvore Geradora Mínima (**MST / Prim**)<br>**T13 (2h10):** **Tabelas de Hash** (funções de hash, primos, fator de carga, encadeamento vs. endereçamento aberto, sondagem linear/quadrática, hash duplo, *tombstones*, *rehashing*)<br>*(Fim de toda a matéria nova!)* | `ED.FP12` (Ex. 3–6 e Parte II), `ED.FP13` + `Dia10_30Dez_T12_Parte2..T13.md` | ⏳ Pendente |
| **31 dez (qui)** | Revisão geral leve | ~1h–1h30 | **Revisão Global (Ano Novo):** Tabela-mestre de complexidades Big-O, guia rápido *"Qual o ADT mais apropriado para..."* e revisão das dificuldades acumuladas de T1 a T13 | `Dia11_31Dez_Revisao_Global_Exame_14T_6P.md` | ⏳ Pendente |

---

### Fase 2 — Simulação Real de Exames (1 a 6 de janeiro de 2027)

> **Regra desta fase:** Estes **6 exames completos** ficam **reservados e intocados** até ao respetivo dia. Em cada dia fazes o exame com **tempo contado (1h30m) e sem consulta/ajuda**. No final, corrijo, dou-te a **nota estimada (0–20 valores)** e revemos apenas o que errares. *(O `Exame_EN_ED_17_18.pdf` fica também guardado sem spoilers como exame extra/suplente).*

| Data | Exame Reservado | Época / Ano | Duração | Nota Estimada | Tópicos a Rever Pós-Exame | Estado |
|---|---|---|---|---|---|---|
| **1 jan (sex)** *(início mais tarde)* | `Exames Anos Anteriores/EN/Exame_EN_ED_12_13.pdf` | Época Normal 2012/2013 | 1h30m | — | — | 🔒 Reservado |
| **2 jan (sáb)** | `Exames Anos Anteriores/EN/Exame_EN_ED_22_23.pdf` | Época Normal 2022/2023 | 1h30m | — | — | 🔒 Reservado |
| **3 jan (dom)** | `Exames Anos Anteriores/EN/Exame_EN_ED_23_24.pdf` | Época Normal 2023/2024 | 1h30m | — | — | 🔒 Reservado |
| **4 jan (seg)** | `Exames Anos Anteriores/ER/Exame_ER_ED_23_24.pdf` | Época de Recurso 2023/2024 | 1h30m | — | — | 🔒 Reservado |
| **5 jan (ter)** | `Exames Anos Anteriores/EN/Exame_EN_ED_24_25.pdf` *(nota: na Q6b falta o grafo no impresso original; fornecerei/indicaremos critério antes de iniciar)* | Época Normal 2024/2025 | 1h30m | — | — | 🔒 Reservado |
| **6 jan (qua)** | `Exames Anos Anteriores/ER/Exame_ER_ED_24_25.pdf` | Época de Recurso 2024/2025 | 1h30m | — | — | 🔒 Reservado |
| **7 jan (qui)** | 🎯 **EXAME OFICIAL DE ESTRUTURAS DE DADOS** | **2026/2027** | — | — | — | 🎯 Dia D |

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

## 4. Registo Diário de Progresso e Dificuldades

*(Esta secção será atualizada no final de cada sessão de estudo)*

- **21 dez:** *(Por iniciar)*
- **22 dez:** *(Por iniciar)*
- **23 dez:** *(Por iniciar)*
- **24 dez:** *(Por iniciar)*
- **26 dez:** *(Por iniciar)*
- **27 dez:** *(Por iniciar)*
- **28 dez:** *(Por iniciar)*
- **29 dez:** *(Por iniciar)*
- **30 dez:** *(Por iniciar)*
- **31 dez:** *(Por iniciar)*
- **1–6 jan (Exames):** *(Por iniciar)*
