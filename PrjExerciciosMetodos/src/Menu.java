import java.util.Scanner;

public class Menu {
	public static void exibirMenu(){
		int opcao;
		
		Scanner in = new Scanner (System.in);
		System.out.println("1 – Área do Retângulo");
		System.out.println("2 – Área do Triângulo");
		System.out.println("3 – Área do Círculo");
		System.out.println("4 – Área do Losango");
		System.out.println("5 – Sair");
		
		System.out.println("Escolha uma opção: ");
		opcao = in.nextInt();
		System.out.println("Opção escolhida " + opcao);
	}
}
