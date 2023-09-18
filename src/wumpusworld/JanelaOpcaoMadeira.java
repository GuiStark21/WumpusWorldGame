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

public class JanelaOpcaoMadeira extends JDialog {
    private boolean carregarMadeira;  // Armazena a escolha do jogador

    public JanelaOpcaoMadeira() {
        super((Frame) null, "Escolha uma opção", true); // O "true" torna a janela modal

        // Crie botões para carregar o ouro ou criar uma flecha
        JButton carregarMadeiraButton = new JButton("Carregar Madeira");
        JButton criarFlechaButton = new JButton("Criar Flecha");

        // Adicione ações aos botões
        carregarMadeiraButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                carregarMadeira = true;
                dispose();  // Fecha a janela
            }
        });

        criarFlechaButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                carregarMadeira = false;
                dispose();  // Fecha a janela
            }
        });

        // Crie um painel para organizar os botões
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 2));
        buttonPanel.add(carregarMadeiraButton);
        buttonPanel.add(criarFlechaButton);

        // Adicione o painel de botões à janela de diálogo
        getContentPane().add(buttonPanel, BorderLayout.CENTER);

        // Defina o tamanho da janela de diálogo e torne-a visível
        setSize(300, 100);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public boolean getEscolha() {
        return carregarMadeira;
    }

 
}
