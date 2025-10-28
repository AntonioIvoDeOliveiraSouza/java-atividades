public class TesteProduto {

    public static void main(String[] args) {
        ProdutoSimples p1 = new ProdutoSimples("Caderno", 5, 12.0);
        ProdutoSimples p2 = new ProdutoSimples("Caneta", 10, 2.5);
        ProdutoSimples p3 = new ProdutoSimples("Livro", 1, 79.9);

        System.out.println("--- ETIQUETAS ---");
        System.out.println(p1.etiqueta());
        System.out.println(p2.etiqueta());
        System.out.println(p3.etiqueta());

        System.out.println("\n--- TOTAIS COM 10% DE DESCONTO ---");
        
        System.out.println("Desconto " + p1.nome + ": R$" + p1.aplicarDesconto(0.1));
        System.out.println("Desconto " + p2.nome + ": R$" + p2.aplicarDesconto(0.1));
        System.out.println("Desconto " + p3.nome + ": R$" + p3.aplicarDesconto(0.1));
    }
}
