package classeMetodos;

public class Guerreiro {
	String nome;
	int vida = 100;
	int forcaAtaque;
	int escudoDefesa;

	public Guerreiro(String nome, int forcaAtaque, int escudoDefesa) {
		this.nome = nome;
		this.forcaAtaque = forcaAtaque;
		this.escudoDefesa = escudoDefesa;

	}

	public void atacar(Guerreiro alvo) {
		if (this.vida <= 0) {
			System.out.println("Guerreiro ja esta abatido!");

		} else {
			int danoReal = this.forcaAtaque - alvo.escudoDefesa;
			if (danoReal <= 0) {
				danoReal = 1;
				
			}
			alvo.vida -= danoReal;
			
			System.out.println(this.nome + " atacou" + alvo.nome + " causando " + danoReal);
			System.out.println("Vida restante de " + alvo.nome + ":" + alvo.vida);

		}

	}

}
