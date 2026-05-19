import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        int somaPares = 0, somaImpares = 0, qtdPares = 0, qtdImpares = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int num = sc.nextInt();

            soma += num;
            if (num > max) max = num;
            if (num < min) min = num;

            if (num % 2 == 0) {
                somaPares += num;
                qtdPares++;
            } else {
                somaImpares += num;
                qtdImpares++;
            }
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Soma total: " + soma);
        System.out.println("Média: " + (soma / 10.0));
        System.out.println("Maior número: " + max);
        System.out.println("Menor número: " + min);
        System.out.println("Soma dos pares: " + somaPares);
        System.out.println("Soma dos ímpares: " + somaImpares);
        System.out.println("Quantidade de pares: " + qtdPares);
        System.out.println("Quantidade de ímpares: " + qtdImpares);
    }
}