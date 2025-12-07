package br.edu.cs.poo.ac.utils;

public class ResultadoValidacaoCPFCNPJ {
	private boolean isCPF;
	private boolean isCNPJ;
	private boolean valido;  
	private ErroValidacaoCPFCNPJ erroValidacao;
	public ResultadoValidacaoCPFCNPJ(boolean valido, boolean isCPF, boolean isCNPJ, ErroValidacaoCPFCNPJ erroValidacao) {
		this.valido = valido;
		this.isCPF = isCPF;
		this.isCNPJ = isCNPJ;
		this.erroValidacao = erroValidacao;
	}
	public boolean isCPF() {
		return isCPF;
	}
	public boolean isCNPJ() {
		return isCNPJ;
	}
	public ErroValidacaoCPFCNPJ getErroValidacao() {
		return erroValidacao;
	}
	public boolean isValido() {
        return valido; 
    }
}