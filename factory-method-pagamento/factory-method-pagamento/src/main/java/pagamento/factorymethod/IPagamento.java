package pagamento.factorymethod;

public interface IPagamento {


    String processar(double valor);

    String estornar(double valor);
}
