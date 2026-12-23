package desafio4.atividade3;

public class ContaBancaria {
    private double saldo;

    public void sacar(double valor){
        if (saldo < valor){
            saldo =- valor;
        }else {
            System.out.println("valor invalido");
        }
    }

    public void depositar(double valorDeposito){
        saldo =+ valorDeposito;
    }

    public void verSaldo(){
        System.out.println("voce tem ");
    }

}
