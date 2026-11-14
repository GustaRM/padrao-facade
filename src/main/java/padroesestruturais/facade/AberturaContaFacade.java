package padroesestruturais.facade;

/**
 * Facade: oferece uma única operação simples (abrirConta) que coordena
 * todos os subsistemas na ordem correta. O cliente não conhece nenhum deles.
 */
public class AberturaContaFacade {

    private final ValidadorCpf validadorCpf = new ValidadorCpf();
    private final ConsultaRestricoes consultaRestricoes = new ConsultaRestricoes();
    private final AnaliseRisco analiseRisco = new AnaliseRisco();
    private final CadastroClientes cadastro = new CadastroClientes();
    private final GeradorNumeroConta gerador = new GeradorNumeroConta();
    private final ServicoNotificacao notificacao = new ServicoNotificacao();

    public Conta abrirConta(String titular, String cpf, int idade, double renda, TipoConta tipo) {
        if (!validadorCpf.validar(cpf)) {
            throw new AberturaContaException("CPF inválido: " + cpf);
        }
        if (consultaRestricoes.possuiRestricao(cpf)) {
            throw new AberturaContaException("Cliente com restrição cadastral");
        }
        if (!analiseRisco.aprovado(idade, renda, tipo)) {
            throw new AberturaContaException("Análise de risco reprovada");
        }
        if (cadastro.existe(cpf, tipo)) {
            throw new AberturaContaException("Cliente já possui conta deste tipo");
        }
        Conta conta = new Conta(gerador.proximo(tipo), titular, cpf, tipo);
        cadastro.salvar(conta);
        notificacao.enviarBoasVindas(conta);
        return conta;
    }

    public int totalContas() {
        return cadastro.total();
    }

    public java.util.List<String> getNotificacoes() {
        return notificacao.getEnviadas();
    }
}
