/**
 * Estado: EM CURSO — aluno está cursando a disciplina normalmente.
 */
public class EmCursoState extends AbstractMatriculaState {

    @Override
    public void reprovar(Matricula matricula) {
        System.out.println("Aluno reprovado. Disciplina deverá ser cursada novamente.");
        matricula.setState(new ReprovadoState());
    }

    @Override
    public void aprovar(Matricula matricula) {
        System.out.println("Parabéns! Aluno aprovado na disciplina.");
        matricula.setState(new AprovadoState());
    }

    @Override
    public void trancar(Matricula matricula) {
        System.out.println("Matrícula trancada. O aluno poderá retomar no próximo período.");
        matricula.setState(new TrancadoState());
    }

    @Override
    public String getStatus() {
        return "EM CURSO";
    }
}
