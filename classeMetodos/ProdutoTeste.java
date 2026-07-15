package classeMetodos;

public class ProdutoTeste {
	//Usem anotação . para estanciar as caracteristicas da variavel.
	
	public static void main(String[] args) {
		Produto p1 = new Produto("Celular",1000);
		
		
		
		
		
		double Total = p1.precoComDesconto();	
		System.out.println(Total);
	}
}
