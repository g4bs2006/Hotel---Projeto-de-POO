package app;

import excecoes.ReservaInvalidaException;
import excecoes.SalaIndisponivelException;
import modelo.*;
import padroes.Fabrica;
import padroes.FabricaSala;
import servicos.Servicos;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String nomeHotel = "Hotel POO Palace";
        System.out.println("=== Bem-vindo ao " + nomeHotel + " ===\n");

        List<Funcionario> funcionarios = new ArrayList<>();
        List<Salas> salas = new ArrayList<>();
        List<Reserva> reservas = new ArrayList<>();

        // 1. Criando funcionários (Herança e Polimorfismo)
        Recepcionista recepcionista = new Recepcionista(
                "Ana Clara", "111.111.111-11", "(62) 99999-0001", "ana@hotel.com",
                "REC-01", 2800.0, "Manhã");
        Camareiro camareiro = new Camareiro(
                "Carlos Eduardo", "222.222.222-22", "(62) 99999-0002", "carlos@hotel.com",
                "CAM-01", 2200.0, "Integral");
        Gerente gerente = new Gerente(
                "Mariana Silva", "333.333.333-33", "(62) 99999-0003", "mariana@hotel.com",
                "GER-01", 6500.0, "Comercial");

        funcionarios.add(recepcionista);
        funcionarios.add(camareiro);
        funcionarios.add(gerente);

        for (Funcionario f : funcionarios) {
            f.baterPonto();
        }
        System.out.println();

        // 2. Factory Method: criando salas e registrando o Observer (Camareiro)
        Fabrica fabricaSalas = new FabricaSala();

        Salas quarto101 = fabricaSalas.criarSala(Fabrica.TipoSala.QUARTO_SIMPLES, 101);
        Salas suite201 = fabricaSalas.criarSala(Fabrica.TipoSala.SUITE, 201);
        Salas salao301 = fabricaSalas.criarSala(Fabrica.TipoSala.SALAO_FESTA, 301);

        quarto101.adicionarObservador(camareiro);
        suite201.adicionarObservador(camareiro);
        salao301.adicionarObservador(camareiro);

        salas.add(quarto101);
        salas.add(suite201);
        salas.add(salao301);

        // 3. Cadastro de hóspedes e reservas
        Hospede hospede1 = new Hospede("João Pedro", "444.444.444-44", "(62) 98888-1111", "joao@email.com");
        Hospede hospede2 = new Hospede("Beatriz Lima", "555.555.555-55", "(62) 98888-2222", "bia@email.com");

        // 4. Demonstração de fluxo normal + Interface Servicos + Observer + Exceções
        try {
            Reserva r1 = hospede1.solicitarReserva(suite201, "22/11/2026", 3, 2);
            reservas.add(r1);
            recepcionista.checkIn(r1);

            // Uso polimórfico da interface Servicos
            if (suite201 instanceof Servicos) {
                Servicos servicoSuite = (Servicos) suite201;
                servicoSuite.cafeDaManha();
                servicoSuite.lavanderia();
            }

            System.out.println();

            // Teste de Exceção 1: tentar reservar a mesma suíte ocupada
            try {
                System.out.println("--- Testando reserva em sala já ocupada ---");
                Reserva rInvalida = hospede2.solicitarReserva(suite201, "23/11/2026", 2, 2);
                recepcionista.checkIn(rInvalida);
            } catch (SalaIndisponivelException e) {
                System.out.println("[EXCEÇÃO CAPTURADA] " + e.getMessage());
            }

            // Teste de Exceção 2: exceder capacidade do Quarto Simples (capacidade 2)
            try {
                System.out.println("--- Testando capacidade excedida ---");
                Reserva rLotada = hospede2.solicitarReserva(quarto101, "23/11/2026", 2, 5);
                recepcionista.checkIn(rLotada);
            } catch (ReservaInvalidaException e) {
                System.out.println("[EXCEÇÃO CAPTURADA] " + e.getMessage());
            }

            System.out.println();

            // Check-out dispara o Observer para o Camareiro
            recepcionista.checkOut(r1);

            // Tentativa de novo check-in antes da limpeza
            try {
                System.out.println("--- Testando check-in em sala aguardando limpeza ---");
                Reserva rAntesLimpeza = hospede2.solicitarReserva(suite201, "25/11/2026", 1, 2);
                recepcionista.checkIn(rAntesLimpeza);
            } catch (SalaIndisponivelException e) {
                System.out.println("[EXCEÇÃO CAPTURADA] " + e.getMessage());
            }

            // Camareiro limpa a sala e libera para o próximo hóspede
            camareiro.limpaSala(suite201);
            Reserva r2 = hospede2.solicitarReserva(suite201, "25/11/2026", 1, 2);
            reservas.add(r2);
            recepcionista.checkIn(r2);

        } catch (SalaIndisponivelException | ReservaInvalidaException e) {
            System.err.println("Erro operacional: " + e.getMessage());
        }

        System.out.println();
        gerente.consultar(salas, reservas);
        System.out.println();
        hospede1.exibirHistorico();
    }
}