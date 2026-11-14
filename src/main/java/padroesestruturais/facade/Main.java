package padroesestruturais.facade;

public class Main {

    public static void main(String[] args) {
        AberturaContaFacade banco = new AberturaContaFacade();

        Conta conta = banco.abrirConta("Maria Silva", "52998224725", 30, 5000, TipoConta.CORRENTE);
        System.out.println("Conta aberta: " + conta.getNumero() + " - " + conta.getTitular());
        banco.getNotificacoes().forEach(System.out::println);

        try {
            banco.abrirConta("João Souza", "11144477735", 40, 8000, TipoConta.CORRENTE);
        } catch (AberturaContaException e) {
            System.out.println("Abertura recusada: " + e.getMessage());
        }
    }
}
