package pagamento.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class PagamentoCartaoCreditoTest {

    @Test
    void deveProcessarPagamentoViaCartaoCredito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("CartaoCredito");
        String resultado = pagamento.processar(500.00);
        assertEquals("Pagamento de R$ 500,00 processado via Cartão de Crédito", resultado);
    }

    @Test
    void deveEstornarPagamentoViaCartaoCredito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("CartaoCredito");
        String resultado = pagamento.estornar(500.00);
        assertEquals("Estorno de R$ 500,00 realizado no Cartão de Crédito", resultado);
    }
}
