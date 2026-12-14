import java.util.Scanner;
import java.util.InputMismatchException;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] clientes = {"Ana Silva", null, "Carlos Souza"};

        for (;;) {
            System.out.print("Digite o código do cliente (0 a 2) ou -1 para sair: ");
			
			try {
				int codigo = scan.nextInt();
				if (codigo == -1) {
					break;
				}
				System.out.printf("Cliente selecionado: %s\n\n", formatarNome(clientes, codigo));
				
			}catch(InputMismatchException e){
				System.out.println("Digite apenas numeros");
				scan.nextLine();
			}catch(NullPointerException e) {
				System.out.println("Valor nulo, tente novamente outro valor");
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("fora do limite do array, tente outro numero!");
			}
			

        }
    }

    public static String formatarNome(String[] lista, int pos) {
        return lista[pos].toUpperCase();
    }
}
