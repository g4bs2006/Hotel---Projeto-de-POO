package modelo;

import excecoes.ReservaInvalidaException;
import excecoes.SalaIndisponivelException;

public class Recepcionista extends Funcionario {

    public Recepcionista(String nome, String cpf, String telefone, String email,
                         String matricula, double salario, String turno) {
        super(nome, cpf, telefone, email, matricula, salario, turno);
    }

    public void checkIn(Reserva reserva)
            throws SalaIndisponivelException, ReservaInvalidaException {
        if (reserva == null || reserva.getHospede() == null || reserva.getSala() == null) {
            throw new ReservaInvalidaException("Reserva incompleta: hóspede ou sala não informados.");
        }
        if (!reserva.isPendente()) {
            throw new ReservaInvalidaException("Reserva não está pendente (status: " + reserva.getStatus() + ").");
        }
        if (reserva.getDias() <= 0 || reserva.getQtdPessoas() <= 0) {
            throw new ReservaInvalidaException("Quantidade de dias ou de pessoas inválida para check-in.");
        }

        Salas sala = reserva.getSala();
        if (reserva.getQtdPessoas() > sala.getCapacidade()) {
            throw new ReservaInvalidaException(
                "Capacidade excedida: a sala " + sala.getNumero() + " comporta no máximo " +
                sala.getCapacidade() + " pessoas (solicitado: " + reserva.getQtdPessoas() + ")."
            );
        }

        if (!sala.ocupa()) {
            throw new SalaIndisponivelException(
                "Sala " + sala.getNumero() + " indisponível (ocupada = " + sala.isOcupado() +
                ", limpa = " + sala.isLimpo() + ")."
            );
        }

        reserva.processarReserva();
        reserva.getHospede().registrarReserva(reserva);
        System.out.println("[CHECK-IN] Realizado por " + nome + " para o hóspede " +
                reserva.getHospede().getNome() + " na sala " + sala.getNumero() + ".");
    }

    public void checkOut(Reserva reserva) throws ReservaInvalidaException {
        if (reserva == null || reserva.getSala() == null) {
            throw new ReservaInvalidaException("Reserva inválida para check-out.");
        }

        Salas sala = reserva.getSala();
        if (!reserva.isAtiva()) {
            throw new ReservaInvalidaException("Reserva da sala " + sala.getNumero() +
                    " não está ativa (status: " + reserva.getStatus() + ").");
        }

        double valorTotal = sala.calculaPreco(reserva.getDias());
        reserva.encerrarReserva();

        System.out.printf("[CHECK-OUT] Realizado por %s | Sala %d liberada | Total a pagar: R$ %.2f%n",
                nome, sala.getNumero(), valorTotal);
        sala.desocupar();
    }
}