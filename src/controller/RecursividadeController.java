package controller;

public class RecursividadeController {

	public RecursividadeController() {
		super();
	}
	
	public int potencia(int base, int expoente) {
		if (expoente == 0) {
			return 1; //Condição de parada
		} else {
			expoente = expoente - 1;
			return base * potencia(base, expoente);
		}
	}
	
	public int divisao(int dividendo, int divisor) {
		if (dividendo < divisor) {
			return 0;
		} else {
			dividendo = dividendo - divisor;
			return 1 + divisao(dividendo, divisor);
		}
	}
	
	public int somaVetor(int[] vetor, int tamanho) {
		if (tamanho == 0) {
			return 0;
		} else {
			int valor = vetor[tamanho - 1];
			tamanho = tamanho - 1;
			return valor + somaVetor(vetor, tamanho);
		}
	}
	
}
