package StateStatus;

import Classes.Pedido;

public class StatusSaiuEntrega implements Status{
    @Override
    public void alterarStatus(Pedido pedido) {
        System.out.println("Seu pedido saiu para entrega");
        pedido.setStatus(new StatusEntregue());
    }
}
