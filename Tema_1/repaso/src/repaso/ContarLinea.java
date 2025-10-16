package repaso;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ContarLinea {
	public static void main(String[] args) {
		String archivoEntrada = "entrada.txt";
		String archivoSalida = "salida.txt";
		int cont = 0;
		
		try(BufferedReader br = new BufferedReader(new FileReader(archivoEntrada))) {
			while(br.readLine() != null) {
				cont++;
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(archivoSalida))) {
			bw.write("El archivo tiene " + cont + " lineas");
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
}
