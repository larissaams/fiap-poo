package br.com.fiapride.main;

import br.com.fiapride.model.carteira;

public class sistemaprincipal {
	public static void main(String[] args) {

	
		carteira minhacarteira = new carteira();
	    minhacarteira.material = "couro";
		minhacarteira.tamanho = "pequena";

		carteira carteiradoprofessor = new carteira();
		carteiradoprofessor.material = "tecido";
		carteiradoprofessor.tamanho = "grande";
		System.out.println("Minha carteira de: " + minhacarteira.material);
		System.out.println("A do professor de: " + carteiradoprofessor.material);

		}
	}

