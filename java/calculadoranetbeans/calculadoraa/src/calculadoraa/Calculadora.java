/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoraa;
public class Calculadora {

    // Operaciones básicas
    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        return a / b;
    }

    // Operaciones avanzadas
    public static double potencia(double base, int exponente) {
        return Math.pow(base, exponente);
    }

    public static double raizCuadrada(double radicando) {
        if (radicando < 0) {
            throw new IllegalArgumentException("No se puede calcular la raíz cuadrada de un número negativo");
        }
        return Math.sqrt(radicando);
    }

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
}
