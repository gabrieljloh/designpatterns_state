import java.util.ArrayList;
import java.util.List;

public class Matricula {

    private final String aluno;
    private final String disciplina;
    private MatriculaState state;
    private final List<MatriculaObserver> observers = new ArrayList<>();

    public Matricula(String aluno, String disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.state = new AguardandoState();
    }

    public void addObserver(MatriculaObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(MatriculaObserver observer) {
        observers.remove(observer);
    }

    public void setState(MatriculaState novoState) {
        String anterior = this.state.getStatus();
        this.state = novoState;
        notificarObservers(anterior, novoState.getStatus());
    }

    public void matricular() { state.matricular(this); }
    public void aprovar()    { state.aprovar(this);    }
    public void reprovar()   { state.reprovar(this);   }
    public void trancar()    { state.trancar(this);    }

    public void exibirStatus() {
        System.out.printf("  [%s | %s] → Status: %s%n", aluno, disciplina, state.getStatus());
    }

    private void notificarObservers(String de, String para) {
        for (MatriculaObserver obs : observers) {
            obs.onMudancaEstado(aluno, disciplina, de, para);
        }
    }
}
