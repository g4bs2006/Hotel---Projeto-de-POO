package padroes;

import modelo.Salas;

public abstract class Fabrica {

    public enum TipoSala {
        QUARTO_SIMPLES,
        SUITE,
        SALAO_FESTA
    }

    public abstract Salas criarSala(TipoSala tipo, int numero);
}