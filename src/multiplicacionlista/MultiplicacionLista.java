


package multiplicacionlista; // Debe coincidir con tu carpeta

import java.util.Scanner;

public class MultiplicacionLista {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // Definimos el tamaño de las listas
        int tamano = 5;
        int[] lista1 = new int[tamano];
        int[] lista2 = new int[tamano];
        int[] lista3 = new int[tamano];

        // 1. Llenado de la Lista 1
        System.out.println("--- Ingreso de Datos: Lista 1 ---");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingrese valor para posición [" + i + "]: ");
            lista1[i] = teclado.nextInt();
        }

        // 2. Llenado de la Lista 2
        System.out.println("\n--- Ingreso de Datos: Lista 2 ---");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Ingrese valor para posición [" + i + "]: ");
            lista2[i] = teclado.nextInt();
        }

        // 3. Multiplicación en Diagonal (Cruce)
        // Posición 0 de L1 con posición 4 de L2...
        for (int i = 0; i < tamano; i++) {
            lista3[i] = lista1[i] * lista2[(tamano - 1) - i];
        }

        // 4. Mostrar Resultados con validación de múltiplo de 2 y Primo
        System.out.println("\n==========================================");
        System.out.println("RESULTADOS DE LA LISTA 3 (Multiplicación)");
        System.out.println("==========================================");
        
        for (int i = 0; i < tamano; i++) {
            int valor = lista3[i];
            
            // Verificamos si es múltiplo de 2
            String esMultiplo2 = (valor % 2 == 0) ? "SÍ es múltiplo de 2" : "NO es múltiplo de 2";
            
            // Verificamos si es primo
            String esPrimo = verificarPrimo(valor) ? "SÍ es primo" : "NO es primo";
            
            System.out.println("Posición " + i + ": " + valor);
            System.out.println("   -> " + esMultiplo2);
            System.out.println("   -> " + esPrimo);
            System.out.println("------------------------------------------");
        }
    }

    // Método para calcular si un número es primo
    public static boolean verificarPrimo(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}