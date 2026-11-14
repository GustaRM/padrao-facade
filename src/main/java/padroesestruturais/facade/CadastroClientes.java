package padroesestruturais.facade;

import java.util.HashMap;
import java.util.Map;

/** Subsistema 4: armazena as contas abertas, indexadas pelo CPF do titular e tipo. */
public class CadastroClientes {

    private final Map<String, Conta> contas = new HashMap<>();

    private String chave(String cpf, TipoConta tipo) {
        return cpf + "-" + tipo;
    }

    public boolean existe(String cpf, TipoConta tipo) {
        return contas.containsKey(chave(cpf, tipo));
    }

    public void salvar(Conta conta) {
        contas.put(chave(conta.getCpf(), conta.getTipo()), conta);
    }

    public int total() {
        return contas.size();
    }
}
