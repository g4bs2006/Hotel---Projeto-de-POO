# Hotel POO Palace

Projeto acadêmico de Programação Orientada a Objetos em Java que simula a operação básica de um hotel: funcionários, hóspedes, salas, reservas, check-in, check-out e limpeza.

## Como executar

Requisito: JDK 17 ou superior.

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp out app.Main
```

No Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java "-Dstdout.encoding=UTF-8" -cp out app.Main
```

## Estrutura

```
src/
  app/        Main.java: roteiro de demonstração do sistema
  modelo/     Pessoa, Funcionario, Recepcionista, Camareiro, Gerente, Hospede,
              Salas, QuartoSimples, Suite, SalaoFesta, Reserva
  padroes/    Fabrica, FabricaSala (Factory Method), ObserverLimpeza (Observer)
  servicos/   Servicos: interface de café da manhã e lavanderia
  excecoes/   ReservaInvalidaException, SalaIndisponivelException
```

## Conceitos de POO aplicados

* **Herança:** `Pessoa` é a base de `Hospede` e `Funcionario`; `Funcionario` é a base de `Recepcionista`, `Camareiro` e `Gerente`; `Salas` é a base de `QuartoSimples`, `Suite` e `SalaoFesta`.
* **Classes abstratas e polimorfismo:** cada tipo de sala implementa `calculaPreco` à sua maneira (a suíte cobra 10% a mais e o salão de festas soma uma taxa de limpeza).
* **Interfaces:** `Servicos` é implementada pelo quarto simples e pela suíte.
* **Encapsulamento:** atributos protegidos ou privados com getters; o status da reserva fica na classe interna `Reserva.RegistroEstadia`.
* **Exceções personalizadas:** regras de negócio violadas geram `ReservaInvalidaException` ou `SalaIndisponivelException`.

## Padrões de projeto

* **Factory Method:** `FabricaSala` cria as salas a partir do enum `TipoSala`, já com capacidade e diária padrão.

| Tipo | Capacidade | Diária | Regra de preço |
|------|-----------|--------|----------------|
| Quarto Simples | 2 | R$ 180,00 | diária x dias |
| Suíte | 4 | R$ 350,00 | diária x dias + 10% |
| Salão de Festa | 80 | R$ 1.200,00 | diária x dias + R$ 250,00 de limpeza |

* **Observer:** o `Camareiro` se inscreve nas salas e é avisado sempre que uma sala é desocupada e precisa de limpeza.

## Fluxo de uma reserva

1. O hóspede solicita uma reserva (`Hospede.solicitarReserva`). Ela nasce com status `PENDENTE`.
2. A recepcionista faz o check-in, validando:
   * dados completos (hóspede e sala);
   * reserva ainda pendente;
   * dias e quantidade de pessoas maiores que zero;
   * capacidade da sala;
   * sala livre e limpa.
3. Com o check-in aprovado, a reserva passa a `ATIVA` e entra no histórico do hóspede.
4. No check-out, só reservas ativas são aceitas. O valor total é calculado, a reserva passa a `FINALIZADA` e a sala fica desocupada e suja.
5. A sala avisa o camareiro (Observer). Enquanto ela não for limpa, um novo check-in é recusado.
6. Depois da limpeza (`Camareiro.limpaSala`), a sala volta a aceitar hóspedes.
7. O gerente pode consultar um relatório com salas ocupadas, salas aguardando limpeza e total de reservas.
