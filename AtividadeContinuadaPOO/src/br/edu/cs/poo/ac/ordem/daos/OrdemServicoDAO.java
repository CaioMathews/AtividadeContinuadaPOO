package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.OrdemServico;
import br.edu.cs.poo.ac.utils.Registro;

public class OrdemServicoDAO extends DAOGenerico {
    
    @Override
    public Class<?> getClasseEntidade() {
        return OrdemServico.class;
    }

    public OrdemServico buscar(String numero) {
        return (OrdemServico) super.buscar(numero);
    }
    
    // Método de conveniência para manter compatibilidade se necessário, ou uso direto do buscar(String)
    public OrdemServico buscar(OrdemServico ordemServico) {
    	return buscar(ordemServico.getNumero());
    }

    public boolean incluir(OrdemServico ordemServico) {
        return super.incluir(ordemServico);
    }

    public boolean alterar(OrdemServico ordemServico) {
        return super.alterar(ordemServico);
    }

    public boolean excluir(OrdemServico ordemServico) {
        return super.excluir(ordemServico.getNumero());
    }

    public OrdemServico[] buscarTodos() {
        Registro[] ret = super.buscarTodos();
        OrdemServico[] retorno = new OrdemServico[ret.length];
        for (int i = 0; i < ret.length; i++) {
            retorno[i] = (OrdemServico) ret[i];
        }
        return retorno;
    }
}