package tarea2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Lenguaje {

	 public static void main(String[] args) {
		 if (args.length != 3) {
			 System.exit(1);
		 }
		 
		 int cantidad = Integer.parseInt(args[0]);
		 String fichero = args[1];
		 int longitud = Integer.parseInt(args[2]);
		 
		 Random random = new Random();
		 
		 try(BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))) {
			 for ( int i = 0; i <cantidad; i++) {
				 StringBuilder palabra = new StringBuilder();
				 
				 for(int j = 0; j < longitud; j++) {
					 char letra = (char) ('a' + random.nextInt(26));
					 palabra.append(letra);
				 }
				 bw.write(palabra.toString());
				 bw.newLine();
			 }
		 } catch (IOException ioe) {
			 System.out.println("Error escribiendo en el fichero: " + ioe.getMessage());

		 }
		
	 }
}
