package pagamento.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoPixTest {

    @Test
    void deveProcessarPagamentoViaPix() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        String resultado = pagamento.processar(150.00);
        assertEquals("Pagamento de R$ 150,00 processado via Pix", resultado);
    }

    @Test
    void deveEstornarPagamentoViaPix() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        String resultado = pagamento.estornar(150.00);
        assertEquals("Estorno de R$ 150,00 realizado via Pix", resultado);
    }
}
