package padroesestruturais.facade;

public class Conta {

    private final String numero;
    private final String titular;
    private final String cpf;
    private final TipoConta tipo;

    public Conta(String numero, String titular, String cpf, TipoConta tipo) {
        this.numero = numero;
        this.titular = titular;
        this.cpf = cpf;
        this.tipo = tipo;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public String getCpf() {
        return cpf;
    }

    public TipoConta getTipo() {
        return tipo;
    }
}
