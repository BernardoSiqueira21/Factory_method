package pagamento.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class PagamentoBoletoTest {

    @Test
    void deveProcessarPagamentoViaBoleto() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        String resultado = pagamento.processar(299.90);
        assertEquals("Pagamento de R$ 299,90 processado via Boleto Bancário", resultado);
    }

    @Test
    void deveEstornarPagamentoViaBoleto() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        String resultado = pagamento.estornar(299.90);
        assertEquals("Estorno de R$ 299,90 realizado via Boleto Bancário", resultado);
    }
}
