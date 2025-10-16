package repaso2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Random;
import java.util.Scanner;

public class CombrobadorNumAleatorio {

	public static void main(String[]args) {
		
	
	Scanner teclado = new Scanner(System.in);
	
	String clase1 = "repaso2.LanzadorNumAleatorio";
	String clase2 = "repaso2.EscribidorFicheros";
	File path = new File(".");
	
	Random random = new Random();
	int num = random.nextInt(50) +1;
	
	try {
		ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", clase1).directory(path);
		
		pb.redirectErrorStream(true);
		
		Process proceso = pb.start();
		
		try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream()))) {
			bw.write(num + "\n");	//Convierte el número a texto al concatenarlo con un salto de línea que es un String		
			bw.flush();
		}
		
		String resultado;
		try (BufferedReader br = new BufferedReader( new InputStreamReader(proceso.getInputStream()))) {
			resultado = br.readLine();
		}
		
		proceso.waitFor();
		
		if("true".equalsIgnoreCase(resultado)) {
			ProcessBuilder pb2 = new ProcessBuilder("java", "-cp", "bin", clase2, String.valueOf(num)).directory(path);
			pb2.redirectErrorStream(true);
			Process proceso2 = pb2.start();
		
		
		} else {

			System.out.println("El número es " + num + ", al ser menor que 25 no puede imprimirse en el fichero.");
		}
	} catch (IOException ioe) {
		System.out.println(ioe.getMessage());
	} catch (InterruptedException ie) {
		System.out.println(ie.getMessage());
	} catch (Exception e) {
		System.out.println(e.getMessage());

	}
	}
}
