package pagamento.factorymethod;


public class PagamentoPix implements IPagamento {

    @Override
    public String processar(double valor) {
        return String.format("Pagamento de R$ %.2f processado via Pix", valor);
    }

    @Override
    public String estornar(double valor) {
        return String.format("Estorno de R$ %.2f realizado via Pix", valor);
    }
}
