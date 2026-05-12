/**
 * Estado: APROVADO — estado terminal, nenhuma transição é permitida.
 */
public class AprovadoState extends AbstractMatriculaState {

    @Override
    public String getStatus() {
        return "APROVADO";
    }
}
