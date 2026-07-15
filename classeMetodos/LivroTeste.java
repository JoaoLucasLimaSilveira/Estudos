package classeMetodos;

public class LivroTeste {
	public static void main(String[] args) {
		Livro l1 = new Livro("Barroco","Marcos",110);
		l1.exibirDetalhes();
		l1.emprestar();
		l1.exibirDetalhes();
		l1.devolver();
		l1.exibirDetalhes();
		l1.devolver();
	}
	

}
