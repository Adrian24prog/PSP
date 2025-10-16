package pruebas;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Scanner;

public class TransformarString {

	public static void main(String[] args) throws IOException {

		//InputStreamReader ipsr = new InputStreamReader(System.in, Charset.forName("UTF-8"));
		//BufferedReader br = new BufferedReader(ipsr);	
		
		Scanner scanner = new Scanner(System.in);
		
		//String line = "";
		String linea;
		
		do {
			//line = br.readLine();
			linea = scanner.nextLine();
			//linea = scanner.nextInt();
			System.out.println(linea.toUpperCase());					
		} while (!linea.isBlank());
		//scanner.close();
	}

}