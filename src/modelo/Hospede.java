package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hospede extends Pessoa {
    private final List<Reserva> historicoReservas;

    public Hospede(String nome, String cpf, String telefone, String email) {
        super(nome, cpf, telefone, email);
        this.historicoReservas = new ArrayList<>();
    }

    public Reserva solicitarReserva(Salas sala, String data, int dias, int qtdPessoas) {
        return new Reserva(this, sala, data, dias, qtdPessoas);
    }

    // Chamado pela Recepcionista só após check-in válido, para o histórico não guardar reservas recusadas.
    void registrarReserva(Reserva reserva) {
        historicoReservas.add(reserva);
    }

    public void exibirHistorico() {
        System.out.println("=== Histórico de Reservas de " + nome + " ===");
        if (historicoReservas.isEmpty()) {
            System.out.println("Nenhuma reserva registrada.");
            return;
        }
        for (Reserva r : historicoReservas) {
            r.exibirReserva();
        }
    }

    public List<Reserva> getHistoricoReservas() {
        return Collections.unmodifiableList(historicoReservas);
    }
}