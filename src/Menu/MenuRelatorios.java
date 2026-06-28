package Menu;

import TemplateRelatorios.Relatorio;
import TemplateRelatorios.RelatorioCliente;
import TemplateRelatorios.RelatorioPedido;
import TemplateRelatorios.RelatorioProduto;

public class MenuRelatorios {

    public static void serviceRelatorio() {
        System.out.println("~~~~ RELATÓRIOS ~~~~");
        System.out.println("1 - Clientes");
        System.out.println("2 - Produtos");
        System.out.println("3 - Pedidos");
        int opcao = Integer.parseInt(IO.readln("Escolha o relatório desejado: "));
        Relatorio relatorio;

        switch (opcao){
            case 1:
                relatorio = new RelatorioCliente();
                break;
            case 2:
                relatorio = new RelatorioProduto();
                break;
            case 3:
                relatorio = new RelatorioPedido();
                break;
            default:
                System.out.println("Opção inválida");
                return;
        }
        relatorio.gerarRelatorio();
    }
}
