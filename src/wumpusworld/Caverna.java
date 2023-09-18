/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wumpusworld;
/**
 *
 * @author Guilherme Stark
 */
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;
import java.util.List;


class Caverna {
    private char[][] mapa;
    private char[][] estadoMapa;
    private int tamanho;
    private boolean ouroEncontrado;
    private int ouroX;
    private int ouroY;
    private int pocos;
    private int madeiras;
    private int pocoX;
    private int pocoY;
    private int madeiraX;
    private int madeiraY;
    private Agente agente;
    private Wumpus wumpus;
    private Monstro2 monstro2;
    private boolean[][] visitadas;
    
   
    AudioPlayer audioWumpus = new AudioPlayer("media/wumpus.wav");
    AudioPlayer audioMonstro2 = new AudioPlayer("media/monstro2.wav");
    AudioPlayer audioPerdeu = new AudioPlayer("media/game-over.wav");
    AudioPlayer audioDano = new AudioPlayer("media/sofreudano.wav");
    AudioPlayer audioWin = new AudioPlayer("media/win.wav");
    
    public Caverna(int tamanho, int madeira, int poco) {
        this.tamanho = tamanho;
        this.madeiras = madeira;
        this.pocos = poco;
        this.mapa = new char[tamanho][tamanho];
        this.estadoMapa= new char[tamanho][tamanho];
        this.agente = new Agente();
        this.wumpus = new Wumpus(tamanho);
        this.monstro2 = new Monstro2(tamanho);
        this.ouroEncontrado = false; 
        visitadas = new boolean[tamanho][tamanho];
        iniciarMapa();
    }
    
    private void iniciarMapa() {
        Random rand = new Random();
        for(int i = 0; i < tamanho; i++ ){
            for(int j = 0; j < tamanho; j++){
                mapa[i][j]='.';
            }
        }
        // Coloca o ouro aleatoriamente
        ouroX = rand.nextInt(tamanho);
        ouroY = rand.nextInt(tamanho);
        mapa[ouroX][ouroY] = 'O';

        // Coloca os poços aleatoriamente
        for (int i = 0; i < pocos; i++) {
            pocoX = rand.nextInt(tamanho);
            pocoY = rand.nextInt(tamanho);
            if (mapa[pocoX][pocoY] != 'O' && pocoX != agente.getPosX()|| pocoY != agente.getPosY()){
                mapa[pocoX][pocoY] = 'P';
            }
        }
        //Coloca as madeiras aleatoriamente
        for (int i = 0; i < madeiras; i++) {
            madeiraX = rand.nextInt(tamanho);
            madeiraY = rand.nextInt(tamanho);
            if(mapa[madeiraX][madeiraY] != 'O' && mapa[madeiraX][madeiraY] != 'P'){
                mapa[madeiraX][madeiraY] = 'M';
            }
        }
    }
   
    public int getAgenteposX(){
        return agente.getPosX();
    }
    
    public int getAgenteposY(){
        return agente.getPosY();
    }
    
    public void setEstadoTabuleiro(int x, int y, char elemento) {
        estadoMapa[x][y] = elemento;
    }
    
    public char getEstadoTabuleiro( int x, int y){
        return estadoMapa[x][y];
    }
    
    public int getTamanhoDoTabuleiro(){
        return this.tamanho;
    }
    
    public boolean foiVisitada(int x, int y) {
        return visitadas[x][y];
    }

    public void marcarComoVisitada(int x, int y) {
        visitadas[x][y] = true;
    }
    
    public boolean temOuro(int x, int y){
        if(mapa[x][y]=='O'){
            return true;
        }
            return false;
    }
    
    public boolean temMadeira(int x, int y){
        if(mapa[x][y]=='M'){
            return true;
        }
            return false;
    }
    
    public boolean temPoco(int x, int y){
        if(x >= 0 && x < tamanho && y >= 0 && y < tamanho && mapa[x][y] == 'P'){
            return true;
        }
        return false;
    }
    
    public boolean usarLanterna() {
        if (agente.getLanternas() > 0) {
            agente.usaLanterna();
            return true;
        }
        return false;
    }
    
    public boolean posAgente(int x, int y){
        if( agente.getPosX() == x && agente.getPosY() == y ){
            return true;
        }
        return false;
    }
    
    public boolean statusWumpus(int x, int y){
        if(wumpus.getPosX()==x && wumpus.getPosY()==y && wumpus.estaVivo()){
            return true;
        }
        return false;
    }
    
    public boolean statusMonstro2(int x, int y){
        if(monstro2.getPosX()==x && monstro2.getPosY()==y && monstro2.estaVivo()){
            return true;
        }
        return false;
    }
   
    public void moveMonstro() {
       if(wumpus.estaVivo()){
           wumpus.mover();
       }
       if(monstro2.estaVivo()){
           monstro2.mover();
       }
    }

    public void moverParaCima() {
    estadoMapa[agente.getPosX()][agente.getPosY()] = '.';
    agente.moverParaCima();
    estadoMapa[agente.getPosX()][agente.getPosY()] = 'A';
    }

    public void moverParaBaixo() {
    estadoMapa[agente.getPosX()][agente.getPosY()] = '.';
    agente.moverParaBaixo(tamanho);
    estadoMapa[agente.getPosX()][agente.getPosY()] = 'A';
    }

    public void moverParaEsquerda() {
    estadoMapa[agente.getPosX()][agente.getPosY()] = '.';
    agente.moverParaEsquerda();
    estadoMapa[agente.getPosX()][agente.getPosY()] = 'A';
    
    }

    public void moverParaDireita() {
    estadoMapa[agente.getPosX()][agente.getPosY()] = '.';
    agente.moverParaDireita(tamanho);
    estadoMapa[agente.getPosX()][agente.getPosY()] = 'A';
    
    }
//////CONFERIR ISSO//////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////
    //////////////////////////////////////////////////
    public boolean verificarVitoria() {
        if(ouroEncontrado && agente.getPosX() == 0 && agente.getPosY() == 0){
            audioWin.play();
            JOptionPane.showMessageDialog(null,"Você Venceu!","Parabéns",JOptionPane.INFORMATION_MESSAGE);
            return true;
        }
        return false;
    }

    public boolean verificarMorte() {
        if (agente.getPosX() == wumpus.getPosX() && agente.getPosY() == wumpus.getPosY()) {
            audioPerdeu.play();
            JOptionPane.showMessageDialog(null,"Você foi devorado pelo Wumpus!","GameOver",JOptionPane.INFORMATION_MESSAGE);
            return true;
        }
        if(mapa[agente.getPosX()][agente.getPosY()] == 'P'){
            if(agente.getMadeira() > 0){
                mapa[agente.getPosX()][agente.getPosY()] = '.';
                JOptionPane.showMessageDialog(null,"Você tapou o poço!","Que sorte!",JOptionPane.INFORMATION_MESSAGE);
                return false;
            }else{
            audioPerdeu.play();
            JOptionPane.showMessageDialog(null,"Você caiu no Poço!","GameOver",JOptionPane.INFORMATION_MESSAGE);
        return true;
            }
        }
        if(agente.getPosX() == monstro2.getPosX() && agente.getPosY() == monstro2.getPosY()){
            if(agente.getEnergiaVital() < 50){
                audioPerdeu.play();
                JOptionPane.showMessageDialog(null,"Você foi devorado pelo Monstro2!","GameOver",JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
            if(agente.getEnergiaVital() > 50){
                agente.sofrerDano(50);
                audioDano.play();
                JOptionPane.showMessageDialog(null,"Você sofreu dano!","O Monstro2 te achou",JOptionPane.INFORMATION_MESSAGE);
                return false;
            }
    
        }
        return false;
    }
public void atualizarPosicaoWumpus(int novaPosX, int novaPosY) {
    // Antes de atualizar, limpe a posição anterior do Wumpus
    if (mapa[wumpus.getPosX()][wumpus.getPosY()] == 'W') {
        mapa[wumpus.getPosX()][wumpus.getPosY()] = '.';
    }
    mapa[novaPosX][novaPosY] = 'W';
}
public boolean senteBrisa(int x, int y) {
    // Verifica se a célula (x, y) é adjacente a um poço
    if ( x > 0 &&(temPoco(x - 1, y) || x < tamanho && temPoco(x + 1, y) || y > 0 && temPoco(x, y - 1)
         || y < tamanho && temPoco(x, y + 1)) && x >= 0 && x < tamanho &&  y >= 0 && y < tamanho) {
        return true;
    }
    return false;
}
public boolean senteMalCheiro(int x, int y) {
    
    // Verifique se (x, y) está adjacente ao Wumpus
    if ((Math.abs(x - wumpus.getPosX()) == 1 && y == wumpus.getPosY()) ||
        (Math.abs(y - wumpus.getPosY()) == 1 && x == wumpus.getPosX())) {
        return true;
    }
    if ((Math.abs(x - monstro2.getPosX()) == 1 && y == monstro2.getPosY()) ||
        (Math.abs(y - monstro2.getPosY()) == 1 && x == monstro2.getPosX())) {
        return true;
    }
    // Verifique se (x, y) está adjacente ao Monstro2 (movimento em L)
    int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
    int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

    for (int i = 0; i < dx.length; i++) {
        int newX = monstro2.getPosX() + dx[i];
        int newY = monstro2.getPosY() + dy[i];

        if (newX == x && newY == y) {
            return true;
        }
    }
    return false;
}

public void criarFlecha(){
    if(agente.getMochila() < 3){
        agente.addFlecha(); 
        mapa[agente.getPosX()][agente.getPosY()]='.';
        JOptionPane.showMessageDialog(null,"Flecha Criada!","",JOptionPane.INFORMATION_MESSAGE);
    }else{
        JOptionPane.showMessageDialog(null,"Não foi possivel criar a flecha!","Mochila Cheia!",JOptionPane.INFORMATION_MESSAGE);
    }
}
 public boolean atirarFlecha(String direcao) {
    if (agente.getFlechas() > 0) {
        agente.subFlechas();
        agente.removeMochila();

        switch (direcao) {
            case "up": // Tiro para cima
                if (((agente.getPosY() - 1) == wumpus.getPosY() && agente.getPosX() == wumpus.getPosX())) {
                    wumpus.matar();
                    audioWumpus.play();
                    JOptionPane.showMessageDialog(null,"Wumpus está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else if((agente.getPosY() - 1) == monstro2.getPosY() && agente.getPosX() == monstro2.getPosX()){
                    monstro2.matar();
                    audioMonstro2.play();
                    JOptionPane.showMessageDialog(null,"Monstro2 está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else{
                    JOptionPane.showMessageDialog(null,"Você errou o tiro!","Mais Sorte na próxima",JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
                
            case "down": // Tiro para baixo
                if (((agente.getPosY() + 1) == wumpus.getPosY() && agente.getPosX() == wumpus.getPosX())) {
                    wumpus.matar();
                    audioWumpus.play();
                     JOptionPane.showMessageDialog(null,"Wumpus está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else if((agente.getPosY() + 1) == monstro2.getPosY() && agente.getPosX() == monstro2.getPosX()){
                    monstro2.matar();
                    audioMonstro2.play();
                    JOptionPane.showMessageDialog(null,"Monstro2 está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                } else{
                    JOptionPane.showMessageDialog(null,"Você errou o tiro!","Mais Sorte na próxima",JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
               
            case "left": // Tiro para a esquerda
                if ((agente.getPosY() == wumpus.getPosY() && (agente.getPosX() - 1) == wumpus.getPosX())) {
                    wumpus.matar();
                    audioWumpus.play();
                    JOptionPane.showMessageDialog(null,"Wumpus está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else if(agente.getPosY() == monstro2.getPosY() && (agente.getPosX() - 1) == monstro2.getPosX()){
                    monstro2.matar();
                    audioMonstro2.play();
                    JOptionPane.showMessageDialog(null,"Monstro2 está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else{
                    JOptionPane.showMessageDialog(null,"Você errou o tiro!","Mais Sorte na próxima",JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
  
            case "right": // Tiro para a direita
                if ((agente.getPosY() == wumpus.getPosY() && (agente.getPosX() + 1) == wumpus.getPosX())) {
                    wumpus.matar();
                    audioWumpus.play();
                     JOptionPane.showMessageDialog(null,"Wumpus está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else if(agente.getPosY() == monstro2.getPosY() && (agente.getPosX() + 1) == monstro2.getPosX()){
                    monstro2.matar();
                    audioMonstro2.play();
                    JOptionPane.showMessageDialog(null,"Monstro2 está morto!","Tiro Certeiro",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }else{
                    JOptionPane.showMessageDialog(null,"Você errou o tiro!","Mais Sorte na próxima",JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
               
            default:
                return false;
        }
    } else {
        JOptionPane.showMessageDialog(null,"Você não tem mais flechas!","Ah não!",JOptionPane.INFORMATION_MESSAGE);
        return false;
    }
}
 public int pegarItem(){
      if(mapa[agente.getPosX()][agente.getPosY()]=='M'){
          return 1;
      }else if(agente.getPosX() == ouroX && agente.getPosY() == ouroY){
          return 2;
      }
     return 0;
 }
public void carregarItem(){
    if(agente.getMochila() < 3){
    if(pegarItem()== 1){
        agente.pegarMadeira();
        mapa[agente.getPosX()][agente.getPosY()]='.';
        JOptionPane.showMessageDialog(null,"Você pegou a madeira!","Item Coletado!",JOptionPane.INFORMATION_MESSAGE);
    }else if (pegarItem()==2) {
            ouroEncontrado = true;
            mapa[ouroX][ouroY] = '.';
             JOptionPane.showMessageDialog(null,"Você encontrou o Ouro!","Item Coletado!",JOptionPane.INFORMATION_MESSAGE);
            }
    }else{
     JOptionPane.showMessageDialog(null,"Não foi possivel carregar o item!","Mochila Cheia!",JOptionPane.INFORMATION_MESSAGE);
    }
    }
    // Restante do código...


}