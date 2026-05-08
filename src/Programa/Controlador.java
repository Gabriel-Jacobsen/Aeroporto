package Programa;

import java.util.Random;

public class Controlador {
	
	private Pista pista1;
	private Pista pista2;
	private int ciclos;
	
	private GeradorAviao geradorAviao;
	private Random random;
	
	public Controlador() {
		this.pista1 = new Pista();
		this.pista2 = new Pista();
		this.ciclos = 0;
		
		this.geradorAviao = new GeradorAviao();
		this.random = new Random();
	}

	public String executarCiclo() {
		//adicionar nas filas	
		adicionarAvioesPouso();
		adicionarAvioesDecolagem();
		
		//Controlar pouso e decolagem
		controlarPista(pista1);
		controlarPista(pista2);
		
		pista1.tick();
		pista2.tick();
		return "";
	}
	
	private void controlarPista(Pista pista) {
		
		if (pista.existeEmergencia() > 0) {
			Aviao aviao = pista.PousarEspecifico(pista.existeEmergencia());
			return;
		}
		
		// PRIORIDADE PARA POUSO
		if (pista.quantidadePouso() < pista.quantidadeDecolagem() + pista.quantidadeDecolagem() / 2) {

			Aviao aviao = pista.Pousar();
			return;
		}

		// SE NÃO HÁ POUSO, FAZ DECOLAGEM
		if (pista.quantidadeDecolagem() > 0) {

			Aviao aviao = pista.Decolar();
			return;
		}
	}
	
	
	//metodos de adicionar aviões
	public void adicionarAvioesPouso() {

		int quantidade = random.nextInt(3); // 0 até 2 aviões

		for (int i = 0; i < quantidade; i++) {

			Aviao aviao = geradorAviao.gerarAviaoPouso();

			// adiciona na menor fila
			if (pista1.quantidadePouso() <= pista2.quantidadePouso()) {
				pista1.adicionarPouso(aviao);

				System.out.println("Avião " + aviao.getId()
						+ " entrou na fila de pouso da pista 1");
			} else {
				pista2.adicionarPouso(aviao);

				System.out.println("Avião " + aviao.getId()
						+ " entrou na fila de pouso da pista 2");
			}
		}
	}
	
	public void adicionarAvioesDecolagem() {

		int quantidade = random.nextInt(3); // 0 até 2 aviões

		for (int i = 0; i < quantidade; i++) {

			Aviao aviao = geradorAviao.gerarAviaoDecolagem();

			// adiciona na menor fila
			if (pista1.quantidadeDecolagem() <= pista2.quantidadeDecolagem()) {
				pista1.adicionarDecolagem(aviao);

				System.out.println("Avião " + aviao.getId()
						+ " entrou na fila de Decolagem da pista 1");
			} else {
				pista2.adicionarDecolagem(aviao);

				System.out.println("Avião " + aviao.getId()
						+ " entrou na fila de Decolagem da pista 2");
			}
		}
	}
	
}
