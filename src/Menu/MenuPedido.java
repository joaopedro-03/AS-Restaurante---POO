package Menu;

import Classes.Item;
import Classes.Pedido;
import Classes.Produto;
import StrategyDesconto.Desconto;
import StrategyDesconto.Desconto15;
import StrategyDesconto.Desconto5;
import StrategyFormaPagamento.*;


import java.util.ArrayList;

public class MenuPedido {
    public static ArrayList<Pedido> pedidos = new ArrayList<>();

    public static void servicePedido() {
        int opcao = 0;
        do {
            System.out.println("Menu Pedido");
            System.out.println("1 - Fazer pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Excluir pedido");
            System.out.println("4 - Remover Item do pedido");
            System.out.println("5 - Adicionar Item no pedido");
            System.out.println("6 - Descontos");
            System.out.println("7 - Status do pedido");
            System.out.println("8 - Forma de pagamento");
            System.out.println("0 - Sair");
            opcao = Integer.parseInt(IO.readln("Opção desejada: "));

            switch (opcao) {
                case 1:
                    fazerPedido();
                    break;
                case 2:
                    listarPedidos();
                    break;
                case 3:
                    excluirPedido();
                    break;
                case 4:
                    removerItem();
                    break;
                case 5:
                    adicionarItem();
                    break;
                case 6:
                    desconto();
                    break;
                case 7:
                    status();
                    break;
                case 8:
                    formaPagamento();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
    public static void fazerPedido () {
        System.out.println("~~~~ CLIENTES ~~~~");
        for (int i = 0; i < MenuCliente.clientes.size(); i++) {
            System.out.println(i + "=" + MenuCliente.clientes.get(i).getNome());
        }
        int indice = Integer.parseInt(IO.readln("Selecione o cliente: "));
        Pedido pedido = new Pedido(MenuCliente.clientes.get(indice));

        System.out.println("~~~~ PRODUTOS ~~~~");
        for (int i = 0; i < MenuProduto.produtos.size(); i++) {
            System.out.println(i + "=" + MenuProduto.produtos.get(i).getNome());
        }
        int indiceProduto = Integer.parseInt(IO.readln("Selecione o produto: "));
        int quantidade = Integer.parseInt(IO.readln("Quantidade: "));
        Produto produto = MenuProduto.produtos.get(indiceProduto);
        Item item = new Item(quantidade, produto);
        pedido.getItens().add(item);
        pedido.setValorTotal(quantidade * produto.getPreco());
        pedidos.add(pedido);
        System.out.println("Pedido realizado com sucesso!");
        System.out.println("Valor total: R$" + pedido.getValorTotal());
    }

    public static void listarPedidos() {
        for (int i = 0; i < pedidos.size() ; i++) {
            System.out.println(i + "=" + pedidos.get(i).toString());
        }
    }

    public static void excluirPedido() {
        listarPedidos();
        int indice = Integer.parseInt(IO.readln("Digite o indice do pedido para remover: "));
        pedidos.remove(indice);
    }

    public static void removerItem() {
        listarPedidos();
        int indice = Integer.parseInt(IO.readln("Escolha o pedido: "));
        Pedido pedido = pedidos.get(indice);
        for (int i = 0; i < pedido.getItens().size(); i++) {
            System.out.println(i + "=" + pedido.getItens().get(i));
        }

        int indiceItem = Integer.parseInt(IO.readln("Escolha o item: "));
        pedido.getItens().remove(indiceItem);
    }

    public static void adicionarItem() {
        listarPedidos();
        int indice = Integer.parseInt(IO.readln("Escolha o pedido: "));
        Pedido pedido = pedidos.get(indice);
        System.out.println("=== PRODUTOS ===");
        for (int i = 0; i < MenuProduto.produtos.size(); i++) {
            System.out.println(i + "=" + MenuProduto.produtos.get(i).getNome());
        }

        int indiceProduto = Integer.parseInt(IO.readln("Escolha o produto: "));
        int quantidade = Integer.parseInt(IO.readln("Quantidade: "));

        Produto produto = MenuProduto.produtos.get(indiceProduto);
        Item item = new Item(quantidade, produto);
        pedido.getItens().add(item);
        pedido.setValorTotal(pedido.getValorTotal() + (quantidade * produto.getPreco()));

        System.out.println("Item adicionado com sucesso!");
        System.out.println("Valor atualizado: R$" + pedido.getValorTotal());
    }

    public static void desconto() {
        listarPedidos();

        int indice = Integer.parseInt(IO.readln("Escolha o pedido: "));
        Pedido pedido = pedidos.get(indice);
        System.out.println("~~~~ DESCONTOS ~~~~");
        System.out.println("1 - 5% de desconto");
        System.out.println("2 - 15% de descontos para pedidos acima de R$200,00");
        int opcao = Integer.parseInt(IO.readln("Escolha o desconto: "));
        Desconto desconto;

        switch (opcao) {
            case 1:
                desconto = new Desconto5();
                break;
            case 2:
                desconto = new Desconto15();
                break;
            default:
                System.out.println("Opção inválida");
                return;
        }

        pedido.setValorTotal(desconto.calcularDesconto(pedido.getValorTotal()));
        System.out.println("Desconto aplicado!");
        System.out.printf("Valor com desconto: R$ %.2f%n", pedido.getValorTotal());
    }

    public static void status() {
        listarPedidos();
        int indice = Integer.parseInt(IO.readln("Escolha o pedido: "));
        Pedido pedido = pedidos.get(indice);
        pedido.getStatus().alterarStatus(pedido);
    }

    public static void formaPagamento() {
        listarPedidos();
        int indice = Integer.parseInt(IO.readln("Escolha o pedido para pagamento: "));
        Pedido pedido = pedidos.get(indice);

        System.out.println("~~~~ FORMAS DE PAGAMENTO ~~~~");
        System.out.println("1 - Dinheiro");
        System.out.println("2 - Cartão");
        System.out.println("3 - Pix");
        System.out.println("4 - Vale-alimentação");
        int opcao = Integer.parseInt(IO.readln("Escolha a forma de pagamento: "));
        FormaPagamento pagamento;

        switch (opcao) {
            case 1:
                pagamento = new Dinheiro();
                pedido.setFormaPagamento("Dinheiro");
                break;
            case 2:
                pagamento = new Cartao();
                pedido.setFormaPagamento("Cartão");
                break;
            case 3:
                pagamento = new Pix();
                pedido.setFormaPagamento("Pix");
                break;
            case 4:
                pagamento = new ValeAlimentacao();
                pedido.setFormaPagamento("Vale-alimentação");
                break;
            default:
                System.out.println("Opção inválida");
                return;
        }
        pagamento.pagar(pedido);
    }
}
