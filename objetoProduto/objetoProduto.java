package encapsulamento.objetoProduto;

import java.util.Scanner;
import encapsulamento.produto.Produto;

public class objetoProduto {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Produto produto1 = new Produto();
		System.out.println("Digite o nome do produto: ");
		produto1.setNome(ler.next());
		System.out.println("Digite o valor do segundo depósito");
		produto1.setPreco(ler.nextDouble());
		System.out.println("Nome do produto: " + produto1.getNome() + " Preço do produto: " + produto1.getPreco());
		ler.close();
	}
}