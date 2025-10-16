package EjercicioContarVocales;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class ContadorVocales {
    public static void main(String[] args) {
        // Validar argumentos
        if (args.length < 2) {
            System.err.println("Uso: java ContadorVocales <archivoEntrada> <archivoSalida>");
            System.exit(1);
        }

        String archivoEntrada = args[0];
        String archivoSalida = args[1];
        String vocal = "";
        int cont = 0;

        // Leer la vocal enviada por el proceso padre
        try (BufferedReader brPadre = new BufferedReader(new InputStreamReader(System.in))) {
            vocal = brPadre.readLine();
        } catch (IOException e) {
            System.err.println("Error al leer la vocal del proceso padre.");
            return;
        }

        // Con FileReader se podría hacer pero no funciona con tildes, ñ.
        // try(BufferedReader br = new BufferedReader(new FileReader(archivoEntrada))) {
        // Con InputStreamReader y FileInputStream se puede especificar la codificación 8(UTF-8) para que lea todos los caracteres.
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivoEntrada), "UTF-8"))) {
            String linea;
            // Leer línea a línea, pasar el contenido a un array de char y comparar la vocal con cada carácter del array
            // Si coinciden, incrementar el contador
            while ((linea = br.readLine()) != null) {
                for (char c : linea.toCharArray()) {
                    if (Character.toLowerCase(c) == Character.toLowerCase(vocal.charAt(0))) {
                        cont++;
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Mostrar resultado por consola
        System.out.println("Resultado en el archivo " + archivoSalida);

        // Guardar el resultado en el archivo de salida
        try (FileWriter fw = new FileWriter(archivoSalida)) {
            fw.write("La vocal '" + vocal + "' aparece " + cont + " veces.\n");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo de salida.");
        }
    }
}