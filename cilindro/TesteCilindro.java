// • Teste (TesteCilindro): instancie (1,1), (2,5), (3.5,10) e mostre volume e áreas.
public class TesteCilindro{
    public static void main(String[] args) {
        Cilindro cilindro1 = new Cilindro();
        Cilindro cilindro2 = new Cilindro(2,5);
        Cilindro cilindro3 = new Cilindro(3.5,10);

        System.out.println("--- Teste Cilindro (1x1) ---");
        System.out.println("Volume: " + cilindro1.volume());
        System.out.println("Area Lateral: " + cilindro1.areaLateral());
        System.out.println("Area Total: " + cilindro1.areaTotal());

        System.out.println("--- Teste Cilindro (2x5) ---");
        System.out.println("Volume: " + cilindro2.volume());
        System.out.println("Area Lateral: " + cilindro2.areaLateral());
        System.out.println("Area Total: " + cilindro2.areaTotal());

        System.out.println("--- Teste Cilindro (3.5x10) ---");
        System.out.println("Volume: " + cilindro3.volume());
        System.out.println("Area Lateral: " + cilindro3.areaLateral());
        System.out.println("Area Total: " + cilindro3.areaTotal());
    }
}