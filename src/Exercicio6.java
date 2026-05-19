import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int joao = 0, maria = 0, nulo = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Voto " + i + " (1=João, 2=Maria, outro=Nulo): ");
            int voto = sc.nextInt();

            switch (voto) {
                case 1 -> joao++;
                case 2 -> maria++;
                default -> nulo++;
            }
        }

        System.out.println("\n--- Resultado ---");
        if (joao > maria) {
            System.out.println("Quem venceu: João");
        } else if (maria > joao) {
            System.out.println("Quem venceu: Maria");
        } else {
            System.out.println("Resultado: Empate");
        }
    }
}