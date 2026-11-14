package padroesestruturais.facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Os subsistemas continuam utilizáveis isoladamente, sem passar pela Facade. */
class SubsistemasTest {

    @Test
    void validadorCpfDeveAceitarCpfsValidos() {
        ValidadorCpf v = new ValidadorCpf();
        assertTrue(v.validar("52998224725"));
        assertTrue(v.validar("39053344705"));
    }

    @Test
    void validadorCpfDeveRejeitarCpfsInvalidos() {
        ValidadorCpf v = new ValidadorCpf();
        assertFalse(v.validar(null));
        assertFalse(v.validar("123"));
        assertFalse(v.validar("11111111111"));
        assertFalse(v.validar("52998224726"));
        assertFalse(v.validar("5299822472a"));
    }

    @Test
    void analiseRiscoDeveExigirIdadeERenda() {
        AnaliseRisco a = new AnaliseRisco();
        assertTrue(a.aprovado(18, 1000, TipoConta.CORRENTE));
        assertFalse(a.aprovado(17, 1000, TipoConta.CORRENTE));
        assertFalse(a.aprovado(18, 999, TipoConta.CORRENTE));
    }

    @Test
    void geradorDeveFormatarNumeroComZerosAEsquerda() {
        GeradorNumeroConta g = new GeradorNumeroConta();
        assertEquals("PP-000001", g.proximo(TipoConta.POUPANCA));
        assertEquals("CC-000002", g.proximo(TipoConta.CORRENTE));
    }

    @Test
    void consultaRestricoesDeveIdentificarCpfRestrito() {
        ConsultaRestricoes c = new ConsultaRestricoes();
        assertTrue(c.possuiRestricao("11144477735"));
        assertFalse(c.possuiRestricao("52998224725"));
    }
}
