package app;

import excecoes.ReservaInvalidaException;
import excecoes.SalaIndisponivelException;
import modelo.*;
import padroes.Fabrica;
import padroes.FabricaSala;
import servicos.Servicos;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nomeHotel = "POO PALACE HOTEL";
        System.out.println("========= SEJA BEM-VINDO AO " + nomeHotel + " =========\n");

        List<Funcionario> funcionarios = new ArrayList<>();
        List<Salas> salas = new ArrayList<>();
        List<Reserva> reservas = new ArrayList<>();

        Recepcionista recepcionista = new Recepcionista(
                "Marília", "111.111.111-11", "(62) 99999-0001", "ana@hotel.com",
                "REC-01", 2800.0, "Manhã");
        Recepcionista recepcionista2 = new Recepcionista(
                "Renato", "444.444.444-44", "(62) 99999-0004", "renato@hotel.com",
                "REC-02", 2800.0, "Tarde");
        Camareiro camareiro = new Camareiro(
                "Carlos Eduardo", "222.222.222-22", "(62) 99999-0002", "carlos@hotel.com",
                "CAM-01", 2200.0, "Integral");
        Gerente gerente = new Gerente(
                "Mariana Silva", "333.333.333-33", "(62) 99999-0003", "mariana@hotel.com",
                "GER-01", 6500.0, "Comercial");

        funcionarios.add(recepcionista);
        funcionarios.add(recepcionista2);
        funcionarios.add(camareiro);
        funcionarios.add(gerente);

        System.out.println("================= REGISTRO DO PONTO ==================");
        for (Funcionario f : funcionarios) {
            f.baterPonto();
        }
        System.out.println();

        recepcionista2.solicitarFerias();
        recepcionista2.exibirDados();
        System.out.println();

        Fabrica fabricaSalas = new FabricaSala();

        Salas quarto101 = fabricaSalas.criarSala(Fabrica.TipoSala.QUARTO_SIMPLES, 101);
        Salas suite201 = fabricaSalas.criarSala(Fabrica.TipoSala.SUITE, 201);
        Salas salao301 = fabricaSalas.criarSala(Fabrica.TipoSala.SALAO_FESTA, 301);

        salas.add(quarto101);
        salas.add(suite201);
        salas.add(salao301);

        quarto101.adicionarObservador(camareiro);
        suite201.adicionarObservador(camareiro);
        salao301.adicionarObservador(camareiro);

        Hospede hospede1 = new Hospede("João Pedro", "444.444.444-44", "(62) 98888-1111", "joao@email.com");
        Hospede hospede2 = new Hospede("Beatriz Lima", "555.555.555-55", "(62) 98888-2222", "bia@email.com");
        List<Hospede> hospedes = List.of(hospede1, hospede2);

        try {
            Reserva r1 = hospede1.solicitarReserva(suite201, "22/11/2026", 3, 2);
            reservas.add(r1);
            recepcionista.checkIn(r1);

            if (suite201 instanceof Servicos) {
                Servicos servicoSuite = (Servicos) suite201;
                servicoSuite.cafeDaManha();
                servicoSuite.lavanderia();
            }

            System.out.println();

            try {
                System.out.println("------ Tentativa de reserva em sala já ocupada ------");
                Reserva rInvalida = hospede2.solicitarReserva(suite201, "23/11/2026", 2, 2);
                recepcionista.checkIn(rInvalida);
            } catch (SalaIndisponivelException e) {
                System.out.println("[EXCEÇÃO CAPTURADA] " + e.getMessage() + "\n");
            }

            try {
                System.out.println("------------ Testando capacidade excedida ------------");
                Reserva rLotada = hospede2.solicitarReserva(quarto101, "23/11/2026", 2, 5);
                recepcionista.checkIn(rLotada);
            } catch (ReservaInvalidaException e) {
                System.out.println("[EXCEÇÃO CAPTURADA] " + e.getMessage());
            }

            System.out.println();

            recepcionista.checkOut(r1);
            System.out.println();

            try {
                System.out.println("---- Testando check-in em sala aguardando limpeza ----");
                Reserva rAntesLimpeza = hospede2.solicitarReserva(suite201, "25/11/2026", 1, 2);
                recepcionista.checkIn(rAntesLimpeza);
            } catch (SalaIndisponivelException e) {
                System.out.println("[EXCEÇÃO CAPTURADA] " + e.getMessage());
            }

            camareiro.limpaSala(suite201);
            Reserva r2 = hospede2.solicitarReserva(suite201, "25/11/2026", 1, 2);
            reservas.add(r2);
            recepcionista.checkIn(r2);

        } catch (SalaIndisponivelException | ReservaInvalidaException erro) {
            System.err.println("Erro operacional: " + erro.getMessage());
        }

        System.out.println();
        gerente.consultar(salas, reservas);
        System.out.println();
        hospede1.exibirHistorico();

        menuConsulta(funcionarios, salas, reservas, hospedes, gerente);
    }

    private static void menuConsulta(List<Funcionario> funcionarios, List<Salas> salas, List<Reserva> reservas,
                                     List<Hospede> hospedes, Gerente gerente) {
        Scanner entrada = new Scanner(System.in);
        while (true) {
            System.out.println("\n================ MENU DE CONSULTA ================");
            System.out.println("1 - Funcionários");
            System.out.println("2 - Salas");
            System.out.println("3 - Reservas");
            System.out.println("4 - Hóspedes");
            System.out.println("5 - Histórico de um hóspede");
            System.out.println("6 - Relatório gerencial");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            if (!entrada.hasNextLine()) return; 
            System.out.println();

            switch (entrada.nextLine().trim()) {
                case "1" -> funcionarios.forEach(Funcionario::exibirDados);
                case "2" -> salas.forEach(System.out::println);
                case "3" -> reservas.forEach(Reserva::exibirReserva);
                case "4" -> hospedes.forEach(h -> System.out.println(
                        h.getNome() + " | CPF: " + h.getCpf() + " | Tel: " + h.getTelefone() + " | E-mail: " + h.getEmail()));
                case "5" -> {
                    for (int i = 0; i < hospedes.size(); i++) {
                        System.out.println((i + 1) + " - " + hospedes.get(i).getNome());
                    }
                    System.out.print("Número do hóspede: ");
                    if (!entrada.hasNextLine()) return;
                    try {
                        hospedes.get(Integer.parseInt(entrada.nextLine().trim()) - 1).exibirHistorico();
                    } catch (NumberFormatException | IndexOutOfBoundsException e) {
                        System.out.println("Hóspede inválido.");
                    }
                }
                case "6" -> gerente.consultar(salas, reservas);
                case "0" -> {
                    System.out.println("Encerrando. Até logo!");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}