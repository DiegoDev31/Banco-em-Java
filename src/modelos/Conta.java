package modelos;

public class Conta {
    float saldo;
    String conta;

    public Conta (String conta){
        saldo = 0;
        this.conta = conta;
    } /* Sistema de deposito*/
     public void depositar(float deposito){
        this.saldo+=deposito;
     }/*Sistema de saque */
     public void sacar(float sacar) {
        if(sacar>saldo){
            System.out.println("Este valor é maior do que seu saldo disponível. Seu saldo atual é " +saldo);
        }
        else {
           saldo -= sacar;
           System.out.println("Saque de " + sacar + " realizado com sucesso");
        }

    }
   
    public String toString() {
        return "Saldo:" + saldo;
    }
}
        
    

    
    



