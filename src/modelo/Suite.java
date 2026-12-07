package modelo;

import servicos.Servicos;

public class Suite extends Salas implements Servicos {

    public Suite(int numero, int capacidade, double precoDiaria) {
        super(numero, capacidade, precoDiaria);
    }

    @Override
    public double calculaPreco(int dias) {
        return (precoDiaria * dias) * 1.10;
    }

    @Override
    public boolean cafeDaManha() {
        System.out.println("[SERVIÇO VIP] Café da manhã completo servido na Suíte #" + numero + ".");
        return true;
    }

    @Override
    public boolean lavanderia() {
        System.out.println("[SERVIÇO VIP] Lavanderia expressa incluída para a Suíte #" + numero + ".");
        return true;
    }
}