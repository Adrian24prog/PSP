package tarea2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ComprobadorCadena {

    public static void main(String[] args) throws IOException {

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String frase = br.readLine();

            if (frase.isBlank() || frase.length() == 0) {
                System.exit(1);
            }

            String fraseSinEspacios = frase.replace(" ", "").toLowerCase().trim();
            String fraseReversa = new StringBuilder(fraseSinEspacios).reverse().toString();

            if (fraseSinEspacios.equals(fraseReversa)) {
                System.exit(2);
            } else {
                System.exit(3);
            }
        }
    }
}