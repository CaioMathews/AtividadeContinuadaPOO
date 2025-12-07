package br.edu.cs.poo.ac.ordem.mediators;

import br.edu.cs.poo.ac.ordem.daos.DesktopDAO;
import br.edu.cs.poo.ac.ordem.daos.NotebookDAO;
import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.utils.ListaString;
import br.edu.cs.poo.ac.utils.StringUtils;

/**
 * Mediator para gerenciar as operações de CRUD para Notebooks e Desktops.
 * Implementa o padrão Singleton.
 */
public class EquipamentoMediator {

    private static EquipamentoMediator instancia;
    private DesktopDAO desktopDAO;
    private NotebookDAO notebookDAO;

    private EquipamentoMediator() {
        desktopDAO = new DesktopDAO();
        notebookDAO = new NotebookDAO();
    }

    public static EquipamentoMediator getInstancia() {
        if (instancia == null) {
            instancia = new EquipamentoMediator();
        }
        return instancia;
    }

    private String gerarChave(Desktop desk) {
        return desk.getIdTipo() + desk.getSerial();
    }

    private String gerarChave(Notebook note) {
        return note.getIdTipo() + note.getSerial();
    }

    // --- Métodos de Inclusão ---

    public ResultadoMediator incluirDesktop(Desktop desk) {
        ResultadoMediator validacao = validarDesktop(desk);
        if (!validacao.isValidado()) {
            return validacao;
        }
        if (desktopDAO.buscar(gerarChave(desk)) != null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do desktop já existente");
            return new ResultadoMediator(true, false, erros);
        }
        boolean ok = desktopDAO.incluir(desk);
        return new ResultadoMediator(true, ok, new ListaString());
    }

    public ResultadoMediator incluirNotebook(Notebook note) {
        ResultadoMediator validacao = validarNotebook(note);
        if (!validacao.isValidado()) {
            return validacao;
        }
        if (notebookDAO.buscar(note) != null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do notebook já existente");
            return new ResultadoMediator(true, false, erros);
        }
        boolean ok = notebookDAO.incluir(note);
        return new ResultadoMediator(true, ok, new ListaString());
    }

    // --- Métodos de Alteração ---

    public ResultadoMediator alterarDesktop(Desktop desk) {
        ResultadoMediator validacao = validarDesktop(desk);
        if (!validacao.isValidado()) {
            return validacao;
        }
        if (desktopDAO.buscar(gerarChave(desk)) == null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do desktop não existente");
            return new ResultadoMediator(true, false, erros);
        }
        boolean ok = desktopDAO.alterar(desk);
        return new ResultadoMediator(true, ok, new ListaString());
    }

    public ResultadoMediator alterarNotebook(Notebook note) {
        ResultadoMediator validacao = validarNotebook(note);
        if (!validacao.isValidado()) {
            return validacao;
        }
        if (notebookDAO.buscar(note) == null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do notebook não existente");
            return new ResultadoMediator(true, false, erros);
        }
        boolean ok = notebookDAO.alterar(note);
        return new ResultadoMediator(true, ok, new ListaString());
    }

    // --- Métodos de Exclusão ---

    public ResultadoMediator excluirNotebook(String idTipoSerial) {
        ListaString erros = new ListaString();
        if (StringUtils.estaVazia(idTipoSerial)) {
            erros.adicionar("Id do tipo + serial do notebook não informado");
            return new ResultadoMediator(false, false, erros);
        }
        
        String serial = idTipoSerial.length() > 2 ? idTipoSerial.substring(2) : idTipoSerial;
        Notebook tempNote = new Notebook(serial, null, false, 0.0, false);
        
        if (notebookDAO.buscar(tempNote) == null) {
            erros.adicionar("Serial do notebook não existente");
            return new ResultadoMediator(true, false, erros);
        }
        
        boolean ok = notebookDAO.excluir(tempNote);
        return new ResultadoMediator(true, ok, erros);
    }

    public ResultadoMediator excluirDesktop(String idTipoSerial) {
        ListaString erros = new ListaString();
        if (StringUtils.estaVazia(idTipoSerial)) {
            erros.adicionar("Id do tipo + serial do desktop não informado");
            return new ResultadoMediator(false, false, erros);
        }
        
        if (desktopDAO.buscar(idTipoSerial) == null) {
            erros.adicionar("Serial do desktop não existente");
            return new ResultadoMediator(true, false, erros);
        }
        
        boolean ok = desktopDAO.excluir(idTipoSerial);
        return new ResultadoMediator(true, ok, erros);
    }

    // --- Métodos de Busca ---

    public Notebook buscarNotebook(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            return null;
        }
        String serial = idTipoSerial.length() > 2 ? idTipoSerial.substring(2) : idTipoSerial;
        Notebook tempNote = new Notebook(serial, null, false, 0.0, false);
        return notebookDAO.buscar(tempNote);
    }

    public Desktop buscarDesktop(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            return null;
        }
        return desktopDAO.buscar(idTipoSerial);
    }

    // --- Métodos de Validação ---

    public ResultadoMediator validarDesktop(Desktop desk) {
        if (desk == null) {
            ListaString erros = new ListaString();
            erros.adicionar("Desktop não informado");
            return new ResultadoMediator(false, false, erros);
        }
        DadosEquipamento dados = new DadosEquipamento(desk.getSerial(), desk.getDescricao(), desk.isEhNovo(), desk.getValorEstimado());
        return validar(dados);
    }

    public ResultadoMediator validarNotebook(Notebook note) {
        if (note == null) {
            ListaString erros = new ListaString();
            erros.adicionar("Notebook não informado");
            return new ResultadoMediator(false, false, erros);
        }
        DadosEquipamento dados = new DadosEquipamento(note.getSerial(), note.getDescricao(), note.isEhNovo(), note.getValorEstimado());
        return validar(dados);
    }

    public ResultadoMediator validar(DadosEquipamento equip) {
        ListaString erros = new ListaString();
        if (equip == null) {
            erros.adicionar("Dados básicos do equipamento não informados");
            return new ResultadoMediator(false, false, erros);
        }

        if (StringUtils.estaVazia(equip.getDescricao())) {
            erros.adicionar("Descrição não informada");
        } else {
            if (equip.getDescricao().length() < 10) {
                erros.adicionar("Descrição tem menos de 10 caracteres");
            }
            if (equip.getDescricao().length() > 150) {
                erros.adicionar("Descrição tem mais de 150 caracteres");
            }
        }

        if (StringUtils.estaVazia(equip.getSerial())) {
            erros.adicionar("Serial não informado");
        }

        if (equip.getValorEstimado() <= 0) {
            erros.adicionar("Valor estimado menor ou igual a zero");
        }

        boolean validado = erros.tamanho() == 0;
        return new ResultadoMediator(validado, false, erros);
    }
}

