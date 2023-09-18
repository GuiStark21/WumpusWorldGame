/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wumpusworld;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.awt.BorderLayout;


public class JanelaDoJogo extends JPanel {

    private Caverna caverna;
    private BufferedImage imagemChao;
    private BufferedImage imagemChaoOuro;
    private BufferedImage imagemChaoFede;
    private BufferedImage imagemBrisa;
    private BufferedImage imagemCasa;
    private BufferedImage imagemPoco;
    private BufferedImage imagemOuro;
    private BufferedImage imagemMadeira;
    private BufferedImage imagemWumpus;
    private BufferedImage imagemAgente;
    private BufferedImage imagemMonstro2;
    private int larguraCasa;
    private int alturaCasa;
    private boolean selecaoLanterna = false;
    private boolean selecaoFlecha = false;
    private JButton debug;
    private JButton controles;
    private JButton sair;

    AudioPlayer audioBackground = new AudioPlayer("media/background.wav");
    AudioPlayer audioCoin = new AudioPlayer("media/coin.wav");
    AudioPlayer audioArrow = new AudioPlayer("media/arrow.wav");

    public JanelaDoJogo(int tamanho,int madeiras,int pocos) {
        caverna = new Caverna(tamanho, madeiras, pocos);
  
        carregarImagemCasa();
        setFocusable(true);
        audioBackground.play();
        
        setLayout(new BorderLayout());
        debug = new JButton("Revelar Todas as Casas");
        debug.addActionListener(new ActionListener() {
@Override
        public void actionPerformed(ActionEvent e) {
                revelarTodasAsCasas(); 
                
                
            }
        });
        sair = new JButton("Sair");
        sair.addActionListener(new ActionListener() {
@Override
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
        });

        controles = new JButton("Controles");
        controles.addActionListener(new ActionListener() {
@Override
        public void actionPerformed(ActionEvent e) {
        JanelaGuia janelaGuia = new JanelaGuia();
        janelaGuia.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        janelaGuia.setVisible(true);
        requestFocusInWindow();
        }
        
        });


    JPanel painelBotoes = new JPanel();
    painelBotoes.add(sair);
    painelBotoes.add(controles);
    painelBotoes.add(debug);

    add(painelBotoes, BorderLayout.SOUTH);
        
        addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();
                //Seleção da direção da Lanterna
                if (selecaoLanterna) {
                    switch (keyCode) {
                        case KeyEvent.VK_UP:
                            if (caverna.usarLanterna()) {
                                revelarCasasLanterna("up");
                            }   break;
                        case KeyEvent.VK_DOWN:
                            if (caverna.usarLanterna()) {
                                revelarCasasLanterna("down");
                            }   break;
                        case KeyEvent.VK_LEFT:
                            if (caverna.usarLanterna()) {
                                revelarCasasLanterna("left");
                            }   break;
                        case KeyEvent.VK_RIGHT:
                            if (caverna.usarLanterna()) {
                                revelarCasasLanterna("right");
                            }   break;
                        default:
                            break;
                    }
                    selecaoLanterna = false; 
                } //Seleção da dreção da flecha
                if (selecaoFlecha) {
                    switch (keyCode) {
                        case KeyEvent.VK_UP:
                            audioArrow.play();
                            caverna.atirarFlecha("up");
                            break;
                        case KeyEvent.VK_DOWN:
                            caverna.atirarFlecha("down");
                            audioArrow.play();
                            break;
                        case KeyEvent.VK_LEFT:
                            caverna.atirarFlecha("left");
                            audioArrow.play();
                            break;
                        case KeyEvent.VK_RIGHT:
                            caverna.atirarFlecha("right");
                            audioArrow.play();
                            break;
                        default:
                            break;
                    }
                    selecaoFlecha = false; // Saímos do modo de seleção de direção
                }
                switch (keyCode) {
                    case KeyEvent.VK_UP:
                        moverParaCima();
                        break;
                    case KeyEvent.VK_DOWN:
                        moverParaBaixo();
                        break;
                    case KeyEvent.VK_LEFT:
                        moverParaEsquerda();
                        break;
                    case KeyEvent.VK_RIGHT:
                        moverParaDireita();
                        break;
                    case KeyEvent.VK_L:
                        selecaoLanterna = true;
                        break;
                    case KeyEvent.VK_F:
                        selecaoFlecha = true;
                        break;
                    case KeyEvent.VK_SPACE:
                        int item = caverna.pegarItem();
                        if (item == 2) {
                            audioCoin.play();
                            caverna.carregarItem();
                        }   if (item == 1) {
                            audioCoin.play();
                            JanelaOpcaoMadeira opcao = new JanelaOpcaoMadeira();
                            boolean carregarMadeira = opcao.getEscolha();
                            if (!carregarMadeira) {
                                caverna.criarFlecha();
                            } else {
                                caverna.carregarItem();
                            }
                        }   break;
                    default:
                        break;
                }
                repaint();
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }
        });

        Timer timer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                repaint();
            }
        });
        timer.start();

    }

    private void carregarImagemCasa() {
        try {
            
            imagemCasa = ImageIO.read(getClass().getResource("media/wall.png"));
            imagemBrisa = ImageIO.read(getClass().getResource("media/wind.png"));
            imagemChao = ImageIO.read(getClass().getResource("media/floor.png"));
            imagemChaoOuro = ImageIO.read(getClass().getResource("media/floor_gold.png"));
            imagemChaoFede = ImageIO.read(getClass().getResource("media/floor_fedor.png"));
            imagemPoco = ImageIO.read(getClass().getResource("media/hole.png"));
            imagemOuro = ImageIO.read(getClass().getResource("media/gold-icon.png"));
            imagemMadeira = ImageIO.read(getClass().getResource("media/wood.png"));
            imagemWumpus = ImageIO.read(getClass().getResource("media/wumpus.png"));
            imagemMonstro2 = ImageIO.read(getClass().getResource("media/monstro2.png"));
            imagemAgente = ImageIO.read(getClass().getResource("media/logo.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void moverParaCima() {
        caverna.moverParaCima();
        caverna.moveMonstro();
        revelarTabuleiro();
        if (caverna.verificarVitoria() || caverna.verificarMorte()) {
            audioBackground.stop();
            JanelaResultado result = new JanelaResultado("O que deseja fazer?");
            result.setVisible(true);
        }

    }

    private void moverParaBaixo() {
        caverna.moverParaBaixo();
        caverna.moveMonstro();
        revelarTabuleiro();
        if (caverna.verificarVitoria() || caverna.verificarMorte()) {
            audioBackground.stop();
            JanelaResultado result = new JanelaResultado("O que deseja fazer?");
            result.setVisible(true);

        }
    }

    private void moverParaEsquerda() {
        caverna.moverParaEsquerda();
        caverna.moveMonstro();
        revelarTabuleiro();
        if (caverna.verificarVitoria() || caverna.verificarMorte()) {
            audioBackground.stop();
            JanelaResultado result = new JanelaResultado("O que deseja fazer?");
            result.setVisible(true);

        }
    }

    private void moverParaDireita() {
        caverna.moverParaDireita();
        caverna.moveMonstro();
        revelarTabuleiro();
        if (caverna.verificarVitoria() || caverna.verificarMorte()) {
            audioBackground.stop();
            JanelaResultado result = new JanelaResultado("O que deseja fazer?");
            result.setVisible(true);

        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        desenharTabuleiro(g);
    }

    private void desenharTabuleiro(Graphics g) {
        int tamanhoTabuleiro = caverna.getTamanhoDoTabuleiro();
        larguraCasa = getWidth() / tamanhoTabuleiro;
        alturaCasa = getHeight() / tamanhoTabuleiro;
        caverna.marcarComoVisitada(caverna.getAgenteposX(), caverna.getAgenteposY());

        for (int i = 0; i < tamanhoTabuleiro; i++) {
            for (int j = 0; j < tamanhoTabuleiro; j++) {
                int x = i * larguraCasa;
                int y = j * alturaCasa;
                
                //Deseja o chão do tabuleiro
                g.drawImage(imagemChao, x, y, larguraCasa, alturaCasa, null);
                
                //Tratamento para quando o agente está numa posição especifica
                if(caverna.posAgente(i, j) && caverna.temOuro(i, j)){
                    g.drawImage(imagemChaoOuro, x, y, larguraCasa, alturaCasa, null);
                    g.drawImage(imagemAgente, x, y, larguraCasa, alturaCasa, null);
                }else if(caverna.posAgente(i,j) && caverna.senteBrisa(i, j)){
                    g.drawImage(imagemBrisa, x, y, larguraCasa, alturaCasa, null);
                     g.drawImage(imagemAgente, x, y, larguraCasa, alturaCasa, null);
                }
                
                // Verifica se a célula foi visitada pelo agente
                if (caverna.foiVisitada(i, j)) {
                    // Desenha a imagem apropriada para cada célula com base no estado do jogo
                    if (caverna.temOuro(i, j) && !caverna.posAgente(i, j)) {
                        g.drawImage(imagemOuro, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.posAgente(i, j)) {
                        g.drawImage(imagemAgente, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.temPoco(i, j)) {
                        g.drawImage(imagemPoco, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.temMadeira(i, j)) {
                        g.drawImage(imagemMadeira, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.statusWumpus(i, j)) {
                        g.drawImage(imagemWumpus, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.statusMonstro2(i, j)) {
                        g.drawImage(imagemMonstro2, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.senteBrisa(i, j) && !caverna.posAgente(i,j)) {
                        g.drawImage(imagemBrisa, x, y, larguraCasa, alturaCasa, null);
                    } else if (caverna.senteMalCheiro(i,j)) {
                        g.drawImage(imagemChaoFede, x, y, larguraCasa, alturaCasa, null);
                    } else {
                        g.drawImage(imagemChao, x, y, larguraCasa, alturaCasa, null);
                    }
                } else {
                    g.drawImage(imagemCasa, x, y, larguraCasa, alturaCasa, null);
                }
            }
        }
    }

    public void revelarCasasLanterna(String sentido) {
        int xAgente = caverna.getAgenteposX();
        int yAgente = caverna.getAgenteposY();

        switch (sentido) {
            case "right":
                for (int x = xAgente + 1; x < caverna.getTamanhoDoTabuleiro(); x++) {
                    caverna.marcarComoVisitada(x, yAgente);
                }
                break;
            case "left":
                for (int x = xAgente - 1; x >= 0; x--) {
                    caverna.marcarComoVisitada(x, yAgente);
                }
                break;
            case "up":
                for (int y = yAgente - 1; y >= 0; y--) {
                    caverna.marcarComoVisitada(xAgente, y);
                }
                break;
            case "down":
                for (int y = yAgente + 1; y < caverna.getTamanhoDoTabuleiro(); y++) {
                    caverna.marcarComoVisitada(xAgente, y);
                }
                break;
            default:

        }
    }

private void revelarTabuleiro() {
    int xAgente = caverna.getAgenteposX();
    int yAgente = caverna.getAgenteposY();

    if (!caverna.foiVisitada(xAgente, yAgente)) {
        caverna.marcarComoVisitada(xAgente, yAgente);
        char elemento = caverna.getEstadoTabuleiro(xAgente, yAgente);
        caverna.setEstadoTabuleiro(xAgente, yAgente, elemento);
        }
    }
public void revelarTodasAsCasas() {
    int tamanhoTabuleiro = caverna.getTamanhoDoTabuleiro();
    
    for (int i = 0; i < tamanhoTabuleiro; i++) {
        for (int j = 0; j < tamanhoTabuleiro; j++) {
            caverna.marcarComoVisitada(i, j); // Define a célula como visitada
        }
    }
    repaint();
    requestFocusInWindow();

}

}
