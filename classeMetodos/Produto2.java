package classeMetodos;

public class Produto2 {
	String nome;
	double preco;
	int quantidadeEstoque;

	public Produto2(String nome, double preco, int quantidadeEstoque) {
		this.nome = nome;
		this.preco = preco;
		this.quantidadeEstoque = quantidadeEstoque;

	}
	public void adcionarEstoque(int quantidade) {
		this.quantidadeEstoque += quantidade;

	}
	public void vender(int quantidade) {
		if (quantidade > this.quantidadeEstoque) {
			System.out.println("Você esta vendendo mais do que tem rapaz!");
		}else {
			 this.quantidadeEstoque -= quantidade;
			double quantidadevendida = quantidade; 
			quantidadevendida *= this.preco;
			System.out.println("Você vendeu " + quantidadevendida + " itens.");
			
		}

	}

}
