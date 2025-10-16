package ejer1;

import java.util.Scanner;

public class PH {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String cadena = "";
		Scanner sc = new Scanner(System.in);
		cadena = sc.nextLine();
		int num = Integer.parseInt(cadena);
		
		if (num%5 == 0) {
			System.out.println("Si");
		} else System.out.println("No");
		
		sc.close();
	}

}
