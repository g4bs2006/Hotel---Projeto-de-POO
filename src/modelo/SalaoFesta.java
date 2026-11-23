package modelo;

public class SalaoFesta extends Salas {
    private double taxaLimpeza;

    public SalaoFesta(int numero, int capacidade, double precoDiaria, double taxaLimpeza) {
        super(numero, capacidade, precoDiaria);
        this.taxaLimpeza = taxaLimpeza;
    }

    @Override
    public double calculaPreco(int dias) {
        return (precoDiaria * dias) + taxaLimpeza;
    }

    public double getTaxaLimpeza() {
        return taxaLimpeza;
    }
}