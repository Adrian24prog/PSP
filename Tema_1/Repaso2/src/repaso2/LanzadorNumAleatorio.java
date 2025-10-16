package repaso2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LanzadorNumAleatorio {

	public static void main(String[]args) throws IOException {
	int num;
	
	try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
		
		num = Integer.parseInt(br.readLine());
		
		if (num>=25) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
		
	}
	
	
	
	
	}
}
