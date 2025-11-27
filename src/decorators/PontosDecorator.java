package decorators;

import strategies.ICalculoPontosStrategy;

public abstract class PontosDecorator implements ICalculoPontosStrategy {
    protected ICalculoPontosStrategy strategyDecorada;

    public PontosDecorator(ICalculoPontosStrategy strategy) {
        this.strategyDecorada = strategy;
    }

    @Override
    public int calcularPontos(double valorCompra) {
        return strategyDecorada.calcularPontos(valorCompra);
    }

    @Override
    public String getNomeTier() {
        return strategyDecorada.getNomeTier();
    }
}

