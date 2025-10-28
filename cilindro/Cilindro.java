public class Cilindro{
    double raio;
    double altura;

    public Cilindro(){
        this.raio = 1.0;
        this.altura = 1.0;
    }
    public Cilindro(double raio){
        this.raio = raio;
        this.altura = raio;
    }
    public Cilindro(double raio,double altura){
        this.raio = raio;
        this.altura = altura;
    }

    public double volume(){
        double volume = 3.14 * this.raio * this.raio * this.altura;
        return volume;
    }
    public double areaLateral(){
        double areaLateral = 2 * 3.14 * this.raio * this.altura;
        return areaLateral;
    }
    public double areaTotal(){
        double areaTotal = 2 * 3.14 * this.raio * this.raio + this.areaLateral();
        return areaTotal;
    }
}