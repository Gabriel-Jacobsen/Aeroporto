package Programa;

import java.util.Random;

public class GeradorAviao {

	private static int idPouso;
	private static int idDecolagem;
	
	private Random random;
	
	public GeradorAviao() {
		idPouso = 0;
		idDecolagem = 1;
		this.random = new Random();
	}
	
	public Aviao gerarAviaoPouso() {
		Aviao aviao = new Aviao(idPouso);
		
		aviao.setMarca(marcaAleatoria());
		aviao.setCombustivel(random.nextInt(15)+5);
		aviao.setPassageiros(random.nextInt(250));
		
		idPouso +=2;
		
		return aviao;
	}
	
	public Aviao gerarAviaoDecolagem() {
		Aviao aviao = new Aviao(idDecolagem);
		
		aviao.setMarca(marcaAleatoria());
		aviao.setCombustivel(random.nextInt(15)+5);
		aviao.setPassageiros(random.nextInt(250));
		
		idDecolagem +=2;
		
		return aviao;
	}
	
	private String marcaAleatoria() {
		String[] marcas = {"Airbus", "Boeing ", "Embraer", "Bombardier", "Latam"};
		
		int num = random.nextInt(marcas.length);
		
		return marcas[num];
	}
	
}
