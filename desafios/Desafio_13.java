package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_13 {
	
	public static void main(String[] args) {
		Desafio_13 desafio_13 = new Desafio_13();
		desafio_13.intervalo();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void intervalo() {
		List<Integer> intervalo =  numeros.stream().filter(n -> (n >= 5 && n <=10)).collect(Collectors.toList());
		System.out.println("Números que estão dentro de um intervalo específico (5 e 10) -> " + intervalo);
	}

}
