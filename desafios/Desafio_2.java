package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_2 {
	
	public static void main(String[] args) {
		Desafio_2 desafio_2 = new Desafio_2();
		desafio_2.somaDosNumerosPares();
	}

	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void somaDosNumerosPares() {
		Integer somaDosNumerosPares = numeros.stream().filter(n -> (n % 2 == 0)).reduce(0, Integer::sum);
		System.out.printf("Soma dos números %s - Pares -> %s", numeros, somaDosNumerosPares);
	}
}
