package TemplateRelatorios;

import Menu.MenuCliente;

public class RelatorioCliente extends Relatorio{

    @Override
    public void corpo() {
        System.out.println("----- RELATORIO DOS CLIENTES -----");
        for (int i = 0; i < MenuCliente.clientes.size(); i++) {
            System.out.println(MenuCliente.clientes.get(i));
        }
    }

}
