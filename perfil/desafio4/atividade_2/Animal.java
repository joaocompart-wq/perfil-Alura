package desafio4.atividade_2;

public class Animal {
    private String genero;
    private double peso;
    private double altura;
    private double comprimento;
    private String nome;
    private String nomeDaEspecie;

    public String getNomeDaEspecie() {
        return nomeDaEspecie;
    }

    public void setNomeDaEspecie(String nomeDaEspecie) {
        this.nomeDaEspecie = nomeDaEspecie;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void emitirSom() {
        System.out.println("som de animais");
    }

}
