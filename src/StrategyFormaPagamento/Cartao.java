package StrategyFormaPagamento;

import Classes.Pedido;

public class Cartao implements FormaPagamento{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado com cartão");
    }
}
