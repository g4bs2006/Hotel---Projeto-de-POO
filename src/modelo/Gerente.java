package modelo;

import java.util.List;

public class Gerente extends Funcionario {
    private boolean emReuniao;

    public Gerente(String nome, String cpf, String telefone, String email,
                   String matricula, double salario, String turno) {
        super(nome, cpf, telefone, email, matricula, salario, turno);
        this.emReuniao = false;
    }

    public boolean reuniao() {
        this.emReuniao = !this.emReuniao;
        System.out.println("[GERÊNCIA] " + nome + (emReuniao ? " entrou em reunião." : " saiu da reunião."));
        return this.emReuniao;
    }

    public void consultar(List<Salas> salas, List<Reserva> reservas) {
        System.out.println("========= RELATÓRIO GERENCIAL (" + nome + ") =========");
        long ocupadas = salas.stream().filter(Salas::isOcupado).count();
        long sujas = salas.stream().filter(s -> !s.isLimpo()).count();
        System.out.println("Total de salas: " + salas.size() + " | Ocupadas: " + ocupadas + " | Aguardando limpeza: " + sujas);
        System.out.println("Total de reservas registradas: " + reservas.size());
    }

    public boolean isEmReuniao() {
        return emReuniao;
    }
}