package br.edu.cs.poo.ac.ordem.telas;

import javax.swing.*;
import javax.swing.text.NumberFormatter;
import java.awt.CardLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.text.NumberFormat;
import java.text.ParseException;

// Importações do seu projeto
import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.ordem.mediators.EquipamentoMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;

public class TelaEquipamento extends JFrame {

    private EquipamentoMediator mediator = EquipamentoMediator.getInstancia();
    
    private JComboBox<String> comboTipoEquipamento;
    private JTextField txtSerialBusca;

    private JTextField txtDescricao;
    private JRadioButton radioNovoNao, radioNovoSim;
    private JFormattedTextField txtValorEstimado;

    private JPanel panelCamposDinamicos;
    private CardLayout cardLayoutDinamico;
    private JRadioButton radioDadosSensiveisNao, radioDadosSensiveisSim;
    private JRadioButton radioServidorNao, radioServidorSim;

    private JButton btnBuscar, btnNovo, btnIncluir, btnAlterar, btnExcluir, btnCancelar, btnLimpar;

    public TelaEquipamento() {
        createContents();
    }

    private void createContents() {
        setTitle("Cadastro de Equipamentos");
        setSize(550, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblTipoEquipamento = new JLabel("Tipo de Equipamento");
        lblTipoEquipamento.setBounds(10, 13, 130, 20);
        getContentPane().add(lblTipoEquipamento);

        comboTipoEquipamento = new JComboBox<>(new String[]{"Notebook", "Desktop"});
        comboTipoEquipamento.setBounds(150, 10, 120, 26);
        getContentPane().add(comboTipoEquipamento);

        JLabel lblSerialBusca = new JLabel("Serial");
        lblSerialBusca.setBounds(280, 13, 40, 20);
        getContentPane().add(lblSerialBusca);
        
        txtSerialBusca = new JTextField();
        txtSerialBusca.setBounds(325, 10, 195, 26);
        getContentPane().add(txtSerialBusca);

        btnNovo = new JButton("Novo");
        btnNovo.setBounds(150, 50, 90, 30);
        getContentPane().add(btnNovo);
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(250, 50, 90, 30);
        getContentPane().add(btnBuscar);

        JSeparator separator = new JSeparator();
        separator.setBounds(10, 90, 510, 2);
        getContentPane().add(separator);

        JLabel lblDescricao = new JLabel("Descrição");
        lblDescricao.setBounds(10, 105, 70, 20);
        getContentPane().add(lblDescricao);
        txtDescricao = new JTextField();
        txtDescricao.setBounds(110, 102, 410, 26);
        getContentPane().add(txtDescricao);

        JLabel lblEhNovo = new JLabel("É novo");
        lblEhNovo.setBounds(10, 145, 70, 20);
        getContentPane().add(lblEhNovo);
        radioNovoNao = new JRadioButton("NÃO");
        radioNovoSim = new JRadioButton("SIM");
        radioNovoNao.setBounds(110, 145, 60, 20);
        radioNovoSim.setBounds(170, 145, 60, 20);
        ButtonGroup groupNovo = new ButtonGroup();
        groupNovo.add(radioNovoNao);
        groupNovo.add(radioNovoSim);
        getContentPane().add(radioNovoNao);
        getContentPane().add(radioNovoSim);

        JLabel lblValorEstimado = new JLabel("Valor Estimado");
        lblValorEstimado.setBounds(10, 185, 100, 20);
        getContentPane().add(lblValorEstimado);
        
        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMinimumFractionDigits(2);
        format.setMaximumFractionDigits(2);
        format.setMaximumIntegerDigits(10);
        format.setGroupingUsed(false);
        NumberFormatter formatter = new NumberFormatter(format);
        formatter.setValueClass(Double.class);
        formatter.setAllowsInvalid(false);
        formatter.setCommitsOnValidEdit(true);
        txtValorEstimado = new JFormattedTextField(formatter);
        txtValorEstimado.setBounds(110, 182, 120, 26);
        getContentPane().add(txtValorEstimado);

        panelCamposDinamicos = new JPanel();
        cardLayoutDinamico = new CardLayout();
        panelCamposDinamicos.setLayout(cardLayoutDinamico);
        panelCamposDinamicos.setBounds(0, 220, 530, 40);
        getContentPane().add(panelCamposDinamicos);

        JPanel panelNote = new JPanel(null);
        JLabel lblDadosSensiveis = new JLabel("Carrega dados sensíveis");
        lblDadosSensiveis.setBounds(10, 5, 150, 20);
        panelNote.add(lblDadosSensiveis);
        radioDadosSensiveisNao = new JRadioButton("NÃO");
        radioDadosSensiveisSim = new JRadioButton("SIM");
        radioDadosSensiveisNao.setBounds(170, 5, 60, 20);
        radioDadosSensiveisSim.setBounds(230, 5, 60, 20);
        ButtonGroup groupDados = new ButtonGroup();
        groupDados.add(radioDadosSensiveisNao);
        groupDados.add(radioDadosSensiveisSim);
        panelNote.add(radioDadosSensiveisNao);
        panelNote.add(radioDadosSensiveisSim);
        panelCamposDinamicos.add(panelNote, "Notebook");

        JPanel panelDesk = new JPanel(null);
        JLabel lblServidor = new JLabel("É Servidor");
        lblServidor.setBounds(10, 5, 150, 20);
        panelDesk.add(lblServidor);
        radioServidorNao = new JRadioButton("NÃO");
        radioServidorSim = new JRadioButton("SIM");
        radioServidorNao.setBounds(170, 5, 60, 20);
        radioServidorSim.setBounds(230, 5, 60, 20);
        ButtonGroup groupServidor = new ButtonGroup();
        groupServidor.add(radioServidorNao);
        groupServidor.add(radioServidorSim);
        panelDesk.add(radioServidorNao);
        panelDesk.add(radioServidorSim);
        panelCamposDinamicos.add(panelDesk, "Desktop");

        btnIncluir = new JButton("Incluir");
        btnIncluir.setBounds(10, 380, 90, 30);
        getContentPane().add(btnIncluir);
        btnAlterar = new JButton("Alterar");
        btnAlterar.setBounds(110, 380, 90, 30);
        getContentPane().add(btnAlterar);
        btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(210, 380, 90, 30);
        getContentPane().add(btnExcluir);
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(310, 380, 100, 30);
        getContentPane().add(btnCancelar);
        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(420, 380, 90, 30);
        getContentPane().add(btnLimpar);

        adicionarListeners();
        resetarTela();
    }

    private void adicionarListeners() {
        comboTipoEquipamento.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selecionado = (String) comboTipoEquipamento.getSelectedItem();
                cardLayoutDinamico.show(panelCamposDinamicos, selecionado);
            }
        });

        btnNovo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String serial = txtSerialBusca.getText().trim();
                if (serial.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Serial deve ser informado!");
                    return;
                }
                
                String tipo = (String) comboTipoEquipamento.getSelectedItem();
                String fullId = (tipo.equals("Notebook") ? "NO" : "DE") + serial;
                
                Object equip = tipo.equals("Notebook") ? mediator.buscarNotebook(fullId) : mediator.buscarDesktop(fullId);

                if (equip != null) {
                    JOptionPane.showMessageDialog(null, "Equipamento já existente!");
                } else {
                    habilitarCampos(true);
                    btnIncluir.setEnabled(true);
                }
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String serial = txtSerialBusca.getText().trim();
                if (serial.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Serial deve ser informado!");
                    return;
                }
                
                String tipo = (String) comboTipoEquipamento.getSelectedItem();
                String fullId = (tipo.equals("Notebook") ? "NO" : "DE") + serial;

                if (tipo.equals("Notebook")) {
                    Notebook note = mediator.buscarNotebook(fullId);
                    if (note == null) {
                        JOptionPane.showMessageDialog(null, "Equipamento não existente!");
                    } else {
                        preencherCampos(note);
                        habilitarCampos(true);
                        btnExcluir.setEnabled(true);
                        btnAlterar.setEnabled(true);
                    }
                } else { 
                    Desktop desk = mediator.buscarDesktop(fullId);
                    if (desk == null) {
                        JOptionPane.showMessageDialog(null, "Equipamento não existente!");
                    } else {
                        preencherCampos(desk);
                        habilitarCampos(true);
                        btnExcluir.setEnabled(true);
                        btnAlterar.setEnabled(true);
                    }
                }
            }
        });

        btnIncluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Object equip = lerCampos();
                if (equip == null) return;
                
                ResultadoMediator res;
                if (equip instanceof Notebook) {
                    res = mediator.incluirNotebook((Notebook) equip);
                } else {
                    res = mediator.incluirDesktop((Desktop) equip);
                }

                if (!res.isOperacaoRealizada()) {
                    String erros = String.join("\n", res.getMensagensErro().listar());
                    JOptionPane.showMessageDialog(null, erros, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Inclusão realizada com sucesso");
                    resetarTela();
                }
            }
        });

        btnAlterar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Object equip = lerCampos();
                if (equip == null) return;

                ResultadoMediator res;
                if (equip instanceof Notebook) {
                    res = mediator.alterarNotebook((Notebook) equip);
                } else {
                    res = mediator.alterarDesktop((Desktop) equip);
                }

                if (!res.isOperacaoRealizada()) {
                    String erros = String.join("\n", res.getMensagensErro().listar());
                    JOptionPane.showMessageDialog(null, erros, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso");
                    resetarTela();
                }
            }
        });
        
        btnExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente excluir este equipamento?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String serial = txtSerialBusca.getText().trim();
                    String tipo = (String) comboTipoEquipamento.getSelectedItem();
                    String fullId = (tipo.equals("Notebook") ? "NO" : "DE") + serial;
                    
                    ResultadoMediator res = tipo.equals("Notebook") ? mediator.excluirNotebook(fullId) : mediator.excluirDesktop(fullId);
                    
                    if (res.isOperacaoRealizada()) {
                        JOptionPane.showMessageDialog(null, "Exclusão realizada com sucesso");
                        resetarTela();
                    } else {
                        JOptionPane.showMessageDialog(null, "Exclusão não pôde ser realizada", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetarTela();
            }
        });

        btnLimpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limparCamposDados();
            }
        });
    }
    
    private void habilitarCampos(boolean habilitar) {
        txtDescricao.setEnabled(habilitar);
        txtValorEstimado.setEnabled(habilitar);
        radioNovoNao.setEnabled(habilitar);
        radioNovoSim.setEnabled(habilitar);
        radioDadosSensiveisNao.setEnabled(habilitar);
        radioDadosSensiveisSim.setEnabled(habilitar);
        radioServidorNao.setEnabled(habilitar);
        radioServidorSim.setEnabled(habilitar);
        btnCancelar.setEnabled(habilitar);
        
        comboTipoEquipamento.setEnabled(!habilitar);
        txtSerialBusca.setEditable(!habilitar);
        btnBuscar.setEnabled(!habilitar);
        btnNovo.setEnabled(!habilitar);
    }
    
    private void limparCamposDados() {
        txtDescricao.setText("");
        txtValorEstimado.setValue(0.0);
        radioNovoNao.setSelected(true);
        radioDadosSensiveisNao.setSelected(true);
        radioServidorNao.setSelected(true);
    }
    
    private void resetarTela() {
        limparCamposDados();
        txtSerialBusca.setText("");
        habilitarCampos(false);
        comboTipoEquipamento.setSelectedIndex(0);
        cardLayoutDinamico.show(panelCamposDinamicos, "Notebook");
        btnExcluir.setEnabled(false);
        btnIncluir.setEnabled(false);
        btnAlterar.setEnabled(false);
    }
    
    private void preencherCampos(Object equip) {
        if (equip instanceof Notebook) {
            Notebook note = (Notebook) equip;
            txtDescricao.setText(note.getDescricao());
            txtValorEstimado.setValue(note.getValorEstimado());
            if (note.isEhNovo()) radioNovoSim.setSelected(true); else radioNovoNao.setSelected(true);
            if (note.isCarregaDadosSensiveis()) radioDadosSensiveisSim.setSelected(true); else radioDadosSensiveisNao.setSelected(true);
        } else if (equip instanceof Desktop) {
            Desktop desk = (Desktop) equip;
            txtDescricao.setText(desk.getDescricao());
            txtValorEstimado.setValue(desk.getValorEstimado());
            if (desk.isEhNovo()) radioNovoSim.setSelected(true); else radioNovoNao.setSelected(true);
            if (desk.isEhServidor()) radioServidorSim.setSelected(true); else radioServidorNao.setSelected(true);
        }
    }
    
    private Object lerCampos() {
        String serial = txtSerialBusca.getText().trim();
        String descricao = txtDescricao.getText();
        boolean ehNovo = radioNovoSim.isSelected();
        double valorEstimado = 0.0;
        if (txtValorEstimado.getValue() instanceof Number) {
            valorEstimado = ((Number) txtValorEstimado.getValue()).doubleValue();
        }
        
        String tipo = (String) comboTipoEquipamento.getSelectedItem();
        if (tipo.equals("Notebook")) {
            boolean carregaDadosSensiveis = radioDadosSensiveisSim.isSelected();
            return new Notebook(serial, descricao, ehNovo, valorEstimado, carregaDadosSensiveis);
        } else { // Desktop
            boolean ehServidor = radioServidorSim.isSelected();
            return new Desktop(serial, descricao, ehNovo, valorEstimado, ehServidor);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TelaEquipamento().setVisible(true);
            }
        });
    }
}

