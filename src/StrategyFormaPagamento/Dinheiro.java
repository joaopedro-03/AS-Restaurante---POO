package StrategyFormaPagamento;

import Classes.Pedido;

public class Dinheiro implements FormaPagamento{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento feito em dinheiro");
    }
}
