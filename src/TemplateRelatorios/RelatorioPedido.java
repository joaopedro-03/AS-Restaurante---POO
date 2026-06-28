package TemplateRelatorios;

import Menu.MenuPedido;


public class RelatorioPedido extends Relatorio{
    @Override
    public void corpo() {
        System.out.println("----- RELATORIO DOS PEDIDOS -----");
        for (int i = 0; i < MenuPedido.pedidos.size(); i++) {
            System.out.println(MenuPedido.pedidos.get(i));
        }
    }
}
