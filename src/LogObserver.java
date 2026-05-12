import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Concrete Observer: registra cada mudança de estado em formato de auditoria.
 */
public class LogObserver implements MatriculaObserver {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void onMudancaEstado(String aluno, String disciplina, String de, String para) {
        System.out.printf("  [LOG %s] %s | %s : %s → %s%n",
                LocalDateTime.now().format(FMT), aluno, disciplina, de, para);
    }
}
