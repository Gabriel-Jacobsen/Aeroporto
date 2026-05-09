package Programa;

public class LogAviao {

	private NodeAviao inicio;

	public boolean listaVazia() {
		return (inicio == null);
	}

	// Adiciona no final da lista
	public boolean adicionarLog(Aviao aviao) {

		NodeAviao novo = new NodeAviao(aviao);

		if (listaVazia()) {
			inicio = novo;
			return true;
		}

		NodeAviao atual = inicio;

		while (atual.getProx() != null) {
			atual = atual.getProx();
		}

		atual.setProx(novo);
		return true;
	}


	// Conta quantos aviões existem na lista
	public int tamanhoLista() {

		int contador = 0;

		NodeAviao atual = inicio;

		while (atual != null) {
			contador++;
			atual = atual.getProx();
		}

		return contador;
	}
	
	public int emergencias() {
		if (listaVazia()) {
			return 0;
		}
		NodeAviao atual = inicio;
		int contador = 0;

		while (atual != null) {
			if (atual.getAviao().getOperacao().equals("EMERGENCIA")) {
				contador += 1;
			}
			atual = atual.getProx();
		}
		return contador;
	}
	
	public double mediaPouso() {
		if (listaVazia()) {
			return 0;
		}		
		
		NodeAviao atual = inicio;
		double contador = 0;
		double somador = 0;

		while (atual != null) {
			if (atual.getAviao().getOperacao().equals("POUSO")) {
				somador += atual.getAviao().getTempoEspera();
				contador += 1;
			}
			atual = atual.getProx();
		}
		return somador/contador;
	}
	
	public double mediaDecolagem() {
		if (listaVazia()) {
			return 0;
		}		
		
		NodeAviao atual = inicio;
		double contador = 0;
		double somador = 0;

		while (atual != null) {
			if (atual.getAviao().getOperacao().equals("DECOLAGEM")) {
				somador += atual.getAviao().getTempoEspera();
				contador += 1;
			}
			atual = atual.getProx();
		}
		return somador/contador;
	}

	// Mostra os IDs dos aviões
	public void mostrarLista() {

		if (listaVazia()) {
			System.out.println("Lista vazia.");
			return;
		}

		NodeAviao atual = inicio;

		while (atual != null) {

			System.out.print(
				"[ID: " + atual.getAviao().getId() + "] "
			);

			atual = atual.getProx();
		}

		System.out.println();
	}
}