import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.print("Digite um número inteiro positivo: ");
        if (scanner.hasNextInt()) {
            n = scanner.nextInt();

            if (n <= 0) {
                System.out.println("Você precisa digitar um número inteiro positivo.");
                return; 
            }
        } else {
            System.out.println("Você precisa digitar um número inteiro positivo.");
            return; 
        }

        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }
        System.out.println("Criado por [caua]");
    }
}