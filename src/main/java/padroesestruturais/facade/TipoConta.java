package padroesestruturais.facade;

public enum TipoConta {
    CORRENTE("CC", 1000.00),
    POUPANCA("PP", 0.01);

    private final String prefixo;
    private final double rendaMinima;

    TipoConta(String prefixo, double rendaMinima) {
        this.prefixo = prefixo;
        this.rendaMinima = rendaMinima;
    }

    public String getPrefixo() {
        return prefixo;
    }

    public double getRendaMinima() {
        return rendaMinima;
    }
}
