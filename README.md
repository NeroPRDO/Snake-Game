# Snake Game Java Swing

> Jogo Snake completo, desenvolvido em Java Swing com renderização customizada, movimentação por teclado, maçã aleatória, crescimento da cobra e gerenciamento por Maven.

---

![Demonstração do Snake](./assets/snake-demo.gif)

---

## Descrição do Projeto

Este projeto reproduz o clássico **Snake Game**, oferecendo:

- Controle da cobra pelas **setas do teclado**;
- Crescimento da cobra ao comer a maçã;
- Geração aleatória da maçã em nova posição a cada coleta;
- Sistema de **pontuação** e contador de maçãs coletadas;
- **Game Over** ao bater na parede ou no próprio corpo;
- Reinício rápido com a tecla **R**;
- Aumento progressivo da velocidade conforme a partida evolui.

---

## Pré-requisitos

Antes de rodar o projeto, certifique-se de ter instalado:

- **Java JDK 21** ou superior;
- **Apache Maven 3.6+**;
- **NetBeans IDE** (opcional, mas recomendado se você quiser abrir e editar o projeto visualmente).

---

## Estrutura do Projeto

```text
snake-game-netbeans/
├── nbactions.xml                  # Ações de execução para o NetBeans
├── pom.xml                        # Configuração do Maven
├── README.md                      # Este documento
├── RUN_SEM_NETBEANS.md            # Execução manual pelo terminal
└── src/
   └── main/
      └── java/
         └── ds131/
            └── pedro/
               └── snakegame/
                  ├── Direction.java              # Enum das direções
                  ├── GameFrame.java              # Janela principal
                  ├── GamePanel.java              # Renderização + lógica do jogo
                  └── SnakeGameApplication.java   # Classe principal
```

---

## Como Compilar e Executar

### Comandos Maven

1. Clone o repositório:

```bash
git clone https://github.com/NeroPRDO/SEU_REPOSITORIO_AQUI.git
cd snake-game-netbeans
```

2. Compile o projeto:

```bash
mvn clean compile
```

3. Execute a aplicação:

```bash
mvn exec:java -Dexec.mainClass="ds131.pedro.snakegame.SnakeGameApplication"
```

### Via NetBeans

1. Abra o NetBeans.
2. Vá em **File > Open Project**.
3. Selecione a pasta `snake-game-netbeans`.
4. Aguarde o NetBeans carregar o `pom.xml`.
5. Clique em **Run Project**.

---

## Modo de Jogo e Mecânicas

1. **Início da partida**
   - O jogo inicia com a cobra no centro do tabuleiro.
   - A direção inicial é para a direita.

2. **Movimentação**
   - **Seta para cima**: sobe
   - **Seta para baixo**: desce
   - **Seta para a esquerda**: vai para a esquerda
   - **Seta para a direita**: vai para a direita

3. **Comer maçã**
   - Quando a cabeça da cobra encosta na maçã:
     - a cobra cresce;
     - a pontuação aumenta;
     - a maçã aparece em outro lugar;
     - o jogo pode ficar um pouco mais rápido.

4. **Game Over**
   - A partida termina quando:
     - a cobra bate na parede;
     - a cobra bate no próprio corpo.

5. **Reinício**
   - Pressione **R** para começar uma nova partida.

---

## Customização Visual

Você pode alterar facilmente o visual do jogo no arquivo `GamePanel.java`.

### 1. Tamanho do tabuleiro

```java
private static final int COLUMNS = 24;
private static final int ROWS = 24;
```

### 2. Tamanho dos blocos

```java
private static final int TILE_SIZE = 25;
```

### 3. Velocidade inicial

```java
private static final int INITIAL_DELAY_MS = 120;
```

### 4. Cores principais

Os métodos que controlam o visual são:

- `drawHud(...)`
- `drawBoard(...)`
- `drawSnake(...)`
- `drawApple(...)`
- `drawCenteredMessage(...)`

---

## Detalhes de Implementação

- **`Direction`**: enum com as direções possíveis da cobra;
- **`SnakeGameApplication`**: inicia o jogo com `SwingUtilities.invokeLater(...)`;
- **`GameFrame`**: configura a janela principal;
- **`GamePanel`**:
  - desenha o tabuleiro usando `paintComponent(...)`;
  - controla a cobra com `KeyListener`;
  - atualiza o loop do jogo com `Timer`;
  - gera maçãs em posições válidas;
  - detecta colisões com corpo e parede;
  - controla score, velocidade e estado de Game Over.

---

## Possíveis Melhorias Futuras

- Tela inicial com botão de começar;
- Sistema de pausa;
- Recorde salvo em arquivo local;
- Efeitos sonoros;
- Skins diferentes para a cobra;
- Obstáculos no mapa;
- Modo com atravessar parede;
- Ranking local de jogadores.

---

## Contribuições

1. Faça um fork deste repositório.
2. Crie uma branch (`git checkout -b feature/nome-da-feature`).
3. Commit suas mudanças (`git commit -m "feat: minha melhoria"`).
4. Envie para o GitHub (`git push origin feature/nome-da-feature`).
5. Abra um Pull Request.
