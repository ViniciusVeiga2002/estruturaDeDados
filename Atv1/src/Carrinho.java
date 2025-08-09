import java.util.ArrayList;

public class Carrinho {
    private double totalProdutos = 0.0;
    private double totalProdutosTaxa = 0.0;
    private final ArrayList<Produto> carrinho = new ArrayList<>();

    public void adicionarItem(Produto prod) {
        carrinho.add(prod);
        System.out.println(prod.getNome() + " adicionado ao carrinho");
    }

    public void listaCarrinho() {
        for (Produto prod : carrinho) {
            System.out.printf("%s: R$ %.2f%n", prod.getNome(), prod.getPreco());
        }
    }

    public void calculaTotal(Double taxa) {
        this.totalProdutos = 0.0;
        for (Produto prod : carrinho) {
            this.totalProdutos += prod.getPreco();
        }

        double tx = (taxa == null ? 0.0 : Math.max(0.0, taxa)) / 100.0;
        this.totalProdutosTaxa = this.totalProdutos * (1.0 + tx);

        System.out.printf("Preço total: R$ %.2f%n", this.totalProdutos);
        System.out.printf("Preço com taxa: R$ %.2f%n", this.totalProdutosTaxa);
    }

    public void pagamento(Double valor) {
        if (valor == null) {
            System.out.println("Valor inválido.");
            return;
        }
        if (valor + 1e-9 < this.totalProdutosTaxa) {
            System.out.printf("Valor insuficiente. Faltam R$ %.2f%n", (this.totalProdutosTaxa - valor));
            return;
        }
        double troco = valor - this.totalProdutosTaxa;
        System.out.printf("Seu troco é: R$ %.2f%n", troco);
    }

    public boolean vazio() {
        return carrinho.isEmpty();
    }
}
