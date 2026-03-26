
public class Aplicacao {
	public static void main(String[] args) {
		Menu menu = new Menu();
		menu.exibirMenu();
		 
		Saudacao saudacao = new Saudacao();
		saudacao.saudacaoPersonalizada(null);
		
		Sorteio executarSorteio = new Sorteio();
		executarSorteio.executarSorteio();
		
		Fatorial exibirFatorial = new Fatorial();
		exibirFatorial.fatorial();
		
	}
}
