package classeMetodos;

public class TreinarTeste {
	public static void main(String[] args) {
		Pokemon p1 = new Pokemon("Shari", "Fogo", 0);
		Treinador t1 = new Treinador("João Lucas", 0);
		//TreinarTeste meu = new TreinarTeste();
		
		t1.treinar(p1);
		t1.treinar(p1);
	}

}

