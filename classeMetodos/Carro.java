package classeMetodos;

public class Carro {
	String modelo;
	int velocidadeAtual = 0;
	boolean ligado = false;

	public Carro(String modelo) {
		this.modelo = modelo;
	}

	public void ligado() {
		this.ligado = true;

	}

	public void desligar() {
		if (this.velocidadeAtual == 0) {
			this.ligado = false;
			System.out.println("Carro desligado com sucesso! ");
		} else {
			System.out.println("Não da para desligar o carro em andamento!");

		}
	}

	public void acelerar(int quantidade) {
		if (this.ligado) {
			this.velocidadeAtual += quantidade;
			System.out.println("Acelerando... Velocidade atual: " + this.velocidadeAtual);
		} else {
			System.out.println("Carro esta desligado!");

		}

	}
}
