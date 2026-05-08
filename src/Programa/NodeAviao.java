package Programa;



public class NodeAviao {



	private Aviao aviao;

	private NodeAviao prox;

	

	public NodeAviao(Aviao aviao) {

		this.aviao = aviao;

	}



	public Aviao getAviao() {

		return aviao;

	}



	public void setAviao(Aviao aviao) {

		this.aviao = aviao;

	}



	public NodeAviao getProx() {

		return prox;

	}



	public void setProx(NodeAviao prox) {

		this.prox = prox;

	}

	

	

}