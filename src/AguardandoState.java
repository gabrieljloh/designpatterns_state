/**
 * Estado: AGUARDANDO MATRÍCULA — aluno ainda não se inscreveu na disciplina.
 */
public class AguardandoState extends AbstractMatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Matrícula realizada com sucesso! Aluno em curso.");
        matricula.setState(new EmCursoState());
    }

    @Override
    public String getStatus() {
        return "AGUARDANDO MATRÍCULA";
    }
}
