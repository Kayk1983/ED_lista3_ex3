package view;

import java.util.Scanner;
import controller.Inverter;

public class Main {

	public static void main(String[] args) {
		
     Scanner sc = new Scanner(System.in);
     System.out.println(" digie um texto");
     String texto = sc.nextLine();
     
     Inverter controller = new Inverter();
     
     String Resultado = controller.inverterString(texto);
     
     System.out.println("String invertida: " + Resultado);
     
     sc.close();
	}

}
