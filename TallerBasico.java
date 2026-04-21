
import java.util.Scanner;

public class TallerBasico {

    // 1. Factorial
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // 2. Sumatoria hasta n
    public static int sumatoria(int n) {
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma += i;
        }
        return suma;
    }

    // 3. Serie 1 + 1/2 + ... + 1/n
    public static double serie(int n) {
        double suma = 0;
        for (int i = 1; i <= n; i++) {
            suma += 1.0 / i;
        }
        return suma;
    }

    // 4. Invertir número
    public static int invertir(int n) {
        int invertido = 0;
        while (n > 0) {
            int dig = n % 10;
            invertido = invertido * 10 + dig;
            n /= 10;
        }
        return invertido;
    }

    // 5 y 6. Sumar dígitos
    public static int sumaDigitos(int n) {
        int suma = 0;
        while (n > 0) {
            suma += n % 10;
            n /= 10;
        }
        return suma;
    }

    // 7. Potencia
    public static int potencia(int base, int exp) {
        int resultado = 1;
        for (int i = 0; i < exp; i++) {
            resultado *= base;
        }
        return resultado;
    }

    // 8. MCD (Euclides recursivo)
    public static int mcd(int m, int n) {
        if (n == 0) {
            return m;
        } else {
            return mcd(n, m % n);
        }
    }

    // 9. División por restas
    public static int division(int a, int b) {
        int cociente = 0;
        while (a >= b) {
            a -= b;
            cociente++;
        }
        return cociente;
    }

    // 10. Multiplicación por sumas
    public static int multiplicacion(int a, int b) {
        int resultado = 0;
        for (int i = 0; i < b; i++) {
            resultado += a;
        }
        return resultado;
    }

    // 11. Suma de arreglo
    public static int sumaArreglo(int[] arr) {
        int suma = 0;
        for (int num : arr) {
            suma += num;
        }
        return suma;
    }

    // 12. Suma de matriz
    public static int sumaMatriz(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                suma += matriz[i][j];
            }
        }
        return suma;
    }

    // 13. Fibonacci
    public static void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");
        for (int i = 2; i <= n; i++) {
            int sig = a + b;
            System.out.print(sig + " ");
            a = b;
            b = sig;
        }
    }

    // 14. Ackermann
    public static int ackermann(int m, int n) {
        if (m == 0) {
            return n + 1;
        } else if (n == 0) {
            return ackermann(m - 1, 1);
        } else {
            return ackermann(m - 1, ackermann(m, n - 1));
        }
    }

    // MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = sc.nextInt();

        System.out.println("Factorial: " + factorial(n));
        System.out.println("Sumatoria: " + sumatoria(n));
        System.out.println("Serie: " + serie(n));
        System.out.println("Invertido: " + invertir(n));
        System.out.println("Suma de dígitos: " + sumaDigitos(n));

        System.out.print("Base: ");
        int base = sc.nextInt();
        System.out.print("Exponente: ");
        int exp = sc.nextInt();
        System.out.println("Potencia: " + potencia(base, exp));

        System.out.print("Número M: ");
        int m = sc.nextInt();
        System.out.print("Número N: ");
        int nn = sc.nextInt();
        System.out.println("MCD: " + mcd(m, nn));

        System.out.println("División: " + division(m, nn));
        System.out.println("Multiplicación: " + multiplicacion(m, nn));

        // Arreglo
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Suma arreglo: " + sumaArreglo(arr));

        // Matriz
        int[][] matriz = {
            {1, 2},
            {3, 4}
        };
        System.out.println("Suma matriz: " + sumaMatriz(matriz));

        // Fibonacci
        System.out.print("Fibonacci: ");
        fibonacci(n);
        System.out.println();

        // Ackermann (cuidado con números grandes)
        System.out.println("Ackermann(2,2): " + ackermann(2, 2));
    }
}
