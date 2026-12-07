package desafio3.produto;

public class Principal4 {
    public static void main(String[] args) {
        Produto produto =new Produto();
produto.setNome("carro");
produto.setValorDoProtudo(20.999);

        System.out.printf("""
                nome do produto: %s
                valor do pruduto: %.2f
                valor com desconto: %.2f
                """,produto.getNome(),produto.getValorDoProtudo(),produto.getValorDoProtudo());
    }

    }





