public class Produtos {

    //Nome do produto
    protected String nome;

    //Valor do produto
    protected double preco;

    //construtor
    public Produtos(String nome, double preco) {

        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

}
