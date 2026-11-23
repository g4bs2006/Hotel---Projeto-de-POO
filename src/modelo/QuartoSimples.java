package modelo;

import servicos.Servicos;

public class QuartoSimples extends Salas implements Servicos {

    public QuartoSimples(int numero, int capacidade, double precoDiaria) {
        super(numero, capacidade, precoDiaria);
    }

    @Override
    public double calculaPreco(int dias) {
        return precoDiaria * dias;
    }

    @Override
    public boolean cafeDaManha() {
        System.out.println("[SERVIÇO] Café da manhã padrão servido no Quarto Simples #" + numero + ".");
        return true;
    }

    @Override
    public boolean lavanderia() {
        System.out.println("[SERVIÇO] Coleta de lavanderia solicitada pelo Quarto Simples #" + numero + ".");
        return true;
    }
}