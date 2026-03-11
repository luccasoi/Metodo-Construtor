package exercicio03;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static BilheteUnico bilheteUnico;

    static {
        System.out.print("Nome do usuario ---> ");
        String usuario = sc.nextLine();

        System.out.print("Tipo de Tarifa (professor ou estudante ou normal) ---> ");
        String tipoDeTarifa = sc.nextLine();

        bilheteUnico = new BilheteUnico(usuario,tipoDeTarifa);
    }

    public static void main(String[] args) {

        int opcao;

        do {

            System.out.println("********************");
            System.out.println("1 - carregar bilhete");
            System.out.println("2 - Consultar Saldo");
            System.out.println("3 - Passsar catraca");
            System.out.println("4 - Sair");
            opcao = sc.nextInt();

            switch (opcao){
                case 1 -> carregar();
                case 2 -> consultarSaldo();
                case 3 -> passarNaCatraca();
                case 4 -> System.out.println("Obrigado por utilizar nosso App");
                default -> System.out.println("Opcao invalida!");

            }
        } while (opcao != 4);

    }

    private static void passarNaCatraca() {
        bilheteUnico.passarNaCatraca();
        if (!bilheteUnico.passarNaCatraca()){
            System.out.print("\nSaldo Insuficiente!");
        }
        consultarSaldo();

    }

    private static void consultarSaldo() {
        System.out.println("Saldo atual ---> R$ " + bilheteUnico.saldo);

    }

    private static void carregar() {
        double valor;

        System.out.print("Valor da Recarga R$ --->");
        valor = sc.nextDouble();
        bilheteUnico.carregar(valor);
    }
}
