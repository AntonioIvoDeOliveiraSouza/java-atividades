public class Retangulo {
    double largura;
    double altura;

    public Retangulo() {
        this.largura = 1.0;
        this.altura = 1.0;
    }

    public Retangulo(double lado) {
        this.largura = lado;
        this.altura = lado;
    }

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public double area() {
        return this.largura * this.altura;
    }

    public double perimetro() {
        return 2 * (this.largura + this.altura);
    }

    public double diagonal() {
        return Math.sqrt(this.largura * this.largura + this.altura * this.altura);
    }
}