import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Criando o vetor único do tipo Pessoa para armazenar até 10 registros (exemplo)
        Pessoa[] cadastro = new Pessoa[10];
        int totalCadastrados = 0;

        // Populando com alguns dados de exemplo para teste rápido
        cadastro[totalCadastrados++] = new Fornecedor("Empresa Aço Ltda", "Av. Industrial, 100", "34999998888", 50000.0f, 12000.0f);
        cadastro[totalCadastrados++] = new Administrador("Carlos Silva", "Rua das Flores, 12", "38988776655", 101, 4500.0f, 200, 800.0f);
        cadastro[totalCadastrados++] = new Operario("João Pedro", "Av. Central, 45", "38991112233", 102, 2800.0f, 150, 15000.0f, 5);
        cadastro[totalCadastrados++] = new Vendedor("Ana Souza", "Praça da Matriz, 89", "38988334455", 103, 3000.0f, 180, 45000.0f, 10);

        int opcao;
        do {
            System.out.println("\n========================================");
            System.out.println("   SISTEMA DE GESTÃO - EMPRESA IFNMG");
            System.out.println("========================================");
            System.out.println("1. Exibir informações de uma entrada específica (por índice)");
            System.out.println("2. Listar informações por Categoria");
            System.out.println("3. Cadastrar novo registro");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o índice do registro (0 a " + (totalCadastrados - 1) + "): ");
                    int indice = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (indice >= 0 && indice < totalCadastrados && cadastro[indice] != null) {
                        System.out.println("\n--- Dados do Registro [" + indice + "] ---");
                        System.out.println(cadastro[indice].toString());
                        
                        // Exibindo dados específicos usando Casting e instanceof
                        if (cadastro[indice] instanceof Fornecedor) {
                            Fornecedor f = (Fornecedor) cadastro[indice];
                            System.out.println("Saldo Atual (Crédito - Dívida): R$ " + f.obterSaldo());
                        } else if (cadastro[indice] instanceof Empregado) {
                            Empregado e = (Empregado) cadastro[indice];
                            System.out.println("Salário Líquido (com cálculos da função): R$ " + e.calcularSalario());
                        }
                    } else {
                        System.out.println("Índice inválido ou posição vazia!");
                    }
                    break;

                case 2:
                    System.out.println("\nEscolha a categoria para listar:");
                    System.out.println("1. Fornecedores");
                    System.out.println("2. Administradores");
                    System.out.println("3. Operários");
                    System.out.println("4. Vendedores");
                    System.out.print("Opção: ");
                    int cat = scanner.nextInt();
                    scanner.nextLine();

                    boolean encontrou = false;
                    System.out.println("\n--- Resultados da Listagem ---");
                    for (int i = 0; i < totalCadastrados; i++) {
                        if (cadastro[i] == null) continue;

                        if (cat == 1 && cadastro[i] instanceof Fornecedor) {
                            System.out.println("\n[Índice " + i + "]");
                            System.out.println(cadastro[i]);
                            System.out.println("Saldo: R$ " + ((Fornecedor) cadastro[i]).obterSaldo());
                            encontrou = true;
                        } else if (cat == 2 && cadastro[i] instanceof Administrador) {
                            System.out.println("\n[Índice " + i + "]");
                            System.out.println(cadastro[i]);
                            System.out.println("Salário Líquido: R$ " + ((Administrador) cadastro[i]).calcularSalario());
                            encontrou = true;
                        } else if (cat == 3 && cadastro[i] instanceof Operario) {
                            System.out.println("\n[Índice " + i + "]");
                            System.out.println(cadastro[i]);
                            System.out.println("Salário Líquido: R$ " + ((Operario) cadastro[i]).calcularSalario());
                            encontrou = true;
                        } else if (cat == 4 && cadastro[i] instanceof Vendedor) {
                            System.out.println("\n[Índice " + i + "]");
                            System.out.println(cadastro[i]);
                            System.out.println("Salário Líquido: R$ " + ((Vendedor) cadastro[i]).calcularSalario());
                            encontrou = true;
                        }
                    }
                    if (!encontrou) {
                        System.out.println("Nenhum registro encontrado nesta categoria.");
                    }
                    break;

                case 3:
                    if (totalCadastrados >= cadastro.length) {
                        System.out.println("Vetor cheio!");
                        break;
                    }
                    System.out.println("\nO que deseja cadastrar?");
                    System.out.println("1. Fornecedor");
                    System.out.println("2. Administrador");
                    System.out.println("3. Operário");
                    System.out.println("4. Vendedor");
                    System.out.print("Opção: ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();

                    if (tipo == 1) {
                        System.out.print("Valor do Crédito: ");
                        float credito = scanner.nextFloat();
                        System.out.print("Valor da Dívida: ");
                        float divida = scanner.nextFloat();
                        cadastro[totalCadastrados++] = new Fornecedor(nome, endereco, telefone, credito, divida);
                    } else {
                        // Todos os empregados pedem estes dados base
                        System.out.print("Código do Setor: ");
                        int setor = scanner.nextInt();
                        System.out.print("Salário Base: ");
                        float salario = scanner.nextFloat();
                        System.out.print("Descontos (impostos): ");
                        int descontos = scanner.nextInt();

                        if (tipo == 2) {
                            System.out.print("Ajuda de Custo: ");
                            float ajuda = scanner.nextFloat();
                            cadastro[totalCadastrados++] = new Administrador(nome, endereco, telefone, setor, salario, descontos, ajuda);
                        } else if (tipo == 3) {
                            System.out.print("Valor de Produção: ");
                            float prod = scanner.nextFloat();
                            System.out.print("Comissão (inteiro, ex: 2 para 2% ou conforme regra): ");
                            int comissao = scanner.nextInt();
                            cadastro[totalCadastrados++] = new Operario(nome, endereco, telefone, setor, salario, descontos, prod, comissao);
                        } else if (tipo == 4) {
                            System.out.print("Valor de Vendas: ");
                            float vendas = scanner.nextFloat();
                            System.out.print("Comissão (inteiro): ");
                            int comissao = scanner.nextInt();
                            cadastro[totalCadastrados++] = new Vendedor(nome, endereco, telefone, setor, salario, descontos, vendas, comissao);
                        }
                    }
                    System.out.println("Cadastrado com sucesso na posição " + (totalCadastrados - 1) + "!");
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
