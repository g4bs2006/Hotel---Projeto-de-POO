package modelo;

public class Reserva {
    private final Hospede hospede;
    private final Salas sala;
    private final String data;
    private final int dias;
    private final int qtdPessoas;
    private final RegistroEstadia registro;

    private static final String PENDENTE = "PENDENTE";
    private static final String ATIVA = "ATIVA (CHECK-IN REALIZADO)";
    private static final String FINALIZADA = "FINALIZADA (CHECK-OUT REALIZADO)";

    public static class RegistroEstadia {
        private String status;

        private RegistroEstadia() {
            this.status = PENDENTE;
        }

        public String getStatus() {
            return status;
        }
    }

    public Reserva(Hospede hospede, Salas sala, String data, int dias, int qtdPessoas) {
        this.hospede = hospede;
        this.sala = sala;
        this.data = data;
        this.dias = dias;
        this.qtdPessoas = qtdPessoas;
        this.registro = new RegistroEstadia();
    }

    public void processarReserva() {
        this.registro.status = ATIVA;
    }

    public void encerrarReserva() {
        this.registro.status = FINALIZADA;
    }

    public boolean isPendente() {
        return PENDENTE.equals(registro.status);
    }

    public boolean isAtiva() {
        return ATIVA.equals(registro.status);
    }

    public void exibirReserva() {
        System.out.printf("Reserva -> Hóspede: %s | Sala: %s #%d | Data: %s | Dias: %d | Pessoas: %d | Status: %s%n",
                hospede.getNome(), sala.getClass().getSimpleName(), sala.getNumero(),
                data, dias, qtdPessoas, registro.getStatus());
    }

    public Hospede getHospede() {
        return hospede;
    }

    public Salas getSala() {
        return sala;
    }

    public String getData() {
        return data;
    }

    public int getDias() {
        return dias;
    }

    public int getQtdPessoas() {
        return qtdPessoas;
    }

    public String getStatus() {
        return registro.getStatus();
    }
}