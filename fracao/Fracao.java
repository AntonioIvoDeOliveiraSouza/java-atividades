public class Fracao {
    int num;
    int den;

    public Fracao() {
        this.num = 1;
        this.den = 1;
    }
    public Fracao(int num) {
        this.num = num;
        this.den = 1;
    }
    public Fracao(int num, int den) {
        if (den == 0) {
            this.num = num;
            this.den = 1;
        } else if (den < 0) {
            this.num = -num;
            this.den = -den;
        } else {
            this.num = num;
            this.den = den;
        }
    }

    private int mdc(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public Fracao simplificar() {
        int divisorComum = mdc(this.num, this.den);
        
        this.num = this.num / divisorComum;
        this.den = this.den / divisorComum;
        
        return this;
    }
    public Fracao somar(Fracao f) {
        int novoNum = (this.num * f.den) + (f.num * this.den);
        int novoDen = this.den * f.den;
        Fracao resultado = new Fracao(novoNum, novoDen);
        return resultado.simplificar();
    }
    public Fracao multiplicar(Fracao f) {
        int novoNum = this.num * f.num;
        int novoDen = this.den * f.den;
        Fracao resultado = new Fracao(novoNum, novoDen);
        return resultado.simplificar();
    }
    public double comoDouble() {
        return (double) this.num / this.den;
    }
    public String texto() {
        return this.num + "/" + this.den;
    }
}
