import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 500.00;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1 Saque | 2 Depósito | 3 Saldo | 0 Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Valor do saque: ");
                    double saque = sc.nextDouble();
                    if (saque > 0 && saque <= saldo) {
                        saldo -= saque;
                    } else {
                        System.out.println("Valor inválido ou saldo insuficiente.");
                    }
                    break;
                case 2:
                    System.out.print("Valor do depósito: ");
                    double deposito = sc.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                    } else {
                        System.out.println("Valor inválido.");
                    }
                    break;
                case 3:
                    System.out.println("Saldo atual: R$ " + saldo);
                    break;
            }
        }
    }
}