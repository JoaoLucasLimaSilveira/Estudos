package classeMetodos;

public class Personagem {
	String nome;
	int vida = 100;
	int forcaAtaque;

	public Personagem(String nome, int forcaAtaque) {
		this.nome = nome;
		this.forcaAtaque = forcaAtaque;

	}
	public void atacar(Personagem Alvo) {
		if (this.vida <= 0) {
			System.out.println("Personagem esta morto!");
		}else {
			Alvo.vida -= this.forcaAtaque;
			System.out.println("Atacando " + nome + ", perdeu " + forcaAtaque + ".");
		}
		
		

	}
}
