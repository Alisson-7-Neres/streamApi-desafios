package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_8 {
	
	public static void main(String[] args) {
		Desafio_8 desafio_8 = new Desafio_8();
		desafio_8.somarTodosOsNumeros();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void somarTodosOsNumeros() {
		int soma = numeros.stream().mapToInt(Integer::intValue).sum();
		System.out.printf("Somandos todos os elementos da lista %s -> %s", numeros, soma);
	}

}
