package view;

import controller.RecursividadeController;

public class Principal {

	public static void main(String[] args) {
		RecursividadeController rCont = 
				new RecursividadeController();
//		int base = 2;
//		int expoente = 5; 
//		int res = rCont.potencia(base, expoente);
//		System.out.println(res);
		
//		int dividendo = 35;
//		int divisor = 5;
//		int res = rCont.divisao(dividendo, divisor);
//		System.out.println(res);
		
		int[] vetor = {4,2,6,1,9,8,7};
		int soma = rCont.somaVetor(vetor, vetor.length);
		System.out.println(soma);
		
	}
	
}
