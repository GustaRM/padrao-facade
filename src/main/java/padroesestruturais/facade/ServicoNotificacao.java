package padroesestruturais.facade;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Subsistema 6: envia (simula) a mensagem de boas-vindas e guarda o histórico. */
public class ServicoNotificacao {

    private final List<String> enviadas = new ArrayList<>();

    public String enviarBoasVindas(Conta conta) {
        String mensagem = "Bem-vindo(a), " + conta.getTitular() + "! Sua conta " + conta.getNumero() + " foi aberta.";
        enviadas.add(mensagem);
        return mensagem;
    }

    public List<String> getEnviadas() {
        return Collections.unmodifiableList(enviadas);
    }
}
