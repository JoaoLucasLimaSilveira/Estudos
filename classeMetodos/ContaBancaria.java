package classeMetodos;

public class ContaBancaria {
	String titular;
	double saldo;

	public ContaBancaria(String titular, double saldoInicial) {
		this.titular = titular;
		this.saldo = saldoInicial;

	}

	public void depositar(double valor) {
		this.saldo += valor;
	}

	public void sacar(double valor) {
		if (this.saldo >= valor) {
			this.saldo -= valor;
			System.out.println("Saque de R$ " + valor + "realizado!");
			
		} else {
				System.out.println("Saldo insuficiente para realizar o saque");
				
				
			}
		}

	}


