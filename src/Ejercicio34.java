
import java.util.Scanner;

public class Ejercicio34 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduce el primer número: ");
            long num1 = sc.nextLong();

            System.out.print("Introduce el segundo número: ");
            long num2 = sc.nextLong();

            long temp = num1;
            int longitud = 0;
            while (temp > 0) {
                longitud++;
                temp /= 10;
            }

            long divisor = 1;
            int i = 1;
            while (i < longitud) {
                divisor *= 10;
                i++;
            }

            long pares = 0;
            long impares = 0;

            while (divisor > 0) {
                int dig1 = (int) (num1 / divisor);
                int dig2 = (int) (num2 / divisor);

                if (dig1 % 2 == 0) {
                    pares = pares * 10 + dig1;
                } else {
                    impares = impares * 10 + dig1;
                }

                if (dig2 % 2 == 0) {
                    pares = pares * 10 + dig2;
                } else {
                    impares = impares * 10 + dig2;
                }

                num1 %= divisor;
                num2 %= divisor;
                divisor /= 10;
            }

            System.out.println("Número formado por dígitos pares: " + pares);
            System.out.println("Número formado por dígitos impares: " + impares);

            sc.close();
        }
    }
}
