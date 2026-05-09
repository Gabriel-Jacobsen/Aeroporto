package Programa;

public class FilaAviao {

	private NodeAviao inicio;

	public boolean filaVazia() {
		return (inicio == null);
	}
	
	public void tick() {
		NodeAviao atual = inicio;

		while (atual != null) {
			atual.getAviao().tick();;
			atual = atual.getProx();
		}
	
	}

	public String mostrarFila() {
		if (filaVazia()) {
			return " Fila vazia \n";
		}
		
		NodeAviao atual = inicio;
		String resultado = "";
		
		while (atual != null) {
			resultado = resultado + " " + atual.getAviao().toString() +"\n";

			atual = atual.getProx();
		}
		return resultado;
	}
	
	public boolean inserirFila(Aviao aviao) {

		if (filaVazia()) {
			inicio = new NodeAviao(aviao);
			return true;
		}

		NodeAviao atual = inicio;

		while (atual.getProx() != null) {
			atual = atual.getProx();
		}

		atual.setProx(new NodeAviao(aviao));
		return true;
	}

	public Aviao removerFila() {

		NodeAviao retorno = inicio;
		inicio = inicio.getProx();

		return retorno.getAviao();
	}

	public Aviao removerEspecifico(int id) {
		if (inicio == null) {
			return null;
		}
		
		// se o primeiro é o procurado
		if (inicio.getAviao().getId() == id) {

			Aviao retorno = inicio.getAviao();

			inicio = inicio.getProx();

			return retorno;
		}

		NodeAviao anterior = inicio;
		NodeAviao atual = inicio.getProx();

		while (atual != null) {

			if (atual.getAviao().getId() == id) {

				Aviao retorno = atual.getAviao();

				// remove da ligação
				anterior.setProx(atual.getProx());

				return retorno;
			}

			anterior = atual;
			atual = atual.getProx();
		}

		return null;
	}

	public int contarFila() {

		int contador = 0;

		NodeAviao atual = inicio;

		while (atual != null) {
			atual = atual.getProx();
			contador += 1;
		}

		return contador;
	}
	
	public int/*ID*/ existeEmergencia() {

		NodeAviao atual = inicio;

		while (atual != null) {

			if (atual.getAviao().getCombustivel() <= 2) {
				return atual.getAviao().getId();
			}

			atual = atual.getProx();
		}

		return -1;
	}

}