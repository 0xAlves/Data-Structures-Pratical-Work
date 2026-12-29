# Fuga do Vulcão — implementação

Jogo de consola em Java 17 (Maven) para o trabalho prático de Estruturas de Dados.
Todas as coleções usadas pelo jogo são as estruturas desenvolvidas nas aulas
(pacote `datastructures`); não é usada nenhuma coleção de `java.util`.

## Como correr

```bash
mvn package
```

```bash
java -jar target/fuga-do-vulcao.jar
```

O menu principal permite: **1** modo manual, **2** modo simulação, **3** editor de mapas,
**4** validar um ficheiro de mapa, **0** sair. O modo é escolhido em tempo de execução
(não é preciso recompilar).

Opções de linha de comandos (todas opcionais):

| Opção | Significado |
| --- | --- |
| `--simular <mapa.json>` | corre o modo simulação nesse mapa e termina |
| `--validar <mapa.json>` | valida o mapa, lista todos os erros e termina |
| `--mapas <pasta>` | pasta dos mapas (por omissão `mapas`) |
| `--estados <pasta>` | pasta onde são escritos os `estado-NNNN.json` (por omissão `../fuga-do-vulcao-visualizador/estados`, ou `estados` se essa não existir) |
| `--relatorios <pasta>` | pasta dos relatórios finais (por omissão `relatorios`) |
| `--atraso <ms>` | pausa entre turnos na simulação |

Exemplo:

```bash
java -jar target/fuga-do-vulcao.jar --simular mapas/ilha-grande.json
```

Em Windows, se os acentos aparecerem mal na consola, correr com
`java -Dstdout.encoding=UTF-8 -jar target/fuga-do-vulcao.jar` (ou `chcp 65001`).

### Visualizador

O visualizador dos docentes está na pasta `fuga-do-vulcao-visualizador/` na raiz do repositório.
Quando o jogo é corrido a partir da pasta `demo`, os estados (`estado-NNNN.json`, formato 1.0)
são escritos **diretamente** em `../fuga-do-vulcao-visualizador/estados/`, que é a pasta que o
visualizador monitoriza. Se essa pasta não existir, usa-se `estados/` (ou a pasta dada em `--estados`).
No início de cada jogo os estados antigos são apagados e o visualizador deteta a partida nova.

1. Abrir `fuga-do-vulcao-visualizador/visualizador/index.html` no Chrome ou Edge.
2. Carregar em **📂 Monitorizar pasta** e escolher `fuga-do-vulcao-visualizador/estados/`.
3. Correr o jogo a partir de `demo` (por exemplo, com uma pausa entre turnos para ver a partida a decorrer):

   ```bash
   java -jar target/fuga-do-vulcao.jar --simular mapas/ilha-grande.json --atraso 1500
   ```

Para rever uma partida já terminada, usar **📄 Abrir ficheiros** e escolher os `estado-*.json`.
Em Firefox/Safari: correr `jwebserver` na pasta do visualizador e abrir `http://localhost:8000/visualizador/`.

### Testes e JavaDoc

```bash
mvn test
```

```bash
mvn javadoc:javadoc
```

A documentação fica em `target/site/apidocs`.

## Organização do código

| Pacote | Conteúdo |
| --- | --- |
| `datastructures.ADTs` | interfaces das aulas (sem alterações) + `DynamicNetworkADT` (extensão) |
| `datastructures.implementations` | listas, pilha, fila, árvore/heap e grafo (`Network`) |
| `pt.ipp.estg.model` | domínio: `Location`, `Trail`, `Survivor`, `Resource`, `HazardEvent`, `GameRules`, `GameMap` |
| `pt.ipp.estg.game` | motor do jogo (`Game`), agente automático (`SimpleAgent`), registos auxiliares |
| `pt.ipp.estg.json` | parser/escritor JSON próprio |
| `pt.ipp.estg.io` | `MapLoader` (com validação), `MapWriter`, `StateWriter` (visualizador), `ReportWriter` |
| `pt.ipp.estg.ui` | menus de consola, modo manual, modo simulação, editor de mapas |

## Estruturas de dados usadas e porquê

| Requisito | Estrutura | Justificação |
| --- | --- | --- |
| Mapa com caminhos que mudam | `Network<Location>` (matriz de adjacências com pesos) | bloquear = peso ∞, aumentar custo = alterar peso, criar = nova aresta, tudo em O(1) |
| Caminho mais curto (recalculado sempre que o mapa muda) | Dijkstra em `Network` com `ArrayHeap` | recalculado a cada consulta, logo reflete o mapa atual; filtro `VertexFilter` limita a locais conhecidos |
| Sobrevivente mais urgente | `ArrayHeap<UrgencyEntry>` (min-heap) | chave = prazo absoluto (turno atual + urgência); como todas as urgências descem 1 por turno, a ordem nunca muda e não é preciso reordenar. Entradas inválidas (resgatado/perdido) são descartadas ao consultar (*lazy deletion*) |
| Local visitado mais próximo da extração | `ArrayHeap<VisitedEntry>` | o custo é calculado na 1.ª visita e inserido; consultar é `findMin` sem percorrer locais |
| Eventos por ordem | `LinkedQueue<HazardEvent>` | FIFO; ordenados por turno no carregamento (empates mantêm a ordem do ficheiro) |
| Recursos LIFO | `LinkedStack<Resource>` | só se pode usar o recurso do topo |
| Desfazer último movimento | `LinkedStack<MoveRecord>` | guarda o estado anterior (local, tempo, corda) |
| Registo cronológico de decisões | `ArrayUnorderedList<Decision>` | `addToRear` mantém a ordem cronológica |
| Listas de locais, caminhos, sobreviventes | `ArrayUnorderedList` / `ArrayOrderedList` | listagens e ordenação de nomes de ficheiros |

### Correções feitas a código das aulas

- `LinkedStack.pop` perdia todos os elementos (cortava a ligação antes de avançar o topo).
- `ArrayHeap.removeMin`/`heapifyRemove` podiam aceder fora dos limites e usar elementos já removidos.
- `ArrayList`/`ArrayUnorderedList`/`ArrayOrderedList` não incrementavam `modCount` nas inserções.

As interfaces (`*ADT`) não foram alteradas; `GraphADT`/`NetworkADT` apenas mudaram de pacote.

## Regras e valores

Todos os valores são configuráveis no objeto `regras` do mapa; entre parênteses o valor por omissão.

- **Resgatar** custa `custoResgate` (2) de tempo; o sobrevivente vale `valor` pontos.
- **Água**: +`aguaTempo` (5) de tempo.
- **Corda**: o próximo movimento custa menos `cordaPercentagem` % (50 %, arredondado para cima).
- **Kit médico**: +`kitMedicoTurnos` (3) turnos ao sobrevivente disponível mais urgente no local atual.
- **Recurso não usado** no fim: `valorRecurso` (2) pontos cada.
- **Evento sofrido**: −`penalizacaoEvento` (3) pontos. Um evento é "sofrido" quando bloqueia ou encarece
  um caminho que toca no local onde o jogador está. Criar um caminho nunca é sofrido.
- Aumento de custo: `ceil(custo × (100 + p) / 100)`; custos são inteiros ≥ 1.
- Eventos cujo caminho já não existe (ou `CRIAR_CAMINHO` sobre um caminho existente) são ignorados e registados como tal.
- Uma ação que falha não gasta turno; o tempo nunca fica negativo.
- **Vitória**: chegar à extração (mesmo com tempo 0). **Derrota**: tempo 0 fora da extração, desistir,
  ou ficar "preso" (sem eventos futuros, sem ação útil possível).
- **Pontuação final** = soma dos valores dos resgatados + recursos não usados − penalizações.
- O jogador só conhece os locais visitados e os vizinhos destes; as consultas de rota usam apenas locais conhecidos.
  O agente automático planeia sobre o mapa completo (decisão documentada).

## Formato do mapa (JSON)

```json
{
  "nome": "Figura 1",
  "tempoInicial": 15,
  "partida": "praia",
  "extracao": "extracao",
  "regras": { "custoResgate": 2, "aguaTempo": 5, "cordaPercentagem": 50,
              "kitMedicoTurnos": 3, "valorRecurso": 2, "penalizacaoEvento": 3 },
  "locais": [
    { "id": "vila", "nome": "Vila", "descricao": "...", "x": 1, "y": 0,
      "sobreviventes": [ { "id": "s1", "nome": "Ana", "urgencia": 3, "valor": 10 } ],
      "recursos": [ { "id": "agua1", "tipo": "AGUA", "descricao": "Garrafa" } ] }
  ],
  "caminhos": [ { "origem": "praia", "destino": "vila", "custo": 2 } ],
  "eventos": [
    { "turno": 4, "tipo": "BLOQUEAR", "origem": "floresta", "destino": "penhasco" },
    { "turno": 5, "tipo": "AUMENTAR_CUSTO", "origem": "a", "destino": "b", "percentagem": 50 },
    { "turno": 6, "tipo": "CRIAR_CAMINHO", "origem": "a", "destino": "c", "custo": 3 }
  ]
}
```

Tipos de recurso: `AGUA`, `CORDA`, `KIT_MEDICO`. O carregador valida tudo de uma vez
(ids repetidos, referências inexistentes, valores negativos, tipos errados, ...) e mostra a lista completa de erros.

Mapas incluídos: `mapas/figura1.json` (exemplo do enunciado), `mapas/ilha-grande.json`
(baseado no exemplo do visualizador) e `mapas/invalido-exemplo.json` (para demonstrar a validação).

## Relatório final

No fim de cada jogo é gravado `relatorios/relatorio-<mapa>-<modo>-<data>.json` com o percurso,
todas as decisões por ordem, sobreviventes resgatados/perdidos, eventos sofridos/processados,
recursos usados/não usados e a decomposição da pontuação.
