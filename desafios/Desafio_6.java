package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_6 {
	
	public static void main(String[] args) {
		Desafio_6 desafio_6 = new Desafio_6();
		desafio_6.maiorQueDez();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void maiorQueDez() {
		boolean maiorQueDez = numeros.stream().allMatch(n -> (n > 10));
		System.out.printf("A lista %s tem algum número maior que 10? %b", numeros, maiorQueDez);
	}

}
