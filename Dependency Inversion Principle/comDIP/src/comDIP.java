interface Pagamento {
    void pagar();
}

class PagamentoCartao implements Pagamento {
    public void pagar() {
        System.out.println("Pagamento realizado com cartão.");
    }
}

class PagamentoPix implements Pagamento {
    public void pagar() {
        System.out.println("Pagamento realizado com PIX.");
    }
}

class Caixa {
    private Pagamento pagamento;

    public Caixa(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void fecharConta() {
        pagamento.pagar();
    }
}

public class comDIP {
    public static void main(String[] args) {
        Caixa caixa1 = new Caixa(new PagamentoCartao());
        caixa1.fecharConta();

        Caixa caixa2 = new Caixa(new PagamentoPix());
        caixa2.fecharConta();

        System.out.println(">> Solução: O caixa funciona com qualquer forma de pagamento.");
    }
}
