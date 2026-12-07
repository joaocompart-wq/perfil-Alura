package desafio3.datoPessoal;

public class Principal3 {

    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.setIdade(19);
        p1.setNome("lucas");

        System.out.printf("""
                idade: %d
                nome: %s
                maior de 18?: %s
                """, p1.getIdade(), p1.getNome(),p1.verificaridade());

    }
}
