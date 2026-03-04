package exercicio02;


public class Main {
    public static void main(String[] args) {

        SenhaAtendimento s1 = new SenhaAtendimento("luccas");
        SenhaAtendimento s2 = new SenhaAtendimento("Vh");
        SenhaAtendimento s3 = new SenhaAtendimento("Gaby");

        System.out.println(s1.getDados());
        System.out.println(s2.getDados());
        System.out.println(s3.getDados());

        System.out.println("Proxima senha: " + SenhaAtendimento.controle);


    }
}
