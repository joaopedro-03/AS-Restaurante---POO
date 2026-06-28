package TemplateRelatorios;

import Menu.MenuProduto;

public class RelatorioProduto extends Relatorio{
    @Override
    public void corpo(){
        System.out.println("----- RELATORIO DOS PRODUTOS -----");
        for (int i = 0; i < MenuProduto.produtos.size(); i++) {
            MenuProduto.produtos.get(i);
        }
    }
}
