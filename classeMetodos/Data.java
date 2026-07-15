package classeMetodos;

public class Data {

	Integer dia;
	Integer mes;
	Integer ano;
	Integer Data;

	Data() {
		dia = 1;
		mes = 1;
		ano = 1970;

	}

	Data(int diaIninicial, int mesInicial, int anoInicial) {
		dia = diaIninicial;
		mes = mesInicial;
		ano = anoInicial;

	}

	String dataFormatada() {

		return String.format("Dia %d do mês %d de %d", dia, mes, ano);

	}

}
