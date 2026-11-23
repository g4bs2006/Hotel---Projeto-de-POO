package modelo;

import padroes.ObserverLimpeza;

public class Camareiro extends Funcionario implements ObserverLimpeza {

    public Camareiro(String nome, String cpf, String telefone, String email,
                     String matricula, double salario, String turno) {
        super(nome, cpf, telefone, email, matricula, salario, turno);
    }

    public void limpaSala(Salas sala) {
        if (sala == null) return;
        if (sala.limpa()) {
            System.out.println("[LIMPEZA] Camareiro(a) " + nome + " higienizou a sala " + sala.getNumero() + ".");
        } else {
            System.out.println("[LIMPEZA] Não foi possível limpar a sala " + sala.getNumero() + " (sala ocupada ou já limpa).");
        }
    }

    @Override
    public void notificarNecessidadeLimpeza(Salas sala) {
        System.out.println("[EVENTO OBSERVER -> CAMAREIRO " + nome + "] Alerta: Sala " +
                sala.getNumero() + " (" + sala.getClass().getSimpleName() + ") foi desocupada e aguarda limpeza!");
    }
}