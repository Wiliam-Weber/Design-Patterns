package strategies;

public class BronzeStrategy implements ICalculoPontosStrategy {
    @Override
    public int calcularPontos(double valorCompra) {
        return (int) valorCompra; // 1 ponto por real
    }

    @Override
    public String getNomeTier() {
        return "Bronze";
    }
}
