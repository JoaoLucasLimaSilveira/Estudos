package fundamentos;

import java.util.Scanner;

public class DesafioIf {
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		String v1 = entrada.next();
		
		if (v1.equalsIgnoreCase("domingo")){
			System.out.println("1");
			}
		else if (v1.equalsIgnoreCase("segunda")){
			System.out.println("2");
		}
		else if (v1.replace("c", "ç").equalsIgnoreCase("terça")){
			System.out.println("3");
		}
		else if (v1.equalsIgnoreCase("quarta")){
			System.out.println("4");
		}
		else if (v1.equalsIgnoreCase("quinta")){
			System.out.println("5");
		}
		else if (v1.equalsIgnoreCase("sexta")){
			System.out.println("6");
		}
		else if (v1.equalsIgnoreCase("sabado")){
			System.out.println("7");
		}
		entrada.close();
		
	}
}
