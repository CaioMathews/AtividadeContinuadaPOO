package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.utils.Registro;

public class NotebookDAO extends DAOGenerico {

    @Override
    public Class<?> getClasseEntidade() {
        return Notebook.class;
    }

    public Notebook buscar(Notebook notebook) {
        return buscar(notebook.getId());
    }
    
    public Notebook buscar(String id) {
        return (Notebook) super.buscar(id);
    }

    public boolean incluir(Notebook notebook) {
        return super.incluir(notebook);
    }

    public boolean alterar(Notebook notebook) {
        return super.alterar(notebook);
    }

    public boolean excluir(Notebook notebook) {
        return super.excluir(notebook.getId());
    }

    public Notebook[] buscarTodos() {
        Registro[] ret = super.buscarTodos();
        Notebook[] retorno = new Notebook[ret.length];
        for (int i = 0; i < ret.length; i++) {
            retorno[i] = (Notebook) ret[i];
        }
        return retorno;
    }
}