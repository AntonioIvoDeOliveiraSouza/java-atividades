public class NumeroComplexo {
    double real;
    double imag;

    public NumeroComplexo() {
        this.real = 0;
        this.imag = 0;
    }
    public NumeroComplexo(double real) {
        this.real = real;
        this.imag = 0;
    }
    public NumeroComplexo(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public NumeroComplexo soma(NumeroComplexo outro) {
        double novoReal = this.real + outro.real;
        double novoImag = this.imag + outro.imag;
        return new NumeroComplexo(novoReal, novoImag);
    }
    public NumeroComplexo produto(NumeroComplexo outro) {
        double novoReal = (this.real * outro.real) - (this.imag * outro.imag);
        double novoImag = (this.real * outro.imag) + (this.imag * outro.real);
        return new NumeroComplexo(novoReal, novoImag);
    }
    public double modulo() {
        return Math.sqrt(this.real * this.real + this.imag * this.imag);
    }
    public String formato() {
        if (this.imag < 0) {
            return this.real + " - " + (-this.imag) + "i";
        } else {
            return this.real + " + " + this.imag + "i";
        }
    }
}