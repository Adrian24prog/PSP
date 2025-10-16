package tarea1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

public class OrdenarNumeros {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue;
                try {
                    int num = Integer.parseInt(linea.trim());
                    numeros.add(num);
                } catch (NumberFormatException e) {
                    // Ignorar entradas no numéricas
                }
            }
        } catch (Exception e) {
            System.out.println("Error leyendo números: " + e.getMessage());
        }

        Collections.sort(numeros);
        System.out.println("Números ordenados:");
        for (int n : numeros) {
            System.out.println(n);
        }
    }
}