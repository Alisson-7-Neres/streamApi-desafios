package com.dio.streamApi.desafios;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_4 {
	
	public static void main(String[] args) {
		Desafio_4 desafio_4 = new Desafio_4();
		desafio_4.removerImpares();
	}
	
	/* Imutável */
	List<Integer> numerosImutavel = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	/*Mutável*/
	List<Integer> numeros = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3));
	public void removerImpares() {
		List<Integer> impares = numeros.stream().filter(n -> (n%2 != 0)).collect(Collectors.toList());
		numeros.removeIf(n -> (n%2 != 0));
		System.out.printf("Removendo números impares da lista %s -> %s", numerosImutavel, impares);
		System.err.printf("%nResultado final -> %s", numeros);
	}

}
