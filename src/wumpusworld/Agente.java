/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wumpusworld;

/**
 *
 * @author Guilherme Stark
 */


public class Agente {
    private int posX;
    private int posY;
    private boolean ouro;
    private int flechas;
    private int madeira;
    private int lanternas;
    private int mochila;
    private int energiaVital;

    public Agente() {
        posX = 0;
        posY = 0;
        ouro = false;
        flechas = 1;
        madeira = 0;
        lanternas = 2;
        energiaVital = 100;
        mochila = 3;
        
    }

    public void moverParaCima() {
      if(posY - 1 >= 0){
          posY--;
      }
    }

    public void moverParaBaixo(int tamanho) {
      if(posY + 1 < tamanho){
          posY++;
      }
    }

    public void moverParaEsquerda() {
        if(posX - 1 >= 0){
          posX--;
      }
    }

    public void moverParaDireita(int tamanho) {
       if(posX + 1 < tamanho){
          posX++;
      }
    }

    public void pegarOuro() {
        ouro = true;
    }
    public void addFlecha(){
        flechas++;        
    }
   public void subFlechas(){
       flechas--;
   }

    public void pegarMadeira() {
        madeira++;
    }

    public boolean usarMadeira() {
        if (madeira > 0) {
            madeira--;
            return true;
        }
        return false;
    }
    public void usaLanterna(){
        lanternas--;
        if(lanternas == 0){
            mochila--;
        }
    }

    public void sofrerDano(int dano) {
        energiaVital -= dano;
    }

    public boolean estaVivo() {
        return energiaVital > 0;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public boolean temOuro() {
        return ouro;
    }

    public int getFlechas() {
        return flechas;
    }

    public int getMadeira() {
        return madeira;
    }

    public int getLanternas() {
        return lanternas;
    }

    public int getEnergiaVital() {
        return energiaVital;
    }
    public int getMochila(){
        return mochila;
    }
    public void addMochila(){
        mochila++;
    }
    public void removeMochila(){
        mochila--;
    }

}
