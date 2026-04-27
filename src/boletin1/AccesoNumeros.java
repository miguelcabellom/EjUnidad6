package boletin1;

import java.io.*;

public class AccesoNumeros {

	public static void main(String[] args) {
		try {
			FileReader texto = new FileReader("C:\\Users\\miguel.cabello\\eclipse-workspace\\Unidad6\\src\\boletin1\\NumerosReales.txt");
			System.out.println(texto.read()); 
			
			texto.close();
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
