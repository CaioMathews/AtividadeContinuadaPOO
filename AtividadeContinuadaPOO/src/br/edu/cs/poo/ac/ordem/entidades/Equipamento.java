package br.edu.cs.poo.ac.ordem.entidades;

import br.edu.cs.poo.ac.utils.Registro;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
public abstract class Equipamento implements Registro {
	
	private String serial;
	private String descricao;
	private boolean ehNovo;
	private double valorEstimado;
	
	public abstract String getIdTipo();

	@Override
	public String getId() {
		return getIdTipo() + serial;
	}
}