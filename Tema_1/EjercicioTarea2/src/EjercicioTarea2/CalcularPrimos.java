package EjercicioTarea2;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CalcularPrimos {

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            // Leo N y M enviados por el proceso padre
            int N = Integer.parseInt(br.readLine());
            int M = Integer.parseInt(br.readLine());

            

            boolean noPrimos = true;
            // Calculo los números primos en el rango [N, M]
            for (int i = N; i <= M; i++) {
                if (esPrimo(i)) {
                    System.out.println(i);
                    noPrimos = false;
                }
            }

            if (noPrimos) {
                System.out.println("Ten primos pa' esto");
            }

        } catch (NumberFormatException e) {
            System.err.println("Error al introducir N y M: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Función que determina si un número es primo
    private static boolean esPrimo(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}