import java.util.Scanner;

public class Exercicio1 {
	public static void main(String[] args) {
	
		Scanner scan = new Scanner(System.in);
		int[] numeradores = {100, 250, 500};
		
		for (;;) {
			System.out.print("Digite o índice do numerador (0 a 2) ou 'sair': ");
			String entrada = scan.next();
			if (entrada.equalsIgnoreCase("sair")) break;
			
			try {
				int indice = Integer.parseInt(entrada);
		
				System.out.print("Digite o valor do divisor: ");
				int divisor = Integer.parseInt(scan.next());
				
				int resultado = calcularDivisao(numeradores, indice, divisor);
				System.out.printf("Resultado: %d\n\n", resultado);
			} catch(NumberFormatException e){
				System.out.println("Digite apenas numeros");
			} catch(ArithmeticException e) {
				System.out.println("Impossivel realizar a divisão por 0");
			}catch(ArrayIndexOutOfBoundsException e){
				System.out.println("Numero errado digite entre 0 e 2");
			}
		
		}
		
	}
	
	public static int calcularDivisao(int[] lista, int pos, int div) {
		return lista[pos] / div;
	}
}


