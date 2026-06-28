package StrategyFormaPagamento;

import Classes.Pedido;

public interface FormaPagamento {
    void pagar(Pedido pedido);

}
