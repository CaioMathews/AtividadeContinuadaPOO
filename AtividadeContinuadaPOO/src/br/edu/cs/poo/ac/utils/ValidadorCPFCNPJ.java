package br.edu.cs.poo.ac.utils;

public class ValidadorCPFCNPJ {
	private ErroValidacaoCPFCNPJ erro;
	
	public static ResultadoValidacaoCPFCNPJ validarCPFCNPJ(String cpfCnpj) {
        if (cpfCnpj == null || cpfCnpj.isBlank()) {
            return new ResultadoValidacaoCPFCNPJ(false, false, false, ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ);
        }

        String apenasNumeros = cpfCnpj.replaceAll("\\D", "");

        if (apenasNumeros.length() != 11 && apenasNumeros.length() != 14) {
            return new ResultadoValidacaoCPFCNPJ(false, false, false, ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ);
        }

        if (apenasNumeros.length() == 11) {
            ErroValidacaoCPFCNPJ erro = validarCPF(apenasNumeros);
            boolean valido = (erro == null);
            return new ResultadoValidacaoCPFCNPJ(valido, true, false, erro);
        } else {
            ErroValidacaoCPFCNPJ erro = validarCNPJ(apenasNumeros);
            boolean valido = (erro == null);
            return new ResultadoValidacaoCPFCNPJ(valido, false, true, erro);
        }
    }
	
	public static boolean isCPF(String valor) {
		if (valor.length()==11) {
			return true;
		}
		return false;
	}
	
	public static boolean isCNPJ(String valor) {
		if (valor.length()==14) {
			return true;
		}
		return false;
	}
	
	public static ErroValidacaoCPFCNPJ validarCPF(String cpf) {
		if (isDigitoVerificadorValidoCPF(cpf) == false) {
			return ErroValidacaoCPFCNPJ.CPF_CNPJ_COM_DV_INVALIDO;
		}
		if (cpf == null || cpf.isBlank()) {
			return ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ;
		}
		if (cpf.length() > 11 || cpf.length() < 10) {
			return ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ;
		}
		return null;
	}
	
	public static ErroValidacaoCPFCNPJ validarCNPJ(String cnpj) {
		if (isDigitoVerificadorValidoCNPJ(cnpj) == false) {
			return ErroValidacaoCPFCNPJ.CPF_CNPJ_COM_DV_INVALIDO;
		}
		if (cnpj == null || cnpj.isBlank()) {
			return ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ;
		}
		if(cnpj.length() > 14 || cnpj.length() < 14) {
			return ErroValidacaoCPFCNPJ.CPF_CNPJ_NAO_E_CPF_NEM_CNPJ;
		}
		return null;
	}
	
	private static boolean isDigitoVerificadorValidoCPF(String cpf) {
		
	    if (cpf == null || cpf.length() != 11) {
	        return false;
	    }

	    int soma = 0, resto, digito1, digito2;

	    for (int i = 0; i < 9; i++) {
	        soma += (cpf.charAt(i) - '0') * (10 - i);
	    }

	    resto = 11 - (soma % 11);

	    if (resto == 10 || resto == 11) {
	        digito1 = 0;
	    } else {
	        digito1 = resto;
	    }

	    soma = 0;
	    for (int i = 0; i < 10; i++) {
	        soma += (cpf.charAt(i) - '0') * (11 - i);
	    }

	    resto = 11 - (soma % 11);

	    if (resto == 10 || resto == 11) {
	        digito2 = 0;
	    } else {
	        digito2 = resto;
	    }

	    if (digito1 == (cpf.charAt(9) - '0') && digito2 == (cpf.charAt(10) - '0')) {
	        return true;
	    } else {
	        return false;
	    }
	    
	}

	private static boolean isDigitoVerificadorValidoCNPJ(String cnpj) {
	    if (cnpj == null || cnpj.length() != 14) {
	        return false;
	    }

	    int[] peso1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
	    int[] peso2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

	    int soma = 0, resto, digito1, digito2;

	    for (int i = 0; i < 12; i++) {
	        soma += (cnpj.charAt(i) - '0') * peso1[i];
	    }

	    resto = soma % 11;

	    if (resto < 2) {
	        digito1 = 0;
	    } else {
	        digito1 = 11 - resto;
	    }

	    soma = 0;
	    for (int i = 0; i < 13; i++) {
	        soma += (cnpj.charAt(i) - '0') * peso2[i];
	    }

	    resto = soma % 11;

	    if (resto < 2) {
	        digito2 = 0;
	    } else {
	        digito2 = 11 - resto;
	    }

	    if (digito1 == (cnpj.charAt(12) - '0') && digito2 == (cnpj.charAt(13) - '0')) {
	        return true;
	    } else {
	        return false;
	    }
	    
	}
	
	public ErroValidacaoCPFCNPJ getErro() { 
        return erro;
    }

}

