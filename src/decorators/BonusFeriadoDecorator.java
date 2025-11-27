package decorators;

import strategies.ICalculoPontosStrategy;

public class BonusFeriadoDecorator extends PontosDecorator {

    public BonusFeriadoDecorator(ICalculoPontosStrategy strategy) {
        super(strategy);
    }

    @Override
    public int calcularPontos(double valorCompra) {
        int pontosBase = super.calcularPontos(valorCompra);
        return pontosBase * 2; // Multiplica pontos por 2 no feriado
    }

    @Override
    public String getNomeTier() {
        return super.getNomeTier() + " + Bônus Feriado";
    }
}



