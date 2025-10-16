package tarea2;

import java.io.IOException;
import java.util.Scanner;

public class Colaborar {

	 public static void main(String[] args) {
		 Scanner teclado = new Scanner(System.in);
		 String clase = "tarea2.Lenguaje";
		 System.out.println("Dime el nombre del fichero (terminado en .txt)");
		 String ficheroSalida = teclado.nextLine();
		 System.out.println("Dime la longitud de la palabra");
		 int longitud = teclado.nextInt();
		 
		 try {
			 
		 
		 
		 for(int i = 1; i<=10; i++) {
			 int cantidad = i*10;
			 
			 ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", clase, String.valueOf(cantidad), ficheroSalida, String.valueOf(longitud));
			 pb.redirectErrorStream(true);
			 Process proceso = pb.start();
			 proceso.waitFor();
		 }
		 }catch(IOException | InterruptedException e) {
			System.out.println(e.getMessage());
		 }
		 
		 System.out.println("Fichero generado con 550 palabras en " + ficheroSalida);
	 }
}
