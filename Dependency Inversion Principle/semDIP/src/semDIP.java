
class PagamentoCartao {
    public void pagar() {
        System.out.println("Pagamento realizado com cartão.");
    }
}

class Caixa {
    private PagamentoCartao cartao = new PagamentoCartao();

    public void fecharConta() {
        cartao.pagar();
    }
}

public class semDIP {
    public static void main(String[] args) {
        Caixa caixa = new Caixa();
        caixa.fecharConta();

        System.out.println(">> Problema: O caixa só funciona com cartão.");
    }
}
