package modelo;

public abstract class Funcionario extends Pessoa {
    protected String matricula;
    protected double salario;
    protected String turno;
    protected boolean emFerias;

    public Funcionario(String nome, String cpf, String telefone, String email,
                       String matricula, double salario, String turno) {
        super(nome, cpf, telefone, email);
        this.matricula = matricula;
        this.salario = salario;
        this.turno = turno;
        this.emFerias = false;
    }

    public void baterPonto() {
        System.out.println("[PONTO] Funcionário(a) " + nome + " (Matrícula: " + matricula + ") registrou ponto no turno " + turno + ".");
    }

    public void exibirDados() {
        System.out.println("Funcionário: " + nome + " | Matrícula: " + matricula +
                " | Cargo: " + this.getClass().getSimpleName() +
                " | Turno: " + turno + " | Em férias: " + (emFerias ? "Sim" : "Não"));
    }

    public void solicitarFerias() {
        if (!emFerias) {
            emFerias = true;
            System.out.println("[FÉRIAS] Solicitação aprovada para " + nome + ".");
        } else {
            System.out.println("[FÉRIAS] " + nome + " já está em período de férias.");
        }
    }

    public String getMatricula() {
        return matricula;
    }

    public double getSalario() {
        return salario;
    }

    public String getTurno() {
        return turno;
    }

    public boolean isEmFerias() {
        return emFerias;
    }
}