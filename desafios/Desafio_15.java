package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_15 {
	
	public static void main(String[] args) {
		Desafio_15 desafio_15 = new Desafio_15();
		desafio_15.numeroNegativo();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void numeroNegativo() {
		
		boolean numeroNegativo = numeros.stream().anyMatch(n -> (n < 0));
		System.out.println("A lista contém pelo menos um número negativo: " + numeroNegativo);
	}

}
