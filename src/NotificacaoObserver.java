/**
 * Concrete Observer: simula envio de notificação ao aluno a cada mudança de estado.
 */
public class NotificacaoObserver implements MatriculaObserver {

    @Override
    public void onMudancaEstado(String aluno, String disciplina, String de, String para) {
        System.out.printf("  [NOTIF] Olá, %s! Sua situação em \"%s\" mudou para: %s.%n",
                aluno, disciplina, para);
    }
}
