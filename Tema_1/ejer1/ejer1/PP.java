package ejer1;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

public class PP {
	private final static String ENTER = "\n";
	
	public static void main(String[] args) throws IOException {
		if (args.length <= 0) {
			System.out.println("No has introducido argumentos necesarios.");
		} else {
			int multiplos=0;
			ArrayList<Integer> elems = new ArrayList<Integer>();
			ProcessBuilder pb = null;
			Process p = null;
			String claseHija="ejer1.PH";
			File path = new File(".\\bin\\");
			
			for (int i=0; i<args.length;i++) {
				elems.add(Integer.parseInt(args[i]));
			}
			
			for (int e : elems) {
				pb = new ProcessBuilder("java",claseHija).directory(path).redirectErrorStream(true);
				p = pb.start();
				
				//ENVIAR DATOS PROCESO HIJO
				OutputStream os = p.getOutputStream();
				os.write((e + ENTER).getBytes());
				os.flush();

				//RECOGER DATOS proceso hijo
    	        InputStream is = p.getInputStream();
    	        InputStreamReader isr = new InputStreamReader(is, Charset.forName("UTF-8"));
    	        BufferedReader brp = new BufferedReader(isr);
    	        
    	        String salida;
    	        try {
    				while((salida = brp.readLine()) != null ) {
    					System.out.println(salida);
    					if (salida.equals("Si")) multiplos++;
    						
    				}
    			} catch (IOException ex) {
    				System.out.println("Error al leer la salida del proceso hijo");
    			}
			}
			System.out.println(EsPar(multiplos));	
		}
	}
	
	public static String EsPar (int n) {
		return ((n%2 == 0) ? "PARiendo cincos" : "sIMPARticos cincos"); 
	}
}
