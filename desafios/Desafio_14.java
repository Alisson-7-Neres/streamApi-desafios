package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_14 {

	public static void main(String[] args) {
		Desafio_14 desafio_14 = new Desafio_14();
		desafio_14.maiorNumeroPrimo();
	}

	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

	public void maiorNumeroPrimo() {
		int maior = numeros.stream().mapToInt(n-> n).max().getAsInt();
		System.out.println("Maior número da lista: " + numeros + " -> " + maior);
	}
}
