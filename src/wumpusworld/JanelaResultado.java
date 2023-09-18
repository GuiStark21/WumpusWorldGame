/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wumpusworld;

/**
 *
 * @author guilh
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaResultado extends JFrame {
    public JanelaResultado(String mensagem) {
        setTitle("Resultado do Jogo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLayout(new BorderLayout());

        JLabel mensagemLabel = new JLabel(mensagem, SwingConstants.CENTER);
        add(mensagemLabel, BorderLayout.CENTER);

        JPanel botoesPanel = new JPanel(new FlowLayout());

        JButton jogarNovamenteButton = new JButton("Jogar Novamente");
        jogarNovamenteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JanelaJogar jogar = new JanelaJogar(null,true);
                jogar.setVisible(true);
                dispose(); // Fecha a janela atual
            }
        });
        botoesPanel.add(jogarNovamenteButton);

        JButton sairButton = new JButton("Sair");
        sairButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Fecha o programa
            }
        });
        botoesPanel.add(sairButton);

        add(botoesPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null); // Centraliza a janela na tela
        setVisible(true);
    }

    
}

