package padroesestruturais.facade;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AberturaContaFacadeTest {

    private static final String CPF_VALIDO = "52998224725";
    private static final String CPF_VALIDO_2 = "39053344705";
    private static final String CPF_COM_RESTRICAO = "11144477735";

    private AberturaContaFacade facade;

    @BeforeEach
    void iniciar() {
        facade = new AberturaContaFacade();
    }

    @Test
    void deveAbrirContaCorrente() {
        Conta c = facade.abrirConta("Maria Silva", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE);
        assertEquals("CC-000001", c.getNumero());
        assertEquals("Maria Silva", c.getTitular());
        assertEquals(TipoConta.CORRENTE, c.getTipo());
        assertEquals(1, facade.totalContas());
    }

    @Test
    void deveGerarNumerosSequenciais() {
        Conta a = facade.abrirConta("Maria", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE);
        Conta b = facade.abrirConta("Carlos", CPF_VALIDO_2, 45, 3000, TipoConta.POUPANCA);
        assertEquals("CC-000001", a.getNumero());
        assertEquals("PP-000002", b.getNumero());
    }

    @Test
    void deveEnviarBoasVindasAoAbrirConta() {
        facade.abrirConta("Maria Silva", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE);
        assertEquals(1, facade.getNotificacoes().size());
        assertEquals("Bem-vindo(a), Maria Silva! Sua conta CC-000001 foi aberta.", facade.getNotificacoes().get(0));
    }

    @Test
    void deveRecusarCpfInvalido() {
        AberturaContaException e = assertThrows(AberturaContaException.class,
                () -> facade.abrirConta("X", "12345678900", 30, 5000, TipoConta.CORRENTE));
        assertEquals("CPF inválido: 12345678900", e.getMessage());
        assertEquals(0, facade.totalContas());
    }

    @Test
    void deveRecusarClienteComRestricao() {
        AberturaContaException e = assertThrows(AberturaContaException.class,
                () -> facade.abrirConta("João", CPF_COM_RESTRICAO, 40, 8000, TipoConta.CORRENTE));
        assertEquals("Cliente com restrição cadastral", e.getMessage());
    }

    @Test
    void deveRecusarMenorDeIdade() {
        AberturaContaException e = assertThrows(AberturaContaException.class,
                () -> facade.abrirConta("Jovem", CPF_VALIDO, 17, 5000, TipoConta.CORRENTE));
        assertEquals("Análise de risco reprovada", e.getMessage());
    }

    @Test
    void deveRecusarRendaInsuficienteParaContaCorrente() {
        assertThrows(AberturaContaException.class,
                () -> facade.abrirConta("Maria", CPF_VALIDO, 30, 999.99, TipoConta.CORRENTE));
    }

    @Test
    void devePermitirPoupancaComRendaBaixa() {
        Conta c = facade.abrirConta("Maria", CPF_VALIDO, 30, 500, TipoConta.POUPANCA);
        assertEquals("PP-000001", c.getNumero());
    }

    @Test
    void naoDevePermitirContaDuplicadaDoMesmoTipo() {
        facade.abrirConta("Maria", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE);
        AberturaContaException e = assertThrows(AberturaContaException.class,
                () -> facade.abrirConta("Maria", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE));
        assertEquals("Cliente já possui conta deste tipo", e.getMessage());
        assertEquals(1, facade.totalContas());
    }

    @Test
    void devePermitirTiposDiferentesParaMesmoCliente() {
        facade.abrirConta("Maria", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE);
        facade.abrirConta("Maria", CPF_VALIDO, 30, 5000, TipoConta.POUPANCA);
        assertEquals(2, facade.totalContas());
    }

    @Test
    void recusaNaoDeveConsumirNumeroDeContaNemNotificar() {
        assertThrows(AberturaContaException.class,
                () -> facade.abrirConta("Jovem", CPF_VALIDO, 17, 5000, TipoConta.CORRENTE));
        assertTrue(facade.getNotificacoes().isEmpty());
        Conta c = facade.abrirConta("Maria", CPF_VALIDO, 30, 5000, TipoConta.CORRENTE);
        assertEquals("CC-000001", c.getNumero());
    }
}
