package br.edu.cs.poo.ac.utils;

public class StringUtils {

	public static boolean estaVazia(String str) {
		return str == null || str.trim().isEmpty();
	}
	
	public static boolean tamanhoExcedido(String str, int tamanho) {
		if (tamanho < 0) {
            return false;
        }
        if (str == null) {
            return tamanho > 0;
        }
		return str.length() > tamanho;
	}
	
	public static boolean emailValido(String email) {
		if (email == null) {
			return false;
		}
		return email.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
	}
	
	public static boolean telefoneValido(String tel) {
		if (tel == null) {
			return false;
		}
		return tel.matches("^\\(\\d{2}\\)\\d{8,9}$");
	}
	
	
	public static boolean tamanhoMenor(String str,int tamanho) {
		int len = (str == null) ? 0 : str.length();
        return len < tamanho;
	}
	
}
