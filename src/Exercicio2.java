import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 4; i++) {
            System.out.println("\n--- Aluno " + i + " ---");
            System.out.print("Nota 1: "); double n1 = sc.nextDouble();
            System.out.print("Nota 2: "); double n2 = sc.nextDouble();
            System.out.print("Nota 3: "); double n3 = sc.nextDouble();
            System.out.print("Nota 4: "); double n4 = sc.nextDouble();

            double mf = (n1 + n2 + n3 + n4) / 4;
            System.out.println("Média final: " + mf);

            if (mf >= 7) {
                System.out.println("Situação: Aprovado");
            } else if (mf >= 5) {
                System.out.println("Situação: Recuperação");
            } else {
                System.out.println("Situação: Reprovado");
            }
        }
    }
}