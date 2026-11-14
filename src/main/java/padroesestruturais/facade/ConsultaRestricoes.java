package padroesestruturais.facade;

import java.util.HashSet;
import java.util.Set;

/** Subsistema 2: simula a consulta a um órgão de proteção ao crédito. */
public class ConsultaRestricoes {

    private final Set<String> cpfsComRestricao = new HashSet<>();

    public ConsultaRestricoes() {
        cpfsComRestricao.add("11144477735");
    }

    public boolean possuiRestricao(String cpf) {
        return cpfsComRestricao.contains(cpf);
    }
}
