package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_12 {
	
	public static void main(String[] args) {
		Desafio_12 desafio_12 = new Desafio_12();
		desafio_12.produtosDaLista();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void produtosDaLista() {
		// reduce(valor inicial, (acumulador,próximo elemento)))
		int produtosDaLista = numeros.stream().reduce(1, (a,b) -> a*b);
		System.out.println("Produto de todos os números da lista " + numeros + " -> " + produtosDaLista);
	}

}
