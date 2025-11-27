package domain;
import strategies.ICalculoPontosStrategy;
import strategies.BronzeStrategy;
import strategies.PrataStrategy;
import observers.IClienteObserver;
import infra.Logger;
import decorators.BonusFeriadoDecorator; 

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private int saldoPontos;
    private ICalculoPontosStrategy strategyAtual; 
    private List<IClienteObserver> observers; 

    public Cliente(String nome) {
        this.nome = nome;
        this.saldoPontos = 0;
        this.strategyAtual = new BronzeStrategy(); 
        this.observers = new ArrayList<>();
    }

    public void adicionarObserver(IClienteObserver obs) {
        observers.add(obs);
    }

    private void notificarObservers(String mensagem) {
        for (IClienteObserver obs : observers) {
            obs.atualizar(mensagem);
        }
    }

    public void realizarCompra(double valor) {
        int pontosGanhos = strategyAtual.calcularPontos(valor);
        this.saldoPontos += pontosGanhos;
        
        Logger.getInstance().log("Cliente " + nome + " comprou R$" + valor + " e ganhou " + pontosGanhos + " pontos.");
        verificarUpgradeTier();
    }


    public void ativarBonusFeriado() {
        this.strategyAtual = new BonusFeriadoDecorator(this.strategyAtual);
        Logger.getInstance().log("Bônus de Feriado Ativado!");
    }
 

    private void verificarUpgradeTier() {
        if (this.saldoPontos > 1000 && this.strategyAtual instanceof BronzeStrategy) {
            this.strategyAtual = new PrataStrategy(); 
            notificarObservers("Parabéns " + nome + "! Você subiu para o nível PRATA!");
        }
    }

    public int getSaldoPontos() { return saldoPontos; }
    public String getTierAtual() { return strategyAtual.getNomeTier(); }
    public String getNome() {
        return nome;
    }
}