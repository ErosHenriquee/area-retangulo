import java.util.Scanner;

public class Retangulo {
    public static void main(String [] args) {
        Scanner scanner = new Scanner (System.in); 

        System.out.println("Digite o valor da base: ");
        double base = scanner.nextDouble();
        System.out.println("Digite o valor da altura: ");
        double altura = scanner.nextDouble();

        double area = base * altura;

        System.out.println("Fórmula: base x altura" );
        System.out.println("Área do retângulo: " + area);

        scanner.close();
    }
}
