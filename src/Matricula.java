public class Matricula {

    private final String aluno;
    private final String disciplina;
    private MatriculaState state;

    public Matricula(String aluno, String disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.state = new AguardandoState(); // estado inicial
    }

    public void matricular() { state.matricular(this); }
    public void aprovar()    { state.aprovar(this);    }
    public void reprovar()   { state.reprovar(this);   }
    public void trancar()    { state.trancar(this);    }

    public void setState(MatriculaState newState) {
        this.state = newState;
    }

    public void exibirStatus() {
        System.out.printf("  [%s | %s] → Status: %s%n", aluno, disciplina, state.getStatus());
    }
}