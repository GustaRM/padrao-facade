package padroesestruturais.facade;

/** Subsistema 3: avalia idade mínima e renda mínima exigida para o tipo de conta. */
public class AnaliseRisco {

    public static final int IDADE_MINIMA = 18;

    public boolean aprovado(int idade, double renda, TipoConta tipo) {
        return idade >= IDADE_MINIMA && renda >= tipo.getRendaMinima();
    }
}
