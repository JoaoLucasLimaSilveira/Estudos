package arrays;

import java.util.Scanner;

public class DesafioArray {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite a quantidade de notas");
		int notas = entrada.nextInt();

		double[] a = new double[notas];

		for (int i = 0; i < a.length; i++) {
			System.out.println("Informe a nota " + (i + 1) + ": ");
			a[i] = entrada.nextDouble();
		}

		double total = 0;
		for (double d : a) {
			total += d;

		}
		System.out.println("A média é " + (total / a.length));
		entrada.close();

	}
}
