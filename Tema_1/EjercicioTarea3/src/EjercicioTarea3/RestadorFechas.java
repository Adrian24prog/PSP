package EjercicioTarea3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class RestadorFechas {

	/**
	 * Método que realiza la diferencia ntre las dos fechas
	 * @param args
	 * @throws IOException
	 */
	 public static void main(String[] args) throws IOException {

		  String fecha;
	        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
	            fecha = br.readLine();
	        }

	        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDate fechaUsuario = LocalDate.parse(fecha, formato);
	        LocalDate fechaActual = LocalDate.now();

	        // Calculamos diferencia absoluta en días
	        long diferencia = Math.abs(ChronoUnit.DAYS.between(fechaActual, fechaUsuario));

	        System.out.println("La diferencia de días entre " + fechaUsuario + " y " + fechaActual + " es: " + diferencia + " dias ");
	    }
}
