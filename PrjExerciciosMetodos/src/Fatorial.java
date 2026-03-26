import java.util.Scanner;

public class Fatorial {
	public static void fatorial() {
		Scanner in = new Scanner (System.in);
		int i, n, fat;
		System.out.println("Digite seu número");
		
		n = in.nextInt();
		fat = 1;
		for(i=1; i <= n; i++) {
			fat = fat*i;
		}
		System.out.println("O fatorial de " + n + " é " +fat);
	}
}
