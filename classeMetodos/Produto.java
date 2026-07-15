package classeMetodos;

public class Produto {

	// Classe voce cria uma variavel e seta valores para ela e após
	// Estanciar ela em outro momento do sistema.

	String nome;
	Double preco;
	static double desconto = 0.25;
	
	Produto(String nomeInicial, double valor){
		nome = nomeInicial;
		preco = valor;
		
	}

	double precoComDesconto() {

		return preco * (1 - desconto);
	}

}
