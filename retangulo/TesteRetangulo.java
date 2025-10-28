public class TesteRetangulo {

    public static void main(String[] args) {

        Retangulo quadrado = new Retangulo();
        Retangulo retangulo1 = new Retangulo(3, 5);
        Retangulo retangulo2 = new Retangulo(10, 2.5);

        System.out.println("--- Teste Retangulo 1 (1x1) ---");
        System.out.println("Area: " + quadrado.area());
        System.out.println("Perímetro: " + quadrado.perimetro());
        System.out.println("Diagonal: " + quadrado.diagonal());

        System.out.println("\n--- Teste Retangulo 2 (3x5) ---");
        System.out.println("Area: " + retangulo1.area());
        System.out.println("Perímetro: " + retangulo1.perimetro());
        System.out.println("Diagonal: " + retangulo1.diagonal());

        System.out.println("\n--- Teste Retangulo 3 (10x2.5) ---");
        System.out.println("Area: " + retangulo2.area());
        System.out.println("Perímetro: " + retangulo2.perimetro());
        System.out.println("Diagonal: " + retangulo2.diagonal());
    }
}