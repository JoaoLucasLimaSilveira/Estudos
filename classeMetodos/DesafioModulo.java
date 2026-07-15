package classeMetodos;

public class DesafioModulo {
	public static void main(String[] args) {
		
		Comida c1 = new Comida("Arroz", 0.25);
		//Comida c2 = new Comida("Feijão", 0.55);
		//Comida c3 = new Comida("Carne", 0.75);
		
		Pessoa p1 = new Pessoa("João", 80.00);
		
		System.out.println(p1.apresentar());
		p1.comer(c1);
		System.out.println(p1.apresentar());
	}
}
