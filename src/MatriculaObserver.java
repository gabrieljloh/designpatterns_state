/**
 * Interface Observer: contrato para observadores do ciclo de vida de uma matrícula.
 */
public interface MatriculaObserver {
    void onMudancaEstado(String aluno, String disciplina, String estadoAnterior, String estadoNovo);
}
