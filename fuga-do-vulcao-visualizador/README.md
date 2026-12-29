# Fuga do Vulcão — visualizador de estados

Material de apoio ao trabalho prático de Estruturas de Dados (LEI / LSIRC, ESTG, 2026/2027).

O jogo escreve um ficheiro JSON com o estado completo da partida no fim de cada turno. Uma página HTML monitoriza essa pasta e mostra a partida a decorrer: mapa da ilha, posição do jogador, caminhos bloqueados e criados, sobreviventes, recursos, consultas e histórico. Também verifica a coerência de cada estado com o anterior.

O código dos alunos não depende de nenhuma biblioteca nossa. O único contrato é o formato dos ficheiros.

## Conteúdo

```
schema/estado-jogo.schema.json   esquema JSON (formato 1.0)
docs/formato-estado.md           descrição do formato para os alunos, com exemplo e código Java
docs/manual-visualizador.md      manual do visualizador: o significado de cada elemento visual
visualizador/index.html          visualizador (um único ficheiro, sem dependências)
reprodutor/src/ReprodutorEstados.java
                                 app Java que simula um jogo a correr, copiando estados para a pasta monitorizada
exemplos/figura1-vitoria/        a partida do exemplo do enunciado (6 estados)
exemplos/figura1-derrota/        o mesmo mapa, com escolhas que levam à derrota
exemplos/ilha-grande/            partida maior (13 estados) com todos os tipos de evento, os três recursos e sobreviventes perdidos
estados/                         pasta monitorizada (vazia)
```

## Demonstração em 3 passos

Requisitos: JDK 17 ou superior (o `jwebserver` referido abaixo precisa do 18+), e Chrome ou Edge.

1. Abrir `visualizador/index.html` no Chrome ou Edge (duplo clique).
2. Carregar em **📂 Monitorizar pasta** e escolher a pasta `estados/` deste projeto. O browser pede autorização para ler a pasta.
3. Na raiz do projeto, correr:

   ```
   java reprodutor/src/ReprodutorEstados.java exemplos/ilha-grande estados 1500
   ```

Os estados vão aparecendo no visualizador, um a cada 1,5 s. Outras opções:

```
java reprodutor/src/ReprodutorEstados.java exemplos/figura1-vitoria estados 2000
java reprodutor/src/ReprodutorEstados.java exemplos/ilha-grande estados 1000 --repetir
```

Ao começar, o reprodutor limpa a pasta `estados/`, e o visualizador deteta automaticamente que começou uma partida nova.

No VS Code, o reprodutor também se corre pela configuração **Reprodutor (ilha-grande)** em *Run and Debug* (`.vscode/launch.json`).

## Outros browsers (Firefox, Safari)

A monitorização direta de pastas só existe no Chrome e no Edge. Há duas alternativas:

- **Servir o projeto com o servidor que vem com o JDK.** Na raiz do projeto, correr `jwebserver` e abrir `http://localhost:8000/visualizador/`. Depois, usar **🌐 Monitorizar estados/** e aceitar o caminho proposto (`../estados/`).
- **Rever uma partida já terminada:** **📄 Abrir ficheiros** (ou arrastar os ficheiros para a página) e escolher os `estado-*.json`.

## Controlos do visualizador

O significado de cada elemento está em [`docs/manual-visualizador.md`](docs/manual-visualizador.md) e também no próprio visualizador, no botão **❓ Legenda** (tecla L).

- **Linha temporal** (rodapé): permite andar para trás e para a frente nos estados recebidos. Também funciona com as teclas ← → e com a barra de espaço (reproduzir/pausar).
- **Ao vivo**: acompanha sempre o estado mais recente. Desliga-se sozinho quando o utilizador recua na linha temporal.
- **Mapa completo**: por omissão, só se mostram os locais conhecidos (visitados e adjacentes), como no jogo. A extração, a partida e os locais do caminho mais curto aparecem sempre, esbatidos. Com esta opção ligada, mostra-se tudo.
- **Caminho mais curto**: realça o percurso indicado em `consultas.caminhoMaisCurto`. Este caminho é calculado só sobre os locais conhecidos, por isso só aparece quando o jogador já conhece um caminho até à extração, e muda à medida que descobre novos locais.
- **Histórico de decisões** (barra lateral): clicar numa linha salta para esse turno.

No mapa:
- etiqueta castanha: custo do caminho;
- etiqueta laranja `4→6`: custo aumentado por um evento;
- caminho verde-azulado tracejado: caminho criado por um evento;
- caminho vermelho com ✕: caminho bloqueado;
- número em cima de um local: turnos restantes de um sobrevivente (✓ resgatado, ✕ perdido); o contorno tracejado vermelho marca o mais urgente.

## Exemplos: valores usados

Os exemplos foram gerados por um simulador das regras do enunciado, com estes valores (que no trabalho são definidos por cada grupo):

| Parâmetro | Valor |
|---|---|
| Custo do resgate | 2 |
| Água | +5 de tempo |
| Corda | −50% no custo do próximo movimento |
| Kit médico | +3 turnos para um sobrevivente no local atual |
| Valor de cada recurso não usado | 2 pontos |
| Penalização por evento sofrido | 3 pontos |

`ilha-grande` mostra, entre outras coisas:

- um aumento de custo (turno 3);
- um caminho novo que torna conhecido um local (turno 5);
- um evento ignorado por o caminho já estar bloqueado (turno 9);
- um evento sofrido (turno 8);
- o kit médico a salvar a Mineira;
- a água e a corda usadas pela ordem inversa em que foram apanhadas;
- no turno 10, o "local visitado mais próximo da extração" com um valor desatualizado (8, quando o custo real já é 12), como o enunciado prevê.

## Para integrar no enunciado

> Em ambos os modos de jogo, a aplicação deve escrever o estado da partida no formato descrito em `formato-estado.md` (ficheiros `estado-NNNN.json`, um por turno, mais o estado inicial), numa pasta configurável. Este formato permite acompanhar e rever as partidas com o visualizador disponibilizado pelos docentes.
