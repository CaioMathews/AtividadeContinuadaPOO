package br.edu.cs.poo.ac.ordem.telas;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

public class MenuPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                MenuPrincipal frame = new MenuPrincipal();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public MenuPrincipal() {
        setTitle("Sistema AC - Menu Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPane.setLayout(new GridLayout(4, 1, 15, 15));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Controle de Atendimentos");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        contentPane.add(lblTitulo);

        JButton btnCliente = new JButton("Gerenciar Clientes");
        btnCliente.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCliente.addActionListener(e -> {
            TelaCliente tela = new TelaCliente();
            tela.setVisible(true);
        });
        contentPane.add(btnCliente);

        JButton btnEquipamento = new JButton("Gerenciar Equipamentos");
        btnEquipamento.setFont(new Font("Arial", Font.PLAIN, 14));
        btnEquipamento.addActionListener(e -> {
            TelaEquipamento tela = new TelaEquipamento();
            tela.setVisible(true);
        });
        contentPane.add(btnEquipamento);

        JButton btnOrdem = new JButton("Ordens de Serviço");
        btnOrdem.setFont(new Font("Arial", Font.BOLD, 14));
        btnOrdem.setBackground(new Color(220, 240, 255)); 
        btnOrdem.addActionListener(e -> {
            TelaOrdemServico tela = new TelaOrdemServico();
            tela.setVisible(true);
        });
        contentPane.add(btnOrdem);
    }
}