package br.edu.cs.poo.ac.ordem.telas;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JFormattedTextField;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.MaskFormatter;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.ordem.mediators.ClienteMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;

public class TelaCliente extends JFrame {

    private ClienteMediator mediator = ClienteMediator.getInstancia();
    
    private JPanel panel;
    private JTextField txtCpfCnpj;
    private JTextField txtNome;
    private JTextField txtEmail;
    private JTextField txtCelular;
    private JCheckBox chkEhZap;
    private JFormattedTextField txtDataCadastro;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private JButton btnBuscar;
    private JButton btnNovo;
    private JButton btnIncluir;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnCancelar;
    private JButton btnLimpar;

    public TelaCliente() {
        createContents();
    }

    private void createContents() {
        setTitle("Cadastro de Clientes (Swing)");
        setSize(550, 400); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(null);
        setContentPane(panel);

        JLabel lblCpfCnpj = new JLabel("CPF/CNPJ");
        lblCpfCnpj.setBounds(10, 13, 70, 20);
        panel.add(lblCpfCnpj);
        
        txtCpfCnpj = new JTextField();
        ((AbstractDocument) txtCpfCnpj.getDocument()).setDocumentFilter(new DocumentFilter() {
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                String currentText = fb.getDocument().getText(0, fb.getDocument().getLength());
                String newText = new StringBuilder(currentText).replace(offset, offset + length, text).toString();
                if (newText.replaceAll("\\D", "").length() <= 14) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }

            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                String currentText = fb.getDocument().getText(0, fb.getDocument().getLength());
                String newText = new StringBuilder(currentText).insert(offset, string).toString();
                if (newText.replaceAll("\\D", "").length() <= 14) {
                    super.insertString(fb, offset, string, attr);
                }
            }
        });
        
        txtCpfCnpj.setBounds(86, 10, 200, 26);
        panel.add(txtCpfCnpj);
        
        btnNovo = new JButton("Novo");
        btnNovo.setBounds(292, 8, 90, 30);
        panel.add(btnNovo);
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(388, 8, 90, 30);
        panel.add(btnBuscar);
        
        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(10, 53, 70, 20);
        panel.add(lblNome);
        
        txtNome = new JTextField();
        txtNome.setBounds(86, 50, 392, 26);
        panel.add(txtNome);
        
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(10, 93, 70, 20);
        panel.add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setBounds(86, 90, 392, 26);
        panel.add(txtEmail);

        JLabel lblCelular = new JLabel("Celular");
        lblCelular.setBounds(10, 133, 70, 20);
        panel.add(lblCelular);
        
        txtCelular = new JTextField();
        txtCelular.setBounds(86, 130, 200, 26);
        panel.add(txtCelular);
        
        chkEhZap = new JCheckBox("É WhatsApp?");
        chkEhZap.setBounds(300, 130, 150, 26);
        panel.add(chkEhZap);
        
        JLabel lblDataCadastro = new JLabel("Data Cadastro");
        lblDataCadastro.setBounds(10, 173, 100, 20);
        panel.add(lblDataCadastro);

        try {
            MaskFormatter dateFormatter = new MaskFormatter("##/##/####");
            txtDataCadastro = new JFormattedTextField(dateFormatter);
        } catch (ParseException e) {
            e.printStackTrace();
            txtDataCadastro = new JFormattedTextField(); 
        }
        txtDataCadastro.setBounds(110, 170, 100, 26);
        panel.add(txtDataCadastro);

        btnIncluir = new JButton("Incluir");
        btnIncluir.setBounds(10, 300, 90, 30); 
        panel.add(btnIncluir);

        btnAlterar = new JButton("Alterar");
        btnAlterar.setBounds(110, 300, 90, 30); 
        panel.add(btnAlterar);
        
        btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(210, 300, 90, 30); 
        panel.add(btnExcluir);
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(310, 300, 100, 30);
        panel.add(btnCancelar);
        
        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(420, 300, 90, 30); 
        panel.add(btnLimpar);

        adicionarListeners();
        resetarTela();
    }

    private void adicionarListeners() {
        txtCpfCnpj.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                String texto = txtCpfCnpj.getText();
                txtCpfCnpj.setText(formatCpfCnpj(texto));
            }
        });

        txtCelular.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                String texto = txtCelular.getText();
                txtCelular.setText(formatCelular(texto));
            }
        });

        btnNovo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String cpfCnpj = txtCpfCnpj.getText().replaceAll("\\D", "");
                if (cpfCnpj.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "CPF/CNPJ deve ser informado!");
                    return;
                }
                Cliente cliente = mediator.buscar(cpfCnpj);
                if (cliente != null) {
                    JOptionPane.showMessageDialog(null, "Cliente já existente!");
                } else {
                    txtCpfCnpj.setText(formatCpfCnpj(cpfCnpj));
                    habilitarCampos(true);
                    btnIncluir.setEnabled(true);
                }
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String cpfCnpj = txtCpfCnpj.getText().replaceAll("\\D", "");
                if (cpfCnpj.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "CPF/CNPJ deve ser informado!");
                    return;
                }
                Cliente cliente = mediator.buscar(cpfCnpj);
                if (cliente == null) {
                    JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
                } else {
                    preencherCampos(cliente);
                    habilitarCampos(true);
                    btnExcluir.setEnabled(true);
                    btnAlterar.setEnabled(true);
                }
            }
        });

        btnIncluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Cliente cliente = lerCampos();
                if (cliente == null) return; 

                ResultadoMediator res = mediator.incluir(cliente);
                
                if (res != null && !res.isOperacaoRealizada()) {
                    String erros = String.join("\n", res.getMensagensErro().listar());
                    JOptionPane.showMessageDialog(null, erros, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Cliente incluído com sucesso!");
                    resetarTela();
                }
            }
        });

        btnAlterar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Cliente cliente = lerCampos();
                if (cliente == null) return; 

                ResultadoMediator res = mediator.alterar(cliente);

                if (res != null && !res.isOperacaoRealizada()) {
                    String erros = String.join("\n", res.getMensagensErro().listar());
                    JOptionPane.showMessageDialog(null, erros, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Cliente alterado com sucesso!");
                    resetarTela();
                }
            }
        });
        
        btnExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente excluir este cliente?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String cpfCnpj = txtCpfCnpj.getText().replaceAll("\\D", "");
                    ResultadoMediator res = mediator.excluir(cpfCnpj);
                    if (res.isOperacaoRealizada()) {
                        JOptionPane.showMessageDialog(null, "Cliente excluído com sucesso!");
                        resetarTela();
                    } else {
                        String erros = String.join("\n", res.getMensagensErro().listar());
                        JOptionPane.showMessageDialog(null, erros, "Erro", JOptionPane.ERROR_MESSAGE);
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
                limparCampos();
            }
        });
    }
    
    private void habilitarCampos(boolean habilitar) {
        txtNome.setEnabled(habilitar);
        txtEmail.setEnabled(habilitar);
        txtCelular.setEnabled(habilitar);
        chkEhZap.setEnabled(habilitar);
        txtDataCadastro.setEnabled(habilitar); 
        btnCancelar.setEnabled(habilitar);

        txtCpfCnpj.setEnabled(!habilitar);
        btnBuscar.setEnabled(!habilitar);
        btnNovo.setEnabled(!habilitar);
    }
    
    private void limparCampos() {
        if (txtCpfCnpj.isEnabled()) {
            txtCpfCnpj.setText("");
        }
        txtNome.setText("");
        txtEmail.setText("");
        txtCelular.setText("");
        chkEhZap.setSelected(false);
        txtDataCadastro.setText(LocalDate.now().format(dateFormatter));
    }
    
    private void resetarTela() {
        limparCampos();
        habilitarCampos(false);
        btnExcluir.setEnabled(false);
        btnIncluir.setEnabled(false);
        btnAlterar.setEnabled(false);
    }
    
    private Cliente lerCampos() {
        String cpfCnpj = txtCpfCnpj.getText().replaceAll("\\D", "");
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String celular = txtCelular.getText();
        boolean ehZap = chkEhZap.isSelected();
        Contato contato = new Contato(email, celular, ehZap);
        
        LocalDate dataCadastro;
        try {
            String dateText = txtDataCadastro.getText().replaceAll("[ /]", "");
            if (dateText.isEmpty()) {
                 JOptionPane.showMessageDialog(null, "Data de cadastro é obrigatória.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                 return null;
            } else {
                dataCadastro = LocalDate.parse(txtDataCadastro.getText(), dateFormatter);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data de cadastro inválida. Use o formato DD/MM/AAAA.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        return new Cliente(cpfCnpj, nome, contato, dataCadastro);
    }

    private void preencherCampos(Cliente cliente) {
        txtCpfCnpj.setText(formatCpfCnpj(cliente.getCpfCnpj()));
        txtNome.setText(cliente.getNome());
        if (cliente.getContato() != null) {
            txtEmail.setText(cliente.getContato().getEmail());
            txtCelular.setText(formatCelular(cliente.getContato().getCelular()));
            chkEhZap.setSelected(cliente.getContato().isEhZap());
        }
        if (cliente.getDataCadastro() != null) {
            txtDataCadastro.setText(cliente.getDataCadastro().format(dateFormatter));
        } else {
            txtDataCadastro.setValue(null);
        }
    }

    private String formatCpfCnpj(String value) {
        if (value == null) {
            return "";
        }
        String unformatted = value.replaceAll("\\D", "");
        if (unformatted.length() == 11) {
            return unformatted.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
        } else if (unformatted.length() == 14) {
            return unformatted.replaceAll("(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})", "$1.$2.$3/$4-$5");
        }
        return value;
    }

    private String formatCelular(String value) {
        if (value == null) {
            return "";
        }
        String unformatted = value.replaceAll("\\D", "");
        if (unformatted.length() == 10) {
            return unformatted.replaceAll("(\\d{2})(\\d{8})", "($1)$2");
        } else if (unformatted.length() == 11) {
            return unformatted.replaceAll("(\\d{2})(\\d{9})", "($1)$2");
        }
        return value;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TelaCliente().setVisible(true);
            }
        });
    }
}

