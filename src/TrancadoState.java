/**
 * Estado: TRANCADO — aluno trancou a matrícula e pode retomá-la futuramente.
 */
public class TrancadoState extends AbstractMatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Trancamento revertido. Aluno retomou a disciplina.");
        matricula.setState(new EmCursoState());
    }

    @Override
    public String getStatus() {
        return "TRANCADO";
    }
}
