package classeMetodos;

public class Livro {

	String titulo;
	String autor;
	int paginas;
	boolean disponivel = true;

	public Livro(String titulo, String autor, int paginas) {

		this.titulo = titulo;
		this.autor = autor;
		this.paginas = paginas;

	}

	public void emprestar() {
		if (this.disponivel == true) {
			System.out.println("Livro disponivel para emprestar");
			this.disponivel = false;
		} else {
			System.out.println("Livro ja esta emprestado");

		}

	}

	public void devolver() {
		if (this.disponivel == false) {
			System.out.println("Devolvendo o livro!");
			this.disponivel = true;

		} else {
			System.out.println("Livro ja esta devolvido!");

		}

	}

	public void exibirDetalhes() {

		System.out
				.println("O livro de titulo " + titulo + " do "
						+ "autor " + autor + " de " + paginas + " esta " + disponivel);

	}

}
