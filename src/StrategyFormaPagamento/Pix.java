package StrategyFormaPagamento;

import Classes.Pedido;

public class Pix implements FormaPagamento{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento feito por Pix");
    }
}
