package com.dio.streamApi.desafios;

import java.util.Arrays;
import java.util.List;

public class Desafio_18 {
	
	public static void main(String[] args) {
		
		Desafio_18 desafio_18 = new Desafio_18();
		desafio_18.saoIguais();
	}
	
	List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
	
	public void saoIguais() {
		boolean saoIguais = numeros.stream().allMatch(n -> n.equals(numeros.get(0)));
		System.out.println("Todos os números são iguais? " + saoIguais);
	}

}
