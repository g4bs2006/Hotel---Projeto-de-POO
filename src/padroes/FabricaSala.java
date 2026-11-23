package padroes;

import modelo.QuartoSimples;
import modelo.SalaoFesta;
import modelo.Salas;
import modelo.Suite;

public class FabricaSala extends Fabrica {

    @Override
    public Salas criarSala(TipoSala tipo, int numero) {
        switch (tipo) {
            case QUARTO_SIMPLES:
                return new QuartoSimples(numero, 2, 180.0);
            case SUITE:
                return new Suite(numero, 4, 350.0);
            case SALAO_FESTA:
                return new SalaoFesta(numero, 80, 1200.0, 250.0);
            default:
                throw new IllegalArgumentException("Tipo de sala inválido: " + tipo);
        }
    }
}