package Programa;

public class Pista {

	private FilaAviao filaPouso;
	private FilaAviao filaDecolagem;

	public Pista() {
		this.filaPouso = new FilaAviao();
		this.filaDecolagem = new FilaAviao();
	}
	
	public void tick() {
		filaPouso.tick();
		filaDecolagem.tick();
	}

	public String mostrarListas() {
		String resultado;
		resultado = "Fila Pouso{ \n"+filaPouso.mostrarFila()+"}\n";
		resultado = resultado + "Fila Decolagem{\n"+filaDecolagem.mostrarFila()+"}\n";	
		return resultado;
	}
	// POUSO

	public boolean adicionarPouso(Aviao aviao) {
		return filaPouso.inserirFila(aviao);
	}

	public Aviao Pousar() {

		if (filaPouso.filaVazia()) {
			return null;
		}

		return filaPouso.removerFila();
	}
	
	public Aviao PousarEspecifico(int id) {
		return filaPouso.removerEspecifico(id);
	}

	public int quantidadePouso() {
		return filaPouso.contarFila();
	}

	public boolean filaPousoVazia() {
		return filaPouso.filaVazia();
	}
	
	public int existeEmergencia() {
		return filaPouso.existeEmergencia();
	}

	// DECOLAGEM

	public boolean adicionarDecolagem(Aviao aviao) {
		return filaDecolagem.inserirFila(aviao);
	}

	public Aviao Decolar() {

		if (filaDecolagem.filaVazia()) {
			return null;
		}

		return filaDecolagem.removerFila();
	}

	public int quantidadeDecolagem() {
		return filaDecolagem.contarFila();
	}

	public boolean filaDecolagemVazia() {
		return filaDecolagem.filaVazia();
	}

	
}