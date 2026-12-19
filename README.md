# Clone de Pac-Man

Clone do clássico Pac-Man feito em **Java puro** (AWT/Swing), sem engine nem bibliotecas externas.

Coma todas as frutas do labirinto sem deixar os fantasmas encostarem em você.

![Pac-Man comendo frutas e fugindo dos fantasmas](docs/jogo.gif)

> Projeto de estudo em desenvolvimento, mas já dá para jogar do começo ao fim.

## Funcionalidades

- Labirinto com 252 frutas e 4 frutões
- Três fantasmas que perseguem o jogador
- Movimento contínuo, como no clássico: um toque na tecla basta
- Curva guardada: dá para apertar a direção antes de chegar na entrada
- Túnel que liga os dois lados do mapa
- Telas de derrota e de vitória, com a pontuação final
- Reinício da partida sem fechar o jogo

| Derrota | Vitória |
|---|---|
| ![Tela de game over com a pontuação](docs/derrota.png) | ![Tela de vitória com a pontuação máxima](docs/vitoria.png) |

## Controles

| Tecla | Ação |
|---|---|
| `WASD` ou setas | Mudar de direção |
| `Enter` | Jogar de novo, nas telas de derrota e vitória |

## Pontuação

| Item | Pontos |
|---|---|
| Fruta | 10 |
| Frutão | 50 |
| **Total do mapa** | **2720** |

## Como executar

**Requisito:** JDK 21. Versões a partir da 26 não compilam o projeto, porque a classe de som ainda usa o pacote `java.applet`, removido do Java. Testado no Windows.

Primeiro, clone o repositório:

```bash
git clone https://github.com/JoaoVicentini10/Clone-PacMan.git
cd Clone-PacMan
```

### Pelo terminal (PowerShell)

```powershell
javac -encoding UTF-8 -d bin (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp "bin;res" com.gcstudios.main.Game
```

O `javac` mostra avisos sobre `Applet` e `AudioClip`. Eles não impedem o jogo de rodar.

### Pelo Eclipse

1. Vá em **File → New → Java Project**, desmarque **Use default location** e escolha a pasta clonada.
2. Se a pasta `res` não aparecer como pasta de código, clique nela com o botão direito e use **Build Path → Use as Source Folder**.
3. Abra `src/com/gcstudios/main/Game.java` e rode com **Run As → Java Application**.

### Tamanho da janela

Se a janela ficar pequena no seu monitor, mude `SCALE` em [`Game.java`](src/com/gcstudios/main/Game.java) de `1` para `2`. O jogo, o placar e as telas acompanham o valor.

## Como funciona

Sem uma engine, tudo o que ela faria sozinha foi programado no projeto: o loop do jogo, as animações, as colisões e a perseguição dos fantasmas.

### O mapa é uma imagem

O labirinto é um PNG de 27×27 em que **cada pixel vira um tile** (um quadrado de 16×16 do cenário). Ao carregar, o jogo lê a cor de cada pixel e decide o que colocar ali. Para mudar o labirinto, basta um editor de imagens.

![À esquerda, o mapa em pixels; à direita, o mesmo mapa no jogo](docs/mapa.png)

*À esquerda, o `level1.png` ampliado. À direita, o mesmo mapa dentro do jogo.*

| Cor | O que vira |
|---|---|
| `#000000` | Chão |
| `#FFBD4C` | Fruta |
| `#FFAD1F` | Frutão |
| `#0026FF` | Posição inicial do jogador |
| `#00BF14` | Fantasma verde |
| `#D14200` | Fantasma laranja |
| `#BF0079` | Fantasma rosa |
| Tons de ciano | Paredes |

Cada tom de ciano corresponde a um pedaço diferente de parede: retas, cantos, quinas e junções. A lista completa fica em [`World.java`](src/com/gcstudios/world/World.java).

### Spritesheet e animação

Os desenhos ficam reunidos em uma única imagem, a **spritesheet**. O jogo recorta cada quadro informando posição e tamanho. A boca do Pac-Man abre e fecha alternando dois recortes para cada direção:

![Quadros do Pac-Man nas quatro direções e os três fantasmas](docs/sprites.png)

### Game loop

O jogo roda a 60 atualizações por segundo. Cada uma tem duas etapas:

- **`tick()`** atualiza a lógica: movimento, colisões, coleta e fim de jogo.
- **`render()`** desenha o resultado na tela.

Entre uma atualização e outra, o loop descansa para não ocupar a CPU à toa. Tudo é desenhado em uma imagem de 432×472 e depois ampliado conforme o `SCALE`. O loop fica em [`Game.java`](src/com/gcstudios/main/Game.java).

### Movimento e curvas

Exigir que o jogador aperte a tecla no pixel exato da entrada deixaria o controle duro. Para evitar isso:

- **A direção pedida fica guardada** até aparecer uma entrada para aquele lado.
- **Há uma margem de 6 pixels** depois da entrada: o Pac-Man se ajusta e faz a curva mesmo assim.

A margem é a constante `TOLERANCIA_CURVA`, em [`Player.java`](src/com/gcstudios/entities/Player.java).

### Túnel

Quando metade do Pac-Man passa pela borda, ele continua do lado oposto do mapa. Durante a travessia, ele é desenhado duas vezes, para que cada metade apareça no seu lado da tela. Os fantasmas não usam o túnel, então ele serve como rota de fuga.

### Fantasmas

Para perseguir o jogador, os fantasmas usam o **A\*** (lê-se "A estrela"), um algoritmo que procura um caminho entre dois pontos desviando das paredes. O caminho é refeito quando termina e também em momentos sorteados, o que deixa a perseguição menos previsível. O código fica em [`AStar.java`](src/com/gcstudios/world/AStar.java).

Eles andam, em média, com metade da velocidade do jogador.

### Fim de jogo

A partida termina em derrota quando um fantasma chega a menos de 12 pixels do jogador, e em vitória quando não sobra nenhuma fruta. Nos dois casos o jogo congela até o `Enter` ser apertado.

## Estrutura do projeto

```
src/com/gcstudios/
├── main/       # Janela, game loop, teclado, estados do jogo e som
├── entities/   # Jogador, fantasmas, frutas e frutões
├── graficos/   # Spritesheet, placar e telas de fim de jogo
└── world/      # Mapa, tiles, câmera, colisão e A*
res/            # Spritesheet, mapa e som
docs/           # Imagens deste README
```

## Próximos passos

- [x] Telas de derrota e vitória
- [x] Túnel lateral
- [x] Controle mais suave nas curvas
- [ ] Frutão que assusta os fantasmas
- [ ] Movimento mais suave dos fantasmas
- [ ] Sons
- [ ] Vidas e novas fases

## Aviso

Projeto feito para estudo, sem fins comerciais e sem vínculo com a Bandai Namco, dona da marca Pac-Man.
