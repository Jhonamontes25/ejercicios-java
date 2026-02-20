import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese primer número: ");
        double a = sc.nextDouble();

        System.out.print("Ingrese segundo número: ");
        double b = sc.nextDouble();

        System.out.println("Seleccione operación: +  -  *  /");
        char op = sc.next().charAt(0);

        double resultado;

        switch (op) {
            case '+':
                resultado = a + b;
                break;
            case '-':
                resultado = a - b;
                break;
            case '*':
                resultado = a * b;
                break;
            case '/':
                if (b != 0) {
                    resultado = a / b;
                } else {
                    System.out.println("Error: división por cero");
                    return;
                }
                break;
            default:
                System.out.println("Operación inválida");
                return;
        }

        System.out.println("Resultado: " + resultado);
    }
}