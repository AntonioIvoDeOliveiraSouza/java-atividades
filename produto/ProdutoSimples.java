public class ProdutoSimples {
    String nome;
    int quantidade;
    double precoUnit;

    public ProdutoSimples() {
        this.nome = "N/A";
        this.quantidade = 0;
        this.precoUnit = 0.0;
    }
    public ProdutoSimples(String nome) {
        this.nome = nome;
        this.quantidade = 0;
        this.precoUnit = 0.0;
    }
    public ProdutoSimples(String nome, int quantidade, double precoUnit) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoUnit = precoUnit;
    }
    public double subtotal() {
        return this.quantidade * this.precoUnit;
    }
    public double aplicarDesconto(double percentual) {
        double totalOriginal = this.subtotal();
        double valorDesconto = totalOriginal * percentual;
        return totalOriginal - valorDesconto;
    }
    public String etiqueta() {
        return this.nome + " (" + this.quantidade + " x R$" + this.precoUnit + ") = R$" + this.subtotal();
    }
}
