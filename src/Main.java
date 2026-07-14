import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Cliente cliente = new Cliente(
                "Ezequiel",
                "000.000.000-00"
        );

        Conta conta = new Conta(cliente, 1001);

        int opcao;

        do {

            System.out.println("\n==========================");
            System.out.println("       BANCO JAVA");
            System.out.println("==========================");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar saldo");
            System.out.println("4 - Dados da conta");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("Valor do depósito: R$ ");
                    double deposito = scanner.nextDouble();

                    conta.depositar(deposito);

                    System.out.println("✅ Depósito realizado!");

                    break;

                case 2:

                    System.out.print("Valor do saque: R$ ");
                    double saque = scanner.nextDouble();

                    conta.sacar(saque);

                    break;

                case 3:

                    conta.mostrarSaldo();

                    break;

                case 4:

                    System.out.println("\n===== DADOS DA CONTA =====");
                    System.out.println("Número da Conta: " + conta.getNumeroConta());
                    System.out.println("Cliente: " + cliente.getNome());
                    System.out.println("CPF: " + cliente.getCpf());
                    conta.mostrarSaldo();

                    break;

                case 5:

                    System.out.println("Encerrando sistema...");
                    break;

                default:

                    System.out.println("❌ Opção inválida.");

            }

        } while (opcao != 5);

        scanner.close();

    }

}