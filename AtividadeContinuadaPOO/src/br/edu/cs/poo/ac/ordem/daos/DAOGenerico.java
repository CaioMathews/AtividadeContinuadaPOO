package br.edu.cs.poo.ac.ordem.daos;

import java.io.Serializable;
import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.utils.Registro;

public abstract class DAOGenerico {
    
    protected CadastroObjetos cadastroObjetos;
    
    public DAOGenerico() {
        cadastroObjetos = new CadastroObjetos(getClasseEntidade());
    }
    
    public abstract Class<?> getClasseEntidade();
    
    public Registro buscar(String id) {
        return (Registro) cadastroObjetos.buscar(id);
    }
    
    public boolean incluir(Registro registro) {
        if (buscar(registro.getId()) == null) {
            cadastroObjetos.incluir(registro, registro.getId());
            return true;
        }
        return false;
    }
    
    public boolean alterar(Registro registro) {
        if (buscar(registro.getId()) != null) {
            cadastroObjetos.alterar(registro, registro.getId());
            return true;
        }
        return false;
    }
    
    public boolean excluir(String id) {
        if (buscar(id) != null) {
            cadastroObjetos.excluir(id);
            return true;
        }
        return false;
    }
    
    public Registro[] buscarTodos() {
        Serializable[] rets = cadastroObjetos.buscarTodos();
        if (rets == null) return new Registro[0];
        
        Registro[] registros = new Registro[rets.length];
        for(int i = 0; i < rets.length; i++) {
            registros[i] = (Registro) rets[i];
        }
        return registros;
    }
}