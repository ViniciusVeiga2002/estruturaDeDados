import java.util.ArrayList;

public class Programa {

    public static void main(String[] args) {
        ColetaOpcao coletor = new ColetaOpcao();

        while (true) {
            System.out.println("\n=== Sistema de Pedidos ===");
            System.out.println("1 - Fazer Pedido");
            System.out.println("2 - Sair");
            System.out.print("Escolha a opção: ");

            int retorno;
            while (true) {
                retorno = coletor.coletaIntScan();
                if (retorno == 1 || retorno == 2) break;
                System.out.print("Opção inválida. Digite 1 para Fazer Pedido ou 2 para Sair: ");
            }
            if (retorno == 2) {
                System.out.println("Saindo... até a próxima!");
                break;
            }

            System.out.println("Informe seu nome:");
            String nome = coletor.coletaStringScan();

            Produto hamburguer = new Produto("Hamburguer", 10.50, 1);
            Produto batata = new Produto("Batata", 20.0, 2);
            Produto refri = new Produto("Refrigerante", 5.0, 3);
            Produto brownie = new Produto("Brownie", 7.50, 4);

            ArrayList<Produto> produtos = new ArrayList<>();
            produtos.add(hamburguer);
            produtos.add(batata);
            produtos.add(refri);
            produtos.add(brownie);

            System.out.println("\nCardápio: (Digite o código do item, ou 0 para finalizar)");
            for (Produto produto : produtos) {
                produto.exibeProduto();
            }
            System.out.println("Cod 0 - Finalizar pedido");

            Carrinho carrinho = new Carrinho();
            int codigo;
            do {
                codigo = coletor.coletaIntScan();
                switch (codigo) {
                    case 1 -> carrinho.adicionarItem(hamburguer);
                    case 2 -> carrinho.adicionarItem(batata);
                    case 3 -> carrinho.adicionarItem(refri);
                    case 4 -> carrinho.adicionarItem(brownie);
                    case 0 -> {}
                    default -> System.out.println("Código inválido. Tente novamente.");
                }
            } while (codigo != 0);

            if (carrinho.vazio()) {
                System.out.println("Carrinho vazio. Pedido cancelado.");
                continue;
            }

            System.out.println("\nPedido Finalizado");
            System.out.println("Seu carrinho:");
            carrinho.listaCarrinho();

            System.out.println("\nDeseja incluir taxa de serviço?");
            System.out.println("Digite 0 para não, ou informe a porcentagem desejada (ex: 10 para 10%)");
            Double taxa = coletor.coletaDouScan();

            carrinho.calculaTotal(taxa);

            System.out.println("\nValor pago:");
            Double valorPagamento = coletor.coletaDouScan();

            carrinho.pagamento(valorPagamento);

            System.out.println("\nObrigado pela preferência, " + nome + "!");
        }
    }
}
