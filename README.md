# Wumpus World

Jogo desktop em Java (Swing) baseado no clássico "Mundo do Wumpus". Projeto acadêmico.

O jogador controla um agente dentro de uma caverna em forma de grade. O objetivo é encontrar o ouro e voltar à posição inicial sem cair em um poço e sem ser pego pelos monstros.

## Como funciona

- A caverna é gerada de forma aleatória a cada partida, com o ouro, os poços e as madeiras em posições sorteadas.
- O agente começa no canto da caverna, com energia, uma flecha e lanternas.
- Há dois monstros que se movem pela caverna: o Wumpus anda uma casa por vez, e o segundo monstro se move em "L", como o cavalo do xadrez.
- Cair em um poço encerra o jogo, a não ser que o agente tenha madeira para tapá-lo.
- O jogo tem janelas de início, guia, jogo e resultado, além de efeitos sonoros.

## Conceitos aplicados

- Herança e polimorfismo: `Wumpus` e `Monstro2` herdam de `Monstros` e cada um implementa o próprio `mover()`.
- Encapsulamento: o estado do agente (posição, energia, itens) fica na classe `Agente`.
- Separação entre a lógica do jogo (`Caverna`, `Agente`, `Monstros`) e a interface gráfica (classes `Janela*`).

## Tecnologias

- Java 20
- Swing (interface gráfica, criada no NetBeans)
- Apache Ant (`build.xml` gerado pelo NetBeans)

## Como executar

1. Abra a pasta do projeto no NetBeans (é um projeto Ant do NetBeans).
2. Execute o projeto. A classe principal é `wumpusworld.JanelaInicial`.

## Estrutura

```
src/wumpusworld/
├── Agente.java          # estado e ações do jogador
├── Caverna.java         # mapa, regras de vitória e derrota
├── Monstros.java        # classe base dos monstros
├── Wumpus.java          # monstro que anda uma casa por vez
├── Monstro2.java        # monstro que se move em "L"
├── AudioPlayer.java     # efeitos sonoros
├── Janela*.java         # telas do jogo (Swing)
└── media/               # sons e outros arquivos de mídia
```

## Autor

Guilherme Stark ([@GuiStark21](https://github.com/GuiStark21))
