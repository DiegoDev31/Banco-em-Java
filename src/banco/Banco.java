package banco;

import modelos.Conta;

public class Banco {

    public static void main(String[] args) {
        /*Criando Contas A e B */
        Conta a = new Conta ("Conta do Diego");
        Conta b = new Conta("Conta do João");
        /*Comando para ver o saldo da conta. */
        System.out.println(a.toString());
        System.out.println(b.toString());
         
        /*Depositando dinheiro na Conta */
        a.depositar(500);
        b.depositar(230);
        System.out.println(a.toString());
        System.out.println(b.toString());
        
        /*Sacando dinheiro */
        a.sacar(225);
        b.sacar(231);


    }

}
