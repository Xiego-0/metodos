import java.util.Scanner;

public class Saudacao {
	public static void saudacaoPersonalizada(String nome) {
		Scanner in = new Scanner (System.in);
		
		System.out.println("Digite seu nome: ");
		nome = in.next();	
		System.out.println("Olá " + nome + ", seja bem-vindo(a)!");
		
	}
}
