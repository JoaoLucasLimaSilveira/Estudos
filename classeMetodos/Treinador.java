package classeMetodos;

public class Treinador {
	String nome;
	int experiencia = 0;

	public void treinar(Pokemon pokenav) {
		pokenav.nivel += 1;

		this.experiencia += 10;

		System.out.println("O treinador " + this.nome + " treinou seu " + pokenav.nome + "!");
		System.out.println("O " + pokenav.nome + " subiu para o nível " + pokenav.nivel + "!");
		System.out.println("Sua experiência atual como treinador: " + this.experiencia);

	}

	public Treinador(String nome, int experiencia) {
		this.nome = nome;
		this.experiencia = experiencia;

	}
}
