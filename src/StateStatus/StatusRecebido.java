package StateStatus;

import Classes.Pedido;

public class StatusRecebido implements Status {
    @Override
    public void alterarStatus(Pedido pedido) {
        System.out.println("Pedido recebido!");
        pedido.setStatus(new StatusPreparo());
    }
}
