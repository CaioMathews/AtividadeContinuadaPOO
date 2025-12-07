package br.edu.cs.poo.ac.ordem.daos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.excecoes.ExcecaoObjetoJaExistente;
import br.edu.cs.poo.ac.excecoes.ExcecaoObjetoNaoExistente;
import br.edu.cs.poo.ac.utils.Registro;

public class DAORegistro<T extends Registro> {

    private CadastroObjetos cadastro;
    private String nomeClasse; 

    public DAORegistro(Class<T> tipo) {
        this.cadastro = new CadastroObjetos(tipo);
        this.nomeClasse = tipo.getSimpleName(); 
    }

    public void incluir(T reg) throws ExcecaoObjetoJaExistente {
        if (cadastro.buscar(reg.getId()) != null) {
            throw new ExcecaoObjetoJaExistente(nomeClasse + " já existente");
        }
        cadastro.incluir(reg, reg.getId());
    }

    public void alterar(T reg) throws ExcecaoObjetoNaoExistente {
        if (cadastro.buscar(reg.getId()) == null) {
            throw new ExcecaoObjetoNaoExistente(nomeClasse + " não existente");
        }
        cadastro.alterar(reg, reg.getId());
    }

    public void excluir(String id) throws ExcecaoObjetoNaoExistente {
        if (cadastro.buscar(id) == null) {
            throw new ExcecaoObjetoNaoExistente(nomeClasse + " não existente");
        }
        cadastro.excluir(id);
    }

    @SuppressWarnings("unchecked")
    public T buscar(String id) {
        return (T) cadastro.buscar(id);
    }

    @SuppressWarnings("unchecked")
    public List<T> buscarTodos() {
        Serializable[] arrays = cadastro.buscarTodos();
        List<T> lista = new ArrayList<>();
        if (arrays != null) {
            for (Serializable s : arrays) {
                lista.add((T) s);
            }
        }
        return lista;
    }
}