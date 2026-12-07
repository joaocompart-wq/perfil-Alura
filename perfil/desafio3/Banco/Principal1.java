package desafio3.Banco;

public class Principal1 {
    public static void main(String[] args) {
        ContaBancaria conta1 =  new ContaBancaria();
        conta1.setSaldo(2000);
        conta1.setNumeroDaConta(1234);
        conta1.titular = "JP";

        System.out.printf("""
                -----------------------
                        Banco If
                -----------------------
                Número da conta:%d
                saldo:R$ %d
                titular: %s
                -----------------------
                """,conta1.getNumeroDaConta(),conta1.getSaldo(),conta1.titular);

        conta1.setSaldo(1500);
        System.out.println("novo slado R$:"+conta1.getSaldo());


    }
}
