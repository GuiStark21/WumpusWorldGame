/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wumpusworld;

/**
 *
 * @author guilh
 */
import java.util.Random;

public class Wumpus extends Monstros {
       
    public Wumpus(int tamanho) {
        super(tamanho);
    }


    @Override
    public void mover() {
        Random rand = new Random();
        int direcao = rand.nextInt(4);  // 0: cima, 1: baixo, 2: esquerda, 3: direita
        // Calcula a nova posição com base na direção escolhida
        int novaPosX = getPosX();
        int novaPosY = getPosY();

        switch (direcao) {
            case 0:  // Mover para cima
                if (novaPosX > 0) {
                    novaPosX--;
                }
                break;
            case 1:  // Mover para baixo
                if (novaPosX < getTamanho() - 1) {
                    novaPosX++;
                }
                break;
            case 2:  // Mover para a esquerda
                if (novaPosY > 0) {
                    novaPosY--;
                }
                break;
            case 3:  // Mover para a direita
                if (novaPosY < getTamanho() - 1) {
                    novaPosY++;
                }
                break;
        }

        // Define a nova posição do Wumpus
        super.setPosX(novaPosX);
        super.setPosY(novaPosY);
     
    }
}
