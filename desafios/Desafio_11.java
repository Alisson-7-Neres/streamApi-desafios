package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_11 {
	
	public static void main(String[] args) {
		
		Desafio_11 desafio_11 = new Desafio_11();
		desafio_11.somaDosQuadrados();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void somaDosQuadrados() {
		int somaDosQuadrados = numeros.stream().mapToInt(n -> n*n).sum();
		System.out.println("soma dos quadrados de todos os números da lista: " + numeros + " -> " + somaDosQuadrados);
	}

}
