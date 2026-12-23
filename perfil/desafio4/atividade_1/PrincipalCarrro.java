package desafio4.atividade_1;

public class PrincipalCarrro {
    public static void main(String[] args) {
        Carro meucarro = new Carro();
        //valores com os anos
        meucarro.setPreco1(1200);
        meucarro.setPreco2(1500);
        meucarro.setPreco3(1800);
        meucarro.setNomeDoModelo("banana");

        //chama as Funcoes
        meucarro.CalcularPrecoTotal();
        meucarro.calcularValorMedio();
        meucarro.calcularValorMinimo();

        System.out.printf("""
                modelo Do Veiculo: %s
                menor preco:R$%.2f
                total :R$%.2f
                valor medio :R$%.2f
                """,meucarro.getNomeDoModelo(),meucarro.getMenorPreco(),meucarro.getTotal(),meucarro.getPrecoMedio());

    }
}
