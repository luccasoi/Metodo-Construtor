package exercicio01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome;
        double valor;
        int qtdDisponivel;

        System.out.println("Nome do produto --> ");
        nome = sc.next();

        System.out.println("Valor do produto --> ");
        valor = sc.nextDouble();

        System.out.println("Quantidade do produto --> ");
        qtdDisponivel = sc.nextInt();

        Produto produto = new Produto(nome,valor,qtdDisponivel);

        System.out.println(produto.valor);
        System.out.println(produto);
    }
}
