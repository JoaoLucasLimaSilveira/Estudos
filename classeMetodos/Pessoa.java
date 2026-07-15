package classeMetodos;

public class Pessoa {
	String nome;
	double pesoPessoa = 80.00;

	Pessoa(String nome, double pesoPessoa) {
		this.nome = nome;
		this.pesoPessoa = pesoPessoa;
	}

	void comer(Comida comida) {
		if (comida != null) {
			this.pesoPessoa += comida.peso;
		}
	}
	String apresentar() {
		return "Olá eu sou o " + nome + " e tenho "+ pesoPessoa + "Kgs";
	}
}
