package StrategyDesconto;

public class Desconto5 implements Desconto {
    @Override
    public double calcularDesconto(double valor) {
        return valor * 0.95;
    }
}
