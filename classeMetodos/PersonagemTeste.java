package classeMetodos;

public class PersonagemTeste {
	public static void main(String[] args) {
		Personagem p1 = new Personagem("João", 20);
		Personagem p2 = new Personagem("Carlos", 10);
		
		System.out.println(p2.vida);
		p1.atacar(p2);
		System.out.println(p2.vida);
		
	}
	
}
