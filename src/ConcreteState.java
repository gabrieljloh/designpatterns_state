/**
 * Estado: AGUARDANDO MATRÍCULA
 * Aluno ainda não se inscreveu na disciplina.
 */
class AguardandoState implements MatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Matrícula realizada com sucesso! Aluno em curso.");
        matricula.setState(new EmCursoState());
    }

    @Override
    public void reprovar(Matricula matricula) {
        System.out.println("Ação inválida: o aluno ainda não está matriculado.");
    }

    @Override
    public void aprovar(Matricula matricula) {
        System.out.println("Ação inválida: o aluno ainda não está matriculado.");
    }

    @Override
    public void trancar(Matricula matricula) {
        System.out.println("Ação inválida: não há matrícula ativa para trancar.");
    }

    @Override
    public String getStatus() {
        return "AGUARDANDO MATRÍCULA";
    }
}

/**
 * Estado: EM CURSO
 * Aluno está cursando a disciplina normalmente.
 */
class EmCursoState implements MatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Ação inválida: o aluno já está matriculado nesta disciplina.");
    }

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

/**
 * Estado: TRANCADO
 * Aluno trancou a matrícula e pode retomá-la futuramente.
 */
class TrancadoState implements MatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Trancamento revertido. Aluno retomou a disciplina.");
        matricula.setState(new EmCursoState());
    }

    @Override
    public void reprovar(Matricula matricula) {
        System.out.println("Ação inválida: a matrícula está trancada.");
    }

    @Override
    public void aprovar(Matricula matricula) {
        System.out.println("Ação inválida: a matrícula está trancada.");
    }

    @Override
    public void trancar(Matricula matricula) {
        System.out.println("Ação inválida: a matrícula já está trancada.");
    }

    @Override
    public String getStatus() {
        return "TRANCADO";
    }
}

/**
 * Estado: APROVADO
 * Aluno foi aprovado. Estado final — nenhuma transição é permitida.
 */
class AprovadoState implements MatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Ação inválida: aluno já foi aprovado nesta disciplina.");
    }

    @Override
    public void reprovar(Matricula matricula) {
        System.out.println("Ação inválida: aluno já foi aprovado nesta disciplina.");
    }

    @Override
    public void aprovar(Matricula matricula) {
        System.out.println("Ação inválida: aluno já foi aprovado nesta disciplina.");
    }

    @Override
    public void trancar(Matricula matricula) {
        System.out.println("Ação inválida: não é possível trancar uma disciplina já concluída.");
    }

    @Override
    public String getStatus() {
        return "APROVADO";
    }
}

/**
 * Estado: REPROVADO
 * Aluno foi reprovado. Pode se rematricular para cursar novamente.
 */
class ReprovadoState implements MatriculaState {

    @Override
    public void matricular(Matricula matricula) {
        System.out.println("Rematrícula realizada! Aluno cursando a disciplina novamente.");
        matricula.setState(new EmCursoState());
    }

    @Override
    public void reprovar(Matricula matricula) {
        System.out.println("Ação inválida: aluno já está reprovado.");
    }

    @Override
    public void aprovar(Matricula matricula) {
        System.out.println("Ação inválida: aluno já está reprovado.");
    }

    @Override
    public void trancar(Matricula matricula) {
        System.out.println("Ação inválida: não é possível trancar uma disciplina já encerrada.");
    }

    @Override
    public String getStatus() {
        return "REPROVADO";
    }
}