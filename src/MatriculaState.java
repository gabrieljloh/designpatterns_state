/**
 * Interface State: define o contrato para todos os estados possíveis
 * de uma matrícula em uma disciplina.
 */
public interface MatriculaState {
    void matricular(Matricula matricula);
    void reprovar(Matricula matricula);
    void aprovar(Matricula matricula);
    void trancar(Matricula matricula);
    String getStatus();
}