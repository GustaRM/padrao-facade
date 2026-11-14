package padroesestruturais.facade;

/** Subsistema 5: gera números de conta sequenciais, ex.: CC-000001. */
public class GeradorNumeroConta {

    private int sequencia = 0;

    public String proximo(TipoConta tipo) {
        sequencia++;
        return String.format("%s-%06d", tipo.getPrefixo(), sequencia);
    }
}
