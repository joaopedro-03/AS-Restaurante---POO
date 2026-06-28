package StrategyDesconto;

public class Desconto15 implements Desconto {
    @Override
    public double calcularDesconto(double valor) {
        if (valor >= 200) {
            return valor * 0.85;
        } else {
            System.out.println("Desconto disponivel somente para pedidos acima de R$200,00 ");
            return valor;
        }
    }
}
