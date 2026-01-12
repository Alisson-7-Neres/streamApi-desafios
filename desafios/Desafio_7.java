package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Desafio_7 {
	
	public static void main(String[] args) {
		Desafio_7 desafio_7 = new Desafio_7();
		desafio_7.segundoNumeroMaior();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void segundoNumeroMaior() {
		Optional<Integer> segundoNumeroMaior =  numeros.stream()
		.distinct() // remove os elementos repetidos
		.sorted((n1,n2) -> n2.compareTo(n1)) // ordem decrescente | .sorted((n1,n2) -> n1.compareTo(n2); ordem crescente
		.skip(1).findFirst(); // Ignora o primeiro elemento (10, 9, 8 ...) 
		
		System.out.printf("Segundo maior número da lista %s -> %s", numeros, segundoNumeroMaior.get());
		
	}

}
