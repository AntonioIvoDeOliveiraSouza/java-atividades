public class TesteRelogio {
    public static void main(String[] args) {
        RelogioSimples r1 = new RelogioSimples();
        RelogioSimples r2 = new RelogioSimples(13, 5, 9);
        RelogioSimples r3 = new RelogioSimples(3723);

        System.out.println("Relógios Iniciais: ");
        System.out.println("R1 (24h): " + r1.formato24h());
        System.out.println("R1 (12h): " + r1.formato12h());
        System.out.println("R2 (24h): " + r2.formato24h());
        System.out.println("R2 (12h): " + r2.formato12h());
        System.out.println("R3 (24h): " + r3.formato24h());
        System.out.println("R3 (12h): " + r3.formato12h());
        r2.somarSegundos(3605);
        System.out.println("R2 (24h) atualizado: " + r2.formato24h());
        System.out.println("R2 (12h) atualizado: " + r2.formato12h());
        RelogioSimples r4 = new RelogioSimples(23, 59, 50);
        System.out.println("R4 inicial: " + r4.formato24h());
        r4.somarSegundos(15);
        System.out.println("R4 + 15s: " + r4.formato24h());
    }
}
