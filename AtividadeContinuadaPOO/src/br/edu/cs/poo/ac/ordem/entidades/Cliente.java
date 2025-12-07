package br.edu.cs.poo.ac.ordem.entidades;

import br.edu.cs.poo.ac.utils.Registro;
import java.time.LocalDate;

public class Cliente implements Registro {
	
	private String cpfCnpj;
	private String nome;
	private Contato contato;
	private LocalDate dataCadastro;
	
	public Cliente(String cpfCnpj, String nome, Contato contato, LocalDate dataCadastro) {
		this.cpfCnpj = cpfCnpj;
		this.nome = nome;
		this.contato = contato;
		this.dataCadastro = dataCadastro;
	}
	
	@Override
	public String getId() {
		return this.cpfCnpj;
	}
	
	public String getCpfCnpj() {
		return this.cpfCnpj;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNome (String nome) {
		this.nome = nome;
	}
	
	public Contato getContato() {
		return this.contato;
	}
	
	public void setContato (Contato contato) {
		this.contato = contato;
	}
	
	public LocalDate getDataCadastro() {
		return this.dataCadastro;
	}
	
	public int getIdadeCadastro() {
		return LocalDate.now().getYear() - dataCadastro.getYear();
	}
}