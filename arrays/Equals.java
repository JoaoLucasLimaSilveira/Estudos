package arrays;

public class Equals {
	public static void main(String[] args) {

		Usuario u1 = new Usuario();
		u1.nome = "João Lucas";
		u1.email = "Joaoucaslimasilveira@gmail.com";
		Usuario u2 = new Usuario();
		u2.nome = "João Lucas";
		u2.email = "Joaoucaslimasilveira@gmail.com";

		System.out.println(u1 == u2);
		System.out.println(u1.equals(u2));
		System.out.println(u2.equals(u1));

	}

}
