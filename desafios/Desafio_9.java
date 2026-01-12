package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_9 {
	
	public static void main(String[] args) {
		Desafio_9 desafio_9 = new Desafio_9();
		desafio_9.numerosDistintos();
	}

	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void numerosDistintos() {
		boolean distintos = numeros.stream().distinct().count() == numeros.size();
		List<Integer> repetidos = numeros.stream().filter(n -> Collections.frequency(numeros, n) > 1).distinct().collect(Collectors.toList());
		System.out.printf("Todos os números da lista são distintos? %s -> %b", numeros, distintos);
		System.err.printf("%nNúmeros repetidos: %s", repetidos);
		
	}
}
