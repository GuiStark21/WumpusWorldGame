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

public abstract class Monstros {
    private int posX;
    private int posY;
    private int tamanho;
    private boolean vida;
    
    public Monstros(int tamanho){
        this.tamanho = tamanho;
        this.vida = true;
        gerarPosicaoAleatoria();
    }
    
private void gerarPosicaoAleatoria(){
    Random rand = new Random();
    posX = rand.nextInt(tamanho);
    posY = rand.nextInt(tamanho);
}

public abstract void mover();

public void matar(){
    vida = false;
    posX = -1;
    posY = -1;
}

public int getPosX(){
    return posX;
}

public int getPosY(){
    return posY;
}

public void setPosX(int x){
    posX = x;
}
public void setPosY(int y){
    posY = y;
}
public int getTamanho(){
    return tamanho;
}

public boolean estaVivo(){
    return vida;
}
}
