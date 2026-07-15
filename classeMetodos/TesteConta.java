package classeMetodos;

public class TesteConta {
	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria("João", 800);
		System.out.println("Saldo atual: R$ " + conta.saldo);
		
		conta.sacar(200);
		System.out.println("Saldo atual: R$ " + conta.saldo);
		
		conta.depositar(800);
		System.out.println("Saldo atual: R$ " + conta.saldo);
		
	}

}
