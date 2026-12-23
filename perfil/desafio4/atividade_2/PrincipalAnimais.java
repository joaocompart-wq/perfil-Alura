package desafio4.atividade_2;

public class PrincipalAnimais {
    public static void main(String[] args) {
        Cachorro peludo1 = new Cachorro();
        peludo1.emitirSom();
        peludo1.abanarORabo();
        Gato gato1 = new Gato();
        gato1.emitirSom();
        gato1.aranharmovel();

        //Gato
        gato1.setGenero("masculino");
        gato1.setNome("felipe pelos");


        System.out.printf("""
                nome do gato: %s
                Genero: %s
                som do gato: %s
                o que faz: %s
                """,gato1.getNome(),gato1.getNome());

        //cachorro
peludo1.setNome("princeza");
peludo1.setNome("feminino");


    }




}
