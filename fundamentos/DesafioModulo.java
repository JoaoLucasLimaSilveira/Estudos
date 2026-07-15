package fundamentos;

import java.util.Scanner;

public class DesafioModulo {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite um valor! ");
		Double v1 = entrada.nextDouble();
		System.out.println("Digite o sinal!");
		String v2 = entrada.next();
		System.out.println("Digite o outro Valor!");
		Double v3 = entrada.nextDouble();
		
		double v4 = "+".equals(v2) ? v1 + v3 : 0;
		v4 = "-".equals(v2) ? v1 - v3 : v4;
		v4 = "*".equals(v2) ? v1 * v3 : v4;
		v4 = "/".equals(v2) ? v1 / v3 : v4;
		
		System.out.println("Resultado é: " + v4);
		
		entrada.close();
		
	}

}
