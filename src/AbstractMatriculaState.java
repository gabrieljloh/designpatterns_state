/**
 * Template Method: implementação padrão de todas as ações como "inválida".
 * Estados concretos sobrescrevem apenas as transições que realmente suportam.
 */
public abstract class AbstractMatriculaState implements MatriculaState {

    protected void acaoInvalida(String mensagem) {
        System.out.println(mensagem);
    }

    @Override
    public void matricular(Matricula matricula) {
        acaoInvalida("Ação inválida: não é possível matricular no estado " + getStatus() + ".");
    }

    @Override
    public void reprovar(Matricula matricula) {
        acaoInvalida("Ação inválida: não é possível reprovar no estado " + getStatus() + ".");
    }

    @Override
    public void aprovar(Matricula matricula) {
        acaoInvalida("Ação inválida: não é possível aprovar no estado " + getStatus() + ".");
    }

    @Override
    public void trancar(Matricula matricula) {
        acaoInvalida("Ação inválida: não é possível trancar no estado " + getStatus() + ".");
    }
}
