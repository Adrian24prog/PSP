package ejercicioExamen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ImprimidorSiNo {
	public static void main(String[]args) throws IOException {
		
		try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
			String resultado = br.readLine();
			
			if (resultado.equals("SI")) {
				System.out.println("Es multiplo de 5");
			} else {
				System.out.println("No es multiplo de 5");

			}
		}
	}
}
