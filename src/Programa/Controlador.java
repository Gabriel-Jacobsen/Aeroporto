package Programa;

import java.util.Random;

public class Controlador {
	
	LogAviao log;
	
	private Pista pista1;
	private Pista pista2;
	private int ciclos;
	private String resposta;
	
	private GeradorAviao geradorAviao;
	private Random random;
	
	public Controlador() {
		log = new LogAviao();
		
		this.pista1 = new Pista();
		this.pista2 = new Pista();
		this.ciclos = 0;
		
		this.geradorAviao = new GeradorAviao();
		this.random = new Random();
	}
	
	public int getCiclos() {
		return ciclos;
	}

	public String executarCiclo() {
		resposta = "Ciclo: " + ciclos + "\n";
		
		//adicionar nas filas	
		adicionarAvioesPouso();
		adicionarAvioesDecolagem();
		
		pista1.tick();
		pista2.tick();
		
		//Controlar pouso e decolagem
		resposta = resposta + " Pista 1:";
		controlarPista(pista1);
		resposta = resposta + " Pista 2:";
		controlarPista(pista2);
		
		ciclos +=1;
		return resposta;
	}
	
	private void controlarPista(Pista pista) {
		if (! pista.filaPousoVazia()) {
		
			if (pista.existeEmergencia() > 0) {
				Aviao aviao = pista.PousarEspecifico(pista.existeEmergencia());
				aviao.setOperacao("EMERGENCIA");
				log.adicionarLog(aviao);
				resposta = resposta + " Avião " + aviao.getId() + " Fez uma aterrisagem de emergência\n";
				return;
			}
			
			if (pista.quantidadePouso() > pista.quantidadeDecolagem() - 3) {
				Aviao aviao = pista.Pousar();
				aviao.setOperacao("POUSO");
				log.adicionarLog(aviao);
				resposta = resposta + " Avião " + aviao.getId() + " Pousou\n";
				return;
			}
		} 
		if (! pista.filaDecolagemVazia()) {
			if (pista.quantidadeDecolagem() > 0) {
				Aviao aviao = pista.Decolar();
				aviao.setOperacao("DECOLAGEM");
				log.adicionarLog(aviao);
				resposta = resposta + " Avião " + aviao.getId() + " Decolou\n";
				return;
			}
		}
		resposta = resposta + " Sem operação na pista\n";
	}
	
	
	//metodos de adicionar aviÃµes
	public void adicionarAvioesPouso() {

		int quantidade = random.nextInt(3); // 0 até 2 aviões

		for (int i = 0; i < quantidade; i++) {

			Aviao aviao = geradorAviao.gerarAviaoPouso();

			// adiciona na menor fila
			if (pista1.quantidadePouso() <= pista2.quantidadePouso()) {
				pista1.adicionarPouso(aviao);

				
				resposta = resposta + " Avião " + aviao.getId() + " Entrou na fila de pouso da pista 1\n";
			} else {
				pista2.adicionarPouso(aviao);

				resposta = resposta + " Avião " + aviao.getId() + " Entrou na fila de pouso da pista 2\n";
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

				resposta = resposta + " Avião " + aviao.getId() + " Entrou na fila de decolagem da pista 1\n";
			} else {
				pista2.adicionarDecolagem(aviao);

				resposta = resposta + " Avião " + aviao.getId() + " Entrou na fila de decolagem da pista 2\n";
			}
		}
	}
	
	
	//metodos de estatistica
	public double mediaPouso() {
		return log.mediaPouso();
	}
	
	public double mediaDecolagem() {
		return log.mediaDecolagem();
	}
	
	public int emergencias() {
		return log.emergencias();
	}
	public String mostrarFilas() {
		String resultado;
		resultado = "Pista 1: " + pista1.mostrarListas() + "\n";
		resultado = resultado + "Pista 2: " + pista2.mostrarListas() + "\n";
		return resultado;
	}
}
