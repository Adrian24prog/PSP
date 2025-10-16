package EjercicioTarea3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Clase que actua como proceso padre.
 * 
 * Esta clase solicita al usuario una fecha, valida su formato y lanza un
 * proceso hijo para calcular la diferencia de días con la fecha actual.
 * 
 * El resultado siempre será un número positivo.
 * 
 * @author Adrián Dondarza Martín
 */
public class LanzadorTarea3 {

	/**
	 * Ejecuta la lógica del programa.
	 * 
	 * Pide y valida una fecha al usuario. Inicia el proceso hijo que calculará la
	 * diferencia de días. Envía la fecha al hijo y muestra el resultado.
	 */
	public void lanzadorTarea3() {

		File path = new File(".");
		String clase = "EjercicioTarea3.RestadorFechas";

		Scanner teclado = new Scanner(System.in);
		// Formato de fecha
				DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				LocalDate fecha = null;
				boolean fechaValida = false;

				// Valido fecha
				do {
					System.out.println("Introduce una fecha en formato; dd/MM/yyyy. La fecha debe ser mayor que la actual");
					String fechaUsuario = teclado.nextLine();

					try {
						fecha = LocalDate.parse(fechaUsuario, formato);
						LocalDate fechaActual = LocalDate.now();

						if (fechaActual.isAfter(fecha)) {
						System.out.println("Debes introducir una fecha posterior");
							fechaValida = false;
						} else {
							fechaValida = true;
						}

					} catch (DateTimeParseException e) {
						System.out.println(e.getMessage());
					}
				} while (!fechaValida);
				
		teclado.close();

		try {
			ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", clase).directory(path);
			pb.redirectErrorStream(true);
			Process proceso = pb.start();

			try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream()))) {

				bw.write(fecha.format(formato));
				bw.flush();

			}

			String linea;

			try (BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {

				while ((linea = br.readLine()) != null) {
					System.out.println(linea);
				}
			}

			int codigoSalida = proceso.waitFor();

			System.out.println("El hijo termino su ejecución con numero de salida: " + codigoSalida);

		} catch (IOException e) {
			System.err.println("Error de E/S: " + e.getMessage());
		} catch (InterruptedException e) {
			System.err.println("El proceso padre fue interrumpido mientras esperaba al hijo.");
		}

	}

	/**
	 * Inicia la ejecución del programa
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		LanzadorTarea3 l = new LanzadorTarea3();
		l.lanzadorTarea3();
	}

}
