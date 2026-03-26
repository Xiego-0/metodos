import java.util.Scanner;

public class Sorteio {
	public static int[] lerNumeros() {
		Scanner in = new Scanner (System.in);
		int[] numeros = new int[2];
		System.out.println("Digite o primeiro número: ");
		numeros[0] = in.nextInt();
		System.out.println("Digite o segundo número ");
		numeros [1] = in.nextInt();
		
		return numeros;
	}
	
	public static int[] sortear() {
		int[] numeros = new int[2];
		
		numeros[0] = (int) (Math.random() * 10);
		numeros[1] = (int) (Math.random() * 10);
		
		return numeros;
	}
	
	public static boolean compararNumeros(int[] numerosLidos, int[] numerosSorteados) {

	    boolean resultado = (numerosLidos[0] == numerosSorteados[0] && numerosLidos[1] == numerosSorteados[1]);

	    return resultado;
	}
	
	public void executarSorteio() {

	    int[] numerosLidos = lerNumeros();
	    int[] numerosSorteados = sortear();

	    System.out.println("Números digitados: " + numerosLidos[0] + " e " + numerosLidos[1]);

	    System.out.println("Números sorteados: " + numerosSorteados[0] + " e " + numerosSorteados[1]);

	    boolean resultado = compararNumeros(numerosLidos, numerosSorteados);

	    System.out.println("Resultado: " + resultado);
	}
}

