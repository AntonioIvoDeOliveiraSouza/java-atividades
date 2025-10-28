public class TesteComplexo {
    public static void main(String[] args) {
        
        NumeroComplexo c1 = new NumeroComplexo(3, 2);
        NumeroComplexo c2 = new NumeroComplexo(1, -4);

        System.out.println("c1 = " + c1.formato());
        System.out.println("c2 = " + c2.formato());

        NumeroComplexo resultadoSoma = c1.soma(c2);
        System.out.println("Soma (c1+c2) = " + resultadoSoma.formato());

        NumeroComplexo resultadoProduto = c1.produto(c2);
        System.out.println("Produto (c1*c2) = " + resultadoProduto.formato());
        System.out.println("Módulo de c1 = " + c1.modulo());
        System.out.println("Módulo de c2 = " + c2.modulo());
    }
}
