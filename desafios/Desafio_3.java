package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_3 {
	
	public static void main(String[] args) {
		Desafio_3 desafio_3 = new Desafio_3();
		desafio_3.numerosPositivos();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void numerosPositivos() {
		boolean positivos =  numeros.stream().allMatch(n -> n > -1);
		System.out.printf("Todos os números da lista %s são positivos -> %b", numeros, positivos);
	}

}
