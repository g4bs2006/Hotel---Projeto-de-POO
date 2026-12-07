package padroes;

import modelo.Salas;

public interface ObserverLimpeza {
    void notificarNecessidadeLimpeza(Salas sala);
}