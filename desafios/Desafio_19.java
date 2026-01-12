package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio_19 {

	public static void main(String[] args) {
		Desafio_19 desafio_19 = new Desafio_19();
		desafio_19.divisiveis();
	}

	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

	public void divisiveis() {
		List<Integer> divisiveis = numeros.stream().filter(n -> (n % 3 == 0) || (n % 5 == 0)).collect(Collectors.toList());
		Integer somaDosDivisiveis = numeros.stream().filter(n -> (n % 3 == 0) || (n % 5 == 0)).reduce(0,Integer::sum);
		
		System.out.printf("Soma dos números da lista que são divisíveis tanto por 3 quanto por 5: %s -> %d", divisiveis, somaDosDivisiveis);
	}
}
