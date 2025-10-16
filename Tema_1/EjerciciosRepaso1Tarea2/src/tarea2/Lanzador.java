package tarea2;


import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class Lanzador {

	public static void main(String[] args) {
		
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Dime una cadena");
		String frase = teclado.nextLine();
		
		String clase = "tarea2.ComprobadorCadena";
		
		try {
			ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", clase);
			pb.redirectErrorStream(true);
			
			Process proceso = pb.start();
			
			
			try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream()))) {
				bw.write(frase);
				bw.newLine();
				bw.flush();	
			}

			
			int codigo = proceso.waitFor();
			System.out.println(codigo);
			
		} catch (IOException | InterruptedException e) {
            System.out.println("Error al ejecutar la parte A: " + e.getMessage());
        }
		
	}
}
