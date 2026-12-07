package desafio3.aluno;

public class Principal2 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Maria");
        aluno1.setNota1(10);
        aluno1.setNota2(3);
        aluno1.setNota3(6);

        System.out.printf("""
                nome do aluno: %s
                nota 1: %.2f
                nota 2: %.2f
                nota 3: %.2f
                media das notas: %.2f
                """,aluno1.getNome(),aluno1.getNota1(),aluno1.getNota2(),aluno1.getNota3(),aluno1.media());
    }
}
