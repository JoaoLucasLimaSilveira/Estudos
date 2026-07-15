package classeMetodos;

public class Produto2Teste {
	public static void main(String[] args) {
		Produto2 p1 = new Produto2("Teclado Mecânico", 200, 5);
		p1.vender(6);
		p1.adcionarEstoque(10);
		p1.vender(6);
	}

}
