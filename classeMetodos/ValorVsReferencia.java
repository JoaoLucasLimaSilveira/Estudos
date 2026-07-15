package classeMetodos;

public class ValorVsReferencia {
	public static void main(String[] args) {
		double a = 2;
		double b = a;
		
		a++;
		b--;
		
		System.out.println(a + "" + b);
		
		Data d1 = new Data(6,5,2026);
		Data d2 = d1;
		
		d1.Data = 30;
		d2.mes = 12;
		
		System.out.println(d1.dataFormatada());
		System.out.println(d1.dataFormatada());
		
	}

}
