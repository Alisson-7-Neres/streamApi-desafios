package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Desafio_17 {
	
	public static void main(String[] args) {
		Desafio_17 desafio_17 = new Desafio_17();
		desafio_17.numerosPrimos();
	}

	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void numerosPrimos() {
		Predicate<Integer> numerosPrimos = n -> {
			for(Integer percorrer : numeros) {
				if(n == percorrer && n%2 != 0) {
					System.out.printf("%d," , percorrer, "");
				}
			}
			return false;
		};
		
		numeros.stream().filter(numerosPrimos).forEach(System.out::println);
	}
}
