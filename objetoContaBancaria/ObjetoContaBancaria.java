package encapsulamento.objetoContaBancaria;

import java.util.Scanner;

import encapsulamento.contaBancaria.ContaBancaria;

public class ObjetoContaBancaria {
	static Scanner ler = new Scanner(System.in);

	public static void main(String[] args) {
		double dep, sac;
		ContaBancaria conta = new ContaBancaria(1000.0);

		System.out.println("Quanto deseja depositar? : ");
		dep = ler.nextDouble();
		conta.depositar(dep);
		System.out.println("Seu novo saldo é: " + conta.getSaldo());

		System.out.println("Quanto deseja sacar?");
		sac = ler.nextDouble();
		conta.sacar(sac);
		System.out.println("Seu novo saldo é: " + conta.getSaldo());
	}
}
