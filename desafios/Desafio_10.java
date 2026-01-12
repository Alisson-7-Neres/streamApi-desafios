package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_10 {
	
	public static void main(String[] args) {
		Desafio_10 desafio_10 = new Desafio_10();
		desafio_10.ImparesMultiplos();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void ImparesMultiplos() {
		List<Integer> imparesMultiplos =  numeros.stream().filter(n -> (n % 3 == 0) || (n % 5 == 0)).collect(Collectors.toList());
		System.out.println("valores ímpares múltiplos de 3 ou de 5 -> " + imparesMultiplos);
	}

}
