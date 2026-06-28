package StrategyFormaPagamento;

import Classes.Pedido;

public class ValeAlimentacao implements FormaPagamento{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento feito por vale-alimentação");
    }
}
