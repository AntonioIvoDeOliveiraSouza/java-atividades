public class TesteFracao {
    public static void main(String[] args) {
        Fracao f1 = new Fracao(1, 2);
        Fracao f2 = new Fracao(3, 4);
        System.out.println("f1: " + f1.texto());
        System.out.println("f2: " + f2.texto());

        Fracao soma = f1.somar(f2);
        System.out.println("Soma (f1+f2): " + soma.texto());
        Fracao mult = f1.multiplicar(f2);
        System.out.println("Multiplicacao (f1*f2): " + mult.texto());

        System.out.println("f1 (double): " + f1.comoDouble());
        System.out.println("f2 (double): " + f2.comoDouble());
        System.out.println("Soma (double): " + soma.comoDouble());
        System.out.println("Mult (double): " + mult.comoDouble());

        Fracao f3 = new Fracao(4, -8);
        System.out.println("f3 (criado como 4/-8): " + f3.simplificar().texto());
    }
}
