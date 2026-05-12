public class Main {

    public static void main(String[] args) {

        MatriculaObserver log = new LogObserver();
        MatriculaObserver notif = new NotificacaoObserver();

        separador("CENÁRIO 1: Aluno aprovado direto");
        Matricula m1 = new Matricula("Ana Lima", "Estrutura de Dados");
        m1.addObserver(log);
        m1.addObserver(notif);
        m1.exibirStatus();
        m1.matricular();
        m1.exibirStatus();
        m1.aprovar();
        m1.exibirStatus();
        m1.trancar();
        m1.reprovar();

        separador("CENÁRIO 2: Aluno reprova e se rematricula");
        Matricula m2 = new Matricula("Carlos Souza", "Cálculo I");
        m2.addObserver(log);
        m2.addObserver(notif);
        m2.exibirStatus();
        m2.matricular();
        m2.reprovar();
        m2.exibirStatus();
        m2.matricular();
        m2.exibirStatus();
        m2.aprovar();
        m2.exibirStatus();

        separador("CENÁRIO 3: Aluno tranca e retoma a disciplina");
        Matricula m3 = new Matricula("Beatriz Rocha", "Programação Orientada a Objetos");
        m3.addObserver(log);
        m3.addObserver(notif);
        m3.exibirStatus();
        m3.matricular();
        m3.trancar();
        m3.exibirStatus();
        m3.aprovar();
        m3.matricular();
        m3.exibirStatus();
        m3.reprovar();
        m3.exibirStatus();

        separador("CENÁRIO 4: Ações inválidas antes de matricular");
        Matricula m4 = new Matricula("Diego Martins", "Banco de Dados");
        m4.addObserver(log);
        m4.exibirStatus();
        m4.aprovar();
        m4.reprovar();
        m4.trancar();
    }

    private static void separador(String titulo) {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  " + titulo);
        System.out.println("══════════════════════════════════════════");
    }
}
