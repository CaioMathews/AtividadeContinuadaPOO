package br.edu.cs.poo.ac.ordem.mediators;

import java.time.LocalDate;
import br.edu.cs.poo.ac.ordem.daos.ClienteDAO;
import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.utils.ListaString;
import br.edu.cs.poo.ac.utils.ValidadorCPFCNPJ;
import br.edu.cs.poo.ac.utils.ResultadoValidacaoCPFCNPJ;
import br.edu.cs.poo.ac.utils.ErroValidacaoCPFCNPJ;

public class ClienteMediator {

    private static ClienteMediator instancia;
    private ClienteDAO dao;

    private ClienteMediator() {
        dao = new ClienteDAO();
    }

    public static ClienteMediator getInstancia() {
        if (instancia == null) {
            instancia = new ClienteMediator();
        }
        return instancia;
    }

    public ResultadoMediator incluir(Cliente cliente) {
        ResultadoMediator validacao = validar(cliente);
        if (!validacao.isValidado()) {
            return validacao;
        }

        ListaString erros = new ListaString();
        if (dao.buscar(cliente.getCpfCnpj()) != null) {
            erros.adicionar("CPF/CNPJ já existente");
            return new ResultadoMediator(true, false, erros);
        }

        boolean ok = dao.incluir(cliente);
        return new ResultadoMediator(true, ok, erros);
    }

    public ResultadoMediator alterar(Cliente cliente) {
        ResultadoMediator validacao = validar(cliente);
        if (!validacao.isValidado()) {
            return validacao;
        }

        ListaString erros = new ListaString();
        if (dao.buscar(cliente.getCpfCnpj()) == null) {
            erros.adicionar("CPF/CNPJ inexistente");
            return new ResultadoMediator(true, false, erros);
        }

        boolean ok = dao.alterar(cliente);
        return new ResultadoMediator(true, ok, erros);
    }

    public ResultadoMediator excluir(String cpfCnpj) {
        ListaString erros = new ListaString();

        if (cpfCnpj == null || cpfCnpj.trim().isEmpty()) {
            erros.adicionar("CPF/CNPJ não informado");
            return new ResultadoMediator(false, false, erros);
        }

        Cliente cliente = dao.buscar(cpfCnpj);
        if (cliente == null) {
            erros.adicionar("CPF/CNPJ inexistente");
            return new ResultadoMediator(true, false, erros);
        }

        boolean ok = dao.excluir(cpfCnpj);
        return new ResultadoMediator(true, ok, erros);
    }

    public Cliente buscar(String cpfCnpj) {
        if (cpfCnpj == null || cpfCnpj.trim().isEmpty())
            return null;
        return dao.buscar(cpfCnpj);
    }
    
    public ResultadoMediator validar(Cliente cliente) {
        ListaString erros = new ListaString();

        if (cliente == null) {
            erros.adicionar("Cliente não informado");
            return new ResultadoMediator(false, false, erros);
        }

        String cpfCnpj = cliente.getCpfCnpj();
        if (cpfCnpj == null || cpfCnpj.trim().isEmpty()) {
            erros.adicionar("CPF/CNPJ não informado");
        } else {
            String apenasNumeros = cpfCnpj.replaceAll("\\D", "");
            
            if (apenasNumeros.length() == 11 && apenasNumeros.matches("(\\d)\\1{10}")) {
                erros.adicionar("CPF com todos os dígitos repetidos é inválido");
            } else if (apenasNumeros.length() == 14 && apenasNumeros.matches("(\\d)\\1{13}")) {
                erros.adicionar("CNPJ com todos os dígitos repetidos é inválido");
            } else {
                ResultadoValidacaoCPFCNPJ resultado = ValidadorCPFCNPJ.validarCPFCNPJ(cpfCnpj);
                if (!resultado.isValido()) {
                    ErroValidacaoCPFCNPJ erro = resultado.getErroValidacao();
                    if (erro != null) {
                        erros.adicionar(erro.getMensagem());
                    }
                }
            }
          
        }
        
        String nome = cliente.getNome();
        if (nome == null || nome.trim().isEmpty()) {
            erros.adicionar("Nome não informado");
        } else if (nome.length() > 50) {
            erros.adicionar("Nome tem mais de 50 caracteres");
        }

        Contato contato = cliente.getContato();
        LocalDate data = cliente.getDataCadastro();

        if (contato == null) {
            erros.adicionar("Contato não informado");
            if (data == null) {
                erros.adicionar("Data do cadastro não informada");
            } else if (data.isAfter(LocalDate.now())) {
                erros.adicionar("Data do cadastro não pode ser posterior à data atual");
            }
        } else {
        	
            if (data == null) {
                erros.adicionar("Data do cadastro não informada");
            } else if (data.isAfter(LocalDate.now())) {
                erros.adicionar("Data do cadastro não pode ser posterior à data atual");
            }

            String email = contato.getEmail();
            String celular = contato.getCelular();
            boolean zap = contato.isEhZap();
            boolean semEmail = (email == null || email.trim().isEmpty());
            boolean semCelular = (celular == null || celular.trim().isEmpty());

            if (semEmail && semCelular && !zap) {
                erros.adicionar("Celular e e-mail não foram informados");
            } else if (zap && semCelular) {
                erros.adicionar("Celular não informado e indicador de zap ativo");
            } else {
                if (!semEmail && !email.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                    erros.adicionar("E-mail está em um formato inválido");
                }
                if (!semCelular && !celular.matches("^\\(\\d{2}\\)\\d{8,9}$")) {
                    erros.adicionar("Celular está em um formato inválido");
                }
            }
        }

        boolean validado = erros.tamanho() == 0;
        return new ResultadoMediator(validado, false, erros);
    }
}

