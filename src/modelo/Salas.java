package modelo;

import padroes.ObserverLimpeza;
import java.util.ArrayList;
import java.util.List;

public abstract class Salas {
    protected int numero;
    protected int capacidade;
    protected double precoDiaria;
    protected boolean ocupado;
    protected boolean limpo;
    private final List<ObserverLimpeza> observadores;

    public Salas(int numero, int capacidade, double precoDiaria) {
        this.numero = numero;
        this.capacidade = capacidade;
        this.precoDiaria = precoDiaria;
        this.ocupado = false;
        this.limpo = true;
        this.observadores = new ArrayList<>();
    }

    public void adicionarObservador(ObserverLimpeza observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    private void notificarObservadores() {
        for (ObserverLimpeza obs : observadores) {
            obs.notificarNecessidadeLimpeza(this);
        }
    }

    public boolean ocupa() {
        if (!ocupado && limpo) {
            this.ocupado = true;
            return true;
        }
        return false;
    }

    public void desocupar() {
        if (this.ocupado) {
            this.ocupado = false;
            this.limpo = false;
            notificarObservadores();
        }
    }

    public boolean limpa() {
        if (!ocupado && !limpo) {
            this.limpo = true;
            return true;
        }
        return false;
    }

    public abstract double calculaPreco(int dias);

    public int getNumero() {
        return numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public boolean isLimpo() {
        return limpo;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " #" + numero +
                " (Cap: " + capacidade + ", Diária: R$ " + String.format("%.2f", precoDiaria) +
                ", Ocupado: " + ocupado + ", Limpo: " + limpo + ")";
    }
}