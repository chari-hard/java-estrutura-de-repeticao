import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;
        double produto = -1;

        while (produto != 0) {
            System.out.print("Digite o valor do produto (ou 0 para finalizar): ");
            produto = sc.nextDouble();
            total += produto;

            System.out.println("Valor total da compra: R$ " + total);
        }
    }
}