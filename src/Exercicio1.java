import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tentativas = 0;
        int senha = 0;
        while (tentativas < 3 && senha != 4321) {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
            tentativas++;
        }
        if (senha == 4321) {
            System.out.println("acesso liberado");
        } else {
            System.out.println("conta bloqueada");
        }
    }
}