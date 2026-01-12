package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_5 {
	
	public static void main(String[] args) {
		Desafio_5 desafio_5 = new Desafio_5();
		desafio_5.mediaMaiorQueCinco();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void mediaMaiorQueCinco() {
		double media = numeros.stream().filter(n -> (n > 5)).mapToInt(Integer::intValue).average().getAsDouble();
		List<Integer> maiorQueCinco = numeros.stream().filter(n -> (n > 5)).collect(Collectors.toList());
		System.out.printf("A media dos números maior que 5: %s -> %s", maiorQueCinco, media);
	}

}
