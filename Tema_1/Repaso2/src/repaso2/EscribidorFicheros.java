package repaso2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class EscribidorFicheros {

	public static void main(String[] args) throws IOException {
		if (args.length == 0) {
            System.out.println("No se recibió número para escribir.");

		}
		
		String numero = args[0];
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter("resultado.txt"))) {
			bw.write("Número guardado: " + numero);
		}
	}
}
