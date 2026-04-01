package pagamento.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class PagamentoFactoryTest {

    @Test
    void deveRetornarExcecaoParaMeioDePagamentoInexistente() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> PagamentoFactory.obterPagamento("Criptomoeda")
        );
        assertTrue(ex.getMessage().contains("inexistente"));
    }

    @Test
    void deveRetornarExcecaoParaTipoVazio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> PagamentoFactory.obterPagamento("")
        );
    }

    @Test
    void deveRetornarInstanciaDeIPagamentoParaPix() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        assertNotNull(pagamento);
        assertInstanceOf(IPagamento.class, pagamento);
    }

    @Test
    void deveRetornarInstanciaDeIPagamentoParaBoleto() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        assertNotNull(pagamento);
        assertInstanceOf(IPagamento.class, pagamento);
    }

    @Test
    void deveRetornarInstanciaDeIPagamentoParaCartaoCredito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("CartaoCredito");
        assertNotNull(pagamento);
        assertInstanceOf(IPagamento.class, pagamento);
    }

    @Test
    void deveRetornarInstanciaDeIPagamentoParaCartaoDebito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("CartaoDebito");
        assertNotNull(pagamento);
        assertInstanceOf(IPagamento.class, pagamento);
    }
}
