package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Desafio_16 {
	
	public static void main(String[] args) {
		Desafio_16 desafio_16 = new Desafio_16();
		desafio_16.numerosParesImpares();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void numerosParesImpares() {
		
		Predicate<Integer> numerosParesImpares = n -> {
			
			if(n%2 == 0) {
				System.out.printf("|Números pares: %d ", n);
			} else {
				System.out.println();
				System.out.printf("|Números ímpares: %d ", n);
			}
			
			return false;
		};
		numeros.stream().filter(numerosParesImpares).forEach(System.out::println);
	}

}
