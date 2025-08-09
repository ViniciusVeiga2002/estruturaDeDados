public class Produto {
    private final String nome;
    private final double preco;
    private final int codigo;

    public Produto(String nome, double preco, int codigo) {
        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
    }

    public void exibeProduto() {
        System.out.printf("Cod %d - %s R$ %.2f%n", this.codigo, this.nome, this.preco);
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getCodigo() {
        return codigo;
    }
}
