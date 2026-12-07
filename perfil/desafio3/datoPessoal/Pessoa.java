package desafio3.datoPessoal;

public class Pessoa {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String verificaridade(){
        String idadeCer;
        if(idade >= 18){
             idadeCer ="sim";
        }else{
            idadeCer = "nao";
        }
        return idadeCer;
    }
}
