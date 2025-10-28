public class Temperatura{
    double valor;
    char escala;

    public Temperatura(){
        this.valor = 0;
        this.escala = 'C';
    };    
    public Temperatura(double valor){
        this.valor = valor;
        this.escala = 'C';
    };
    public Temperatura(double valor, char escala){
        this.valor = valor;
        this.escala = escala;
    };

    public double emCelsius(){
        if (this.escala == 'C'){
            return this.valor;
        }else{
            double celsius = (this.valor - 32) * 5.0/9.0;
            return celsius;
        }
    };

    public double emFahrenheit(){
        if (this.escala == 'F'){
            return this.valor;
        }else{
            double fahrenheit = (this.valor * 9.0/5.0) + 32;
            return fahrenheit;
        }
    }

    public String descricao() {
        double valorOriginal = this.valor;
        char escalaOriginal = this.escala;

        double valorEmC = this.emCelsius();
        double valorEmF = this.emFahrenheit();

        return "" + valorOriginal + "" + escalaOriginal + " -> " + valorEmC + "C | " + valorEmF + "F";
    }
};