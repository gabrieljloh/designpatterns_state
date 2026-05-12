/**
 * Estado: REPROVADO — aluno pode se rematricular para cursar novamente.
 */
public class ReprovadoState extends AbstractMatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Rematrícula realizada! Aluno cursando a disciplina novamente.");
        matricula.setState(new EmCursoState());
    }

    @Override
    public String getStatus() {
        return "REPROVADO";
    }
}
