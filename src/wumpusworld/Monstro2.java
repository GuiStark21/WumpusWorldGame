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

public class Monstro2 extends Monstros {  
    
    public Monstro2(int tamanho) {
       super(tamanho);
    }
 
    
    
    @Override
   public void mover() {
        Random random = new Random();
        int direcao = random.nextInt(8); // Gera um número aleatório de 0 a 7 para as diferentes direções possíveis

        // Define os deslocamentos nas direções possíveis para o Monstro2
        int[] deslocamentoX = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] deslocamentoY = {-1, 1, -2, 2, -2, 2, -1, 1};

        // Verifica se o próximo movimento está dentro dos limites da caverna
        int novoX = getPosX() + deslocamentoX[direcao];
        int novoY = getPosY() + deslocamentoY[direcao];

        if (novoX >= 0 && novoX < getTamanho() && novoY >= 0 && novoY < getTamanho()) {
            super.setPosX(novoX);
            super.setPosY(novoY);
        }
    }
      
    }
