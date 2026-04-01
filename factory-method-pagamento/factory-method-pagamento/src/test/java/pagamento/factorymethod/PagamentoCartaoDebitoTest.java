package pagamento.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoCartaoDebitoTest {

    @Test
    void deveProcessarPagamentoViaCartaoDebito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("CartaoDebito");
        String resultado = pagamento.processar(80.50);
        assertEquals("Pagamento de R$ 80,50 processado via Cartão de Débito", resultado);
    }

    @Test
    void deveEstornarPagamentoViaCartaoDebito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("CartaoDebito");
        String resultado = pagamento.estornar(80.50);
        assertEquals("Estorno de R$ 80,50 realizado no Cartão de Débito", resultado);
    }
}
