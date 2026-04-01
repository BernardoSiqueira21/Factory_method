package pagamento.factorymethod;

public class PagamentoCartaoCredito implements IPagamento {

    @Override
    public String processar(double valor) {
        return String.format("Pagamento de R$ %.2f processado via Cartão de Crédito", valor);
    }

    @Override
    public String estornar(double valor) {
        return String.format("Estorno de R$ %.2f realizado no Cartão de Crédito", valor);
    }
}
