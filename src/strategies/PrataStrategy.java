package strategies;

public class PrataStrategy implements ICalculoPontosStrategy {
    @Override
    public int calcularPontos(double valorCompra) {
        return (int) (valorCompra * 2); // 2 pontos por real
    }

    @Override
    public String getNomeTier() {
        return "Prata";
    }
}
