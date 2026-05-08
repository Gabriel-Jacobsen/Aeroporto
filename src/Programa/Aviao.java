package Programa;



public class Aviao {

	private int id;

	private String marca;

	private int combustivel;

	private int passageiros;

	public Aviao(int id) {
		this.id = id;

	}

	public int getId() {
		return id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getCombustivel() {
		return combustivel;
	}

	public void setCombustivel(int combustivel) {
		this.combustivel = combustivel;
	}

	public int getPassageiros() {
		return passageiros;
	}

	public void setPassageiros(int passageiros) {
		this.passageiros = passageiros;
	}
	
	public void tick() {
		combustivel -= 1;
	}

	@Override

	public String toString() {

		StringBuilder builder = new StringBuilder();

		builder.append("Aviao [marca=");

		builder.append(marca);

		builder.append(", combustivel=");

		builder.append(combustivel);

		builder.append(", passageiros=");

		builder.append(passageiros);

		builder.append("]");

		return builder.toString();

	}

}