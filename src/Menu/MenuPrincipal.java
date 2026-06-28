package Menu;



public class MenuPrincipal {
    public void inicio() {
        int opcao = 0;
        do {
            System.out.println(" ----- XIS DO JOTA -----");
            System.out.println("1 - Adicionar Cliente");
            System.out.println("2 - Adicionar Produto");
            System.out.println("3 - Realizar Pedido");
            System.out.println("4 - Relatórios");
            System.out.println("0 - Sair");
            opcao = Integer.parseInt(IO.readln("Opção Desejada: "));

            switch (opcao) {
                case 1:
                    cliente();
                    break;
                case 2:
                    produto();
                    break;
                case 3:
                    pedido();
                    break;
                case 4:
                    relatorios();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
    public void cliente() {
        MenuCliente.serviceCliente();
    }

    public void produto() {
        MenuProduto.serviceProduto();
    }

    public void pedido() {
        MenuPedido.servicePedido();
    }

    public void relatorios() {
        MenuRelatorios.serviceRelatorio();
    }

}
