// Teste (TesteTemperatura): crie (25,'C'), (77,'F'), (0) e imprima descricao().

public class TesteTemperatura{
    public static void main(String[] args) {
        Temperatura temp1 = new Temperatura(25,'C');
        Temperatura temp2 = new Temperatura(77,'F');
        Temperatura temp3 = new Temperatura();

        System.out.println(temp1.descricao());
        System.out.println(temp2.descricao());
        System.out.println(temp3.descricao());

    }
}