package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_1 {
	
	public static void main(String[] args) {
		Desafio_1 desafio_1 = new Desafio_1();
		desafio_1.ordemNumerica();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void ordemNumerica() {
		List<Integer> ordemNumerica = numeros.stream().sorted().collect(Collectors.toList());
		System.out.printf("Ordenando a lista %s em ordem crescente -> %s", numeros, ordemNumerica);
	}

}
