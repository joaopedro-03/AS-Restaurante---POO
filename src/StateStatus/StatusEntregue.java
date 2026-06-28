package StateStatus;

import Classes.Pedido;

public class StatusEntregue implements Status{
    @Override
    public void alterarStatus(Pedido pedido) {
        System.out.println("Seu pedido foi entregue ^-^");
    }
}
