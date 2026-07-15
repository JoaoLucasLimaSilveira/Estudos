package classeMetodos;

public class Elevador {
	int andarAtual = 0;
	int totalAndares;
	int capacidadeMaxima = 5;
	int pessoasPresentes = 0;

	// Construtor coloca variaveis e os paramentros dentro dos parenteses.
	public Elevador(int totalAndares, int capacidadeMaxima) {
		this.totalAndares = totalAndares;
		this.capacidadeMaxima = capacidadeMaxima;

	}

	// Método
	public void entrar(int quantidade) {
		if ((this.pessoasPresentes + quantidade) > this.capacidadeMaxima) {
			System.out.println("Elevador Lotado!");
		} else {
			quantidade += this.pessoasPresentes;
			System.out.println("Esta entrando " + quantidade + " pessoas no elevador.");

		}

	}

	public void subir() {
		if (andarAtual == totalAndares) {
			System.out.println("Voce ja esta no topo do andar");
		} else {
			andarAtual++;
			System.out.println("Você esta subindo para o " + andarAtual + "º andar!");

		}

	}

	public void descer() {
		if (andarAtual == 0) {
			System.out.println("Voce ja esta no terreo do andar.");
		} else {
			andarAtual --;
			System.out.println("Voce esta descendo para o " + andarAtual + "º andar.");

		}
	}
}
