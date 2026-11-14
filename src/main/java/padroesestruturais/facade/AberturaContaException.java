package padroesestruturais.facade;

public class AberturaContaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public AberturaContaException(String mensagem) {
        super(mensagem);
    }
}
