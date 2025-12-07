package br.edu.cs.poo.ac.ordem.telas;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import br.edu.cs.poo.ac.excecoes.ExcecaoNegocio;
import br.edu.cs.poo.ac.ordem.entidades.FechamentoOrdemServico;
import br.edu.cs.poo.ac.ordem.entidades.PrecoBase;
import br.edu.cs.poo.ac.ordem.mediators.DadosOrdemServico;
import br.edu.cs.poo.ac.ordem.mediators.OrdemServicoMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;

public class TelaOrdemServico extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    private OrdemServicoMediator mediator = OrdemServicoMediator.getInstancia();

    private JTextField txtCpfCliente;
    private JTextField txtIdEquipamento;
    private JTextField txtVendedor;
    private JComboBox<PrecoBase> cbPrecoBase;
    
    private JTextField txtNumOrdemCancel;
    private JTextArea txtMotivoCancel;
    
    private JTextField txtNumOrdemFechar;
    private JTextArea txtRelatorio;
    private JCheckBox chkPago;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                TelaOrdemServico frame = new TelaOrdemServico();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public TelaOrdemServico() {
        setTitle("Ordens de Serviço");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 480);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(10, 10, 564, 420);
        contentPane.add(tabbedPane);

        JPanel panelIncluir = new JPanel(null);
        tabbedPane.addTab("Incluir OS", null, panelIncluir, "Nova OS");

        JLabel lblCpf = new JLabel("Cliente (CPF/CNPJ):");
        lblCpf.setBounds(20, 30, 120, 20);
        panelIncluir.add(lblCpf);
        txtCpfCliente = new JTextField();
        txtCpfCliente.setBounds(150, 30, 230, 24);
        panelIncluir.add(txtCpfCliente);

        JLabel lblEquip = new JLabel("Equipamento (ID):");
        lblEquip.setToolTipText("Ex: NO1234 ou DE5678");
        lblEquip.setBounds(20, 70, 120, 20);
        panelIncluir.add(lblEquip);
        txtIdEquipamento = new JTextField();
        txtIdEquipamento.setBounds(150, 70, 230, 24);
        panelIncluir.add(txtIdEquipamento);

        JLabel lblPreco = new JLabel("Serviço:");
        lblPreco.setBounds(20, 110, 120, 20);
        panelIncluir.add(lblPreco);
        cbPrecoBase = new JComboBox<>(PrecoBase.values());
        cbPrecoBase.setBounds(150, 110, 230, 24);
        panelIncluir.add(cbPrecoBase);

        JLabel lblVend = new JLabel("Vendedor Resp.:");
        lblVend.setBounds(20, 150, 120, 20);
        panelIncluir.add(lblVend);
        txtVendedor = new JTextField();
        txtVendedor.setBounds(150, 150, 230, 24);
        panelIncluir.add(txtVendedor);

        JButton btnIncluir = new JButton("Incluir");
        btnIncluir.setBounds(150, 200, 150, 35);
        btnIncluir.addActionListener(e -> acaoIncluir());
        panelIncluir.add(btnIncluir);

        JPanel panelCancelar = new JPanel(null);
        tabbedPane.addTab("Cancelar OS", null, panelCancelar, "Cancelar");

        JLabel lblNumCanc = new JLabel("Nº da Ordem:");
        lblNumCanc.setBounds(20, 30, 120, 20);
        panelCancelar.add(lblNumCanc);
        txtNumOrdemCancel = new JTextField();
        txtNumOrdemCancel.setBounds(150, 30, 230, 24);
        panelCancelar.add(txtNumOrdemCancel);

        JLabel lblMotivo = new JLabel("Motivo:");
        lblMotivo.setBounds(20, 70, 120, 20);
        panelCancelar.add(lblMotivo);
        txtMotivoCancel = new JTextArea();
        JScrollPane scrollMotivo = new JScrollPane(txtMotivoCancel);
        scrollMotivo.setBounds(150, 70, 350, 100);
        panelCancelar.add(scrollMotivo);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setForeground(Color.RED);
        btnCancelar.setBounds(150, 200, 200, 35);
        btnCancelar.addActionListener(e -> acaoCancelar());
        panelCancelar.add(btnCancelar);

        JPanel panelFechar = new JPanel(null);
        tabbedPane.addTab("Fechar OS", null, panelFechar, "Finalizar");

        JLabel lblNumFech = new JLabel("Nº da Ordem:");
        lblNumFech.setBounds(20, 30, 120, 20);
        panelFechar.add(lblNumFech);
        txtNumOrdemFechar = new JTextField();
        txtNumOrdemFechar.setBounds(150, 30, 230, 24);
        panelFechar.add(txtNumOrdemFechar);

        JLabel lblRelatorio = new JLabel("Relatório Técnico:");
        lblRelatorio.setBounds(20, 70, 120, 20);
        panelFechar.add(lblRelatorio);
        txtRelatorio = new JTextArea();
        JScrollPane scrollRelatorio = new JScrollPane(txtRelatorio);
        scrollRelatorio.setBounds(150, 70, 350, 100);
        panelFechar.add(scrollRelatorio);
        
        chkPago = new JCheckBox("Pagamento Confirmado");
        chkPago.setBounds(150, 180, 200, 23);
        panelFechar.add(chkPago);

        JButton btnFechar = new JButton("Finalizar");
        btnFechar.setForeground(new Color(0, 100, 0));
        btnFechar.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnFechar.setBounds(150, 220, 180, 35);
        btnFechar.addActionListener(e -> acaoFechar());
        panelFechar.add(btnFechar);
    }

    private void acaoIncluir() {
        try {
            String cpf = txtCpfCliente.getText().trim();
            String idEquip = txtIdEquipamento.getText().trim();
            String vendedor = txtVendedor.getText().trim();
            PrecoBase precoSel = (PrecoBase) cbPrecoBase.getSelectedItem();
            
            DadosOrdemServico dados = new DadosOrdemServico(cpf, precoSel.getCodigo(), idEquip, vendedor);
            ResultadoMediator res = mediator.incluir(dados);
            
            if (res.isOperacaoRealizada()) {
                JOptionPane.showMessageDialog(this, "Ordem de Serviço incluída com sucesso!");
                txtCpfCliente.setText(""); txtIdEquipamento.setText(""); txtVendedor.setText("");
            } else {
                mostrarErros(res);
            }
        } catch (ExcecaoNegocio e) {
            tratarErroNegocio(e);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void acaoCancelar() {
        try {
            String numero = txtNumOrdemCancel.getText().trim();
            String motivo = txtMotivoCancel.getText().trim();
            
            ResultadoMediator res = mediator.cancelar(numero, motivo, LocalDateTime.now());
            
            if (res != null && res.isOperacaoRealizada()) {
                JOptionPane.showMessageDialog(this, "Cancelamento efetuado!");
                txtNumOrdemCancel.setText(""); txtMotivoCancel.setText("");
            } else if (res != null) {
                 mostrarErros(res);
            }
        } catch (ExcecaoNegocio e) {
            tratarErroNegocio(e);
        }
    }

    private void acaoFechar() {
        try {
            String numero = txtNumOrdemFechar.getText().trim();
            String relatorio = txtRelatorio.getText().trim();
            boolean pago = chkPago.isSelected();
            
            FechamentoOrdemServico dados = new FechamentoOrdemServico(numero, LocalDate.now(), pago, relatorio);
            ResultadoMediator res = mediator.fechar(dados);
            
            if (res != null && res.isOperacaoRealizada()) {
                JOptionPane.showMessageDialog(this, "Ordem finalizada com sucesso!");
                txtNumOrdemFechar.setText(""); txtRelatorio.setText(""); chkPago.setSelected(false);
            } else if (res != null) {
                mostrarErros(res);
            }
        } catch (ExcecaoNegocio e) {
            tratarErroNegocio(e);
        }
    }
    
    private void tratarErroNegocio(ExcecaoNegocio e) {
        if (e.getRes() != null) mostrarErros(e.getRes());
        else JOptionPane.showMessageDialog(this, e.getMessage(), "Erro de Validação", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarErros(ResultadoMediator res) {
        if (res.getMensagensErro() != null && res.getMensagensErro().tamanho() > 0) {
            StringBuilder sb = new StringBuilder("Verifique os seguintes pontos:\n");
            for (String s : res.getMensagensErro().listar()) sb.append("- ").append(s).append("\n");
            JOptionPane.showMessageDialog(this, sb.toString(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }
}