package pagamento.factorymethod;

public class PagamentoCartaoDebito implements IPagamento {

    @Override
    public String processar(double valor) {
        return String.format("Pagamento de R$ %.2f processado via Cartão de Débito", valor);
    }

    @Override
    public String estornar(double valor) {
        return String.format("Estorno de R$ %.2f realizado no Cartão de Débito", valor);
    }
}
