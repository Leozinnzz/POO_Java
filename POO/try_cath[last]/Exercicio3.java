import java.util.Scanner;
import java.util.InputMismatchException;

public class Exercicio3 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		for (;;) {
			System.out.print("Digite o tamanho do lote ou 'fim' para encerrar: ");
			
			try {
				String entrada = scan.next();
				if (entrada.equalsIgnoreCase("fim")) break;
				
				int tamanho = Integer.parseInt(entrada);
				int[] lote = criarLote(tamanho);
				
				System.out.print("Digite o código do produto (mínimo 4 caracteres): ");
				String codigoProduto = scan.next();
				
				System.out.printf("Lote de %d posições | Prefixo: %s\n\n", lote.length,
				extrairPrefixo(codigoProduto));
			}catch(NumberFormatException e) {
				System.out.println("Digite apenas numeros positivos");
			}catch(StringIndexOutOfBoundsException e) {
				System.out.println("Digite um indice menor para a manipulação de String");
			}catch(NegativeArraySizeException e) {
				System.out.println("O tamanho do vetor não pode ser negativo");
			}
		}
	}
	public static int[] criarLote(int qtd) {
		return new int[qtd];
	}
	public static String extrairPrefixo(String texto) {	
		return texto.substring(0, 4).toUpperCase();
	}
}
