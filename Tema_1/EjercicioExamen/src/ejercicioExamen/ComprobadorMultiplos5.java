package ejercicioExamen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ComprobadorMultiplos5 {

	public static void main(String[]args) throws NumberFormatException, IOException {
		
		
		
		try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
			int numRecibido = Integer.parseInt(br.readLine());
			
			if (numRecibido % 5 == 0) {
				System.out.println("SI");
			} else {
				System.out.println("NO");

			}
		}
	
		
		
		
		
        
	}
}
