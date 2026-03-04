package exercicio03;

import java.util.Random;

public class BilheteUnico {
    int numero;
    String usuario;
    double saldo;
    String tipoDeTarifa;
    final static double valorTarifa = 5.50;

    public BilheteUnico (String usuario, String tipoDeTarifa){
        Random r = new Random();
        this.numero = r.nextInt(1000,9999);
        this.usuario = usuario;
        this.tipoDeTarifa = tipoDeTarifa;
        this.saldo = 0;

    }
    public void passarNaCatraca(){
        double valor = valorTarifa;
        if (tipoDeTarifa.equalsIgnoreCase("professor")||
                tipoDeTarifa.equalsIgnoreCase("aluno")){
            valor = valorTarifa / 2;
        }
        if (saldo < valor){
            return;
        }
        saldo -= valor;



    }


}
