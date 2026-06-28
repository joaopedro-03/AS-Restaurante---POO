package StateStatus;

import Classes.Pedido;

public class StatusPreparo implements Status{
    @Override
    public void alterarStatus(Pedido pedido) {
        System.out.println("Seu pedido está sendo preparado");
        pedido.setStatus(new StatusSaiuEntrega());
    }
}
