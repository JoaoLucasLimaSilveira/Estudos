package arrays;

import java.util.Arrays;

public class Exercicio {

	public static void main(String[] args) {

		double[] a = new double[3];
		a[0] = 7.9;
		a[1] = 3;
		a[2] = 3;
		System.out.println(Arrays.toString(a));
		
		double total = 0;
		for(int i = 0; i < a.length; i++) {
			total += a[i];
		}
		System.out.println(total / a.length);
	}

}
