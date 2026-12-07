package desafio3.produto;

public class Produto {
    private String nome;
    private double valorDoProtudo;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorDoProtudo() {
        return valorDoProtudo;
    }

    public void setValorDoProtudo(double valorDoProtudo) {
        this.valorDoProtudo = valorDoProtudo;
    }

    public double aplicarDesconto(double percetual ){
        percetual = 2;
        double desconto = valorDoProtudo * (percetual/100);
        double valorComDesconto = valorDoProtudo - desconto;
        return valorComDesconto ;
    }


}
