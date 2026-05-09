package Programa;

import java.util.Scanner;

public class Main {

	Controlador controlador;
	
	public static void main(String [] args) {
		Scanner scan = new Scanner(System.in);
		String comando;
		Controlador controlador = new Controlador();
		
		System.out.println("COMANDOS: \n fim - ENCERRAR \n \"\" - NOVO CICLO \n mediaP - MEDIA POUSO \n mediaD - MEDIA DECOLAGEM \n"+
		                      " emergencias - NUMERO DE EMERGENCIAS \n mostrar - MOSTRAR FILAS ");
		
		while (!(comando = scan.nextLine()).equals("fim")){
			if (comando.equals("mediaP")){
				System.out.println(controlador.mediaPouso());
			}
			else if (comando.equals("mediaD")){
				System.out.println(controlador.mediaDecolagem());
			}
			else if (comando.equals("emergencias")){
				System.out.println(controlador.emergencias());
			}else if (comando.equals("mostrar")){
				System.out.println(controlador.mostrarFilas());
			}else {
				System.out.println(controlador.executarCiclo());
			}
		}
	}
}
