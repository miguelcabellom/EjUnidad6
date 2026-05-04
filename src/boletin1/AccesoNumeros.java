package boletin1;

import java.io.*;
import java.util.Scanner;

public class AccesoNumeros {
	
	public static Scanner sc;

	public static void main(String[] args) {
		int suma = 0;
		int contador = 0;
		
		try {
			sc = new Scanner(new FileReader("C:\\Users\\miguel.cabello\\eclipse-workspace\\Unidad6\\src\\boletin1\\NumerosReales.txt"));

			while (sc.hasNext()) {
				suma += sc.nextInt();
				contador++;
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		double media = (double) suma/contador;
		System.out.println("Suma: "+suma+", Media: "+media);
		
		sc.close();
	}
}
