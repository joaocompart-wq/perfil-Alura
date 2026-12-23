package desafio4.atividade_1;

public class Carro extends ModeloDeCarro{
    protected double preco1;
    protected double preco3;
    protected double preco2;
    protected double precoMedio;
    protected double menorPreco;
    protected double total;
    protected String NumeroDaPlacaDocarro;

    public double getPreco1() {
        return preco1;
    }

    public void setPreco1(double preco1) {
        this.preco1 = preco1;
    }

    public double getPreco3() {
        return preco3;
    }

    public void setPreco3(double preco3) {
        this.preco3 = preco3;
    }

    public double getPreco2() {
        return preco2;
    }

    public void setPreco2(double preco2) {
        this.preco2 = preco2;
    }

    public double getPrecoMedio() {
        return precoMedio;
    }

    public void setPrecoMedio(double precoMedio) {
        this.precoMedio = precoMedio;
    }

    public double getMenorPreco() {
        return menorPreco;
    }

    public void setMenorPreco(double menorPreco) {
        this.menorPreco = menorPreco;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getNumeroDaPlacaDocarro() {
        return NumeroDaPlacaDocarro;
    }

    public void setNumeroDaPlacaDocarro(String numeroDaPlacaDocarro) {
        NumeroDaPlacaDocarro = numeroDaPlacaDocarro;
    }

    public void CalcularPrecoTotal(){
        total = preco1+preco2+preco3;
    }
    public void calcularValorMedio(){
        CalcularPrecoTotal();
        precoMedio = total /3;
    }
    public void calcularValorMinimo(){
        if (preco1 < preco2){
            menorPreco = preco1;
        } else if (preco2 <preco3) {
            menorPreco = preco2;
        } else if (preco3 <preco1){menorPreco = preco3;}
    }


}
