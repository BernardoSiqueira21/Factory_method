package pagamento.factorymethod;

public class PagamentoFactory {


    public static IPagamento obterPagamento(String tipo) {
        Class<?> classe;
        Object objeto;

        try {
            classe = Class.forName("pagamento.factorymethod.Pagamento" + tipo);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Meio de pagamento inexistente: " + tipo);
        }

        if (!(objeto instanceof IPagamento)) {
            throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }

        return (IPagamento) objeto;
    }
}
