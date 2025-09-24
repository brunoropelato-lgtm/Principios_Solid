class Pedido {
    public void registrarPedido() {
        System.out.println("Pedido registrado.");
    }
}

class PedidoService {
    public void calcularTotal() {
        System.out.println("Total calculado.");
    }
}

class NotaFiscal {
    public void imprimir() {
        System.out.println("Nota fiscal impressa.");
    }
}

class EmailService {
    public void enviarConfirmacao() {
        System.out.println("Confirmação enviada por e-mail.");
    }
}

public class comSRP {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        PedidoService service = new PedidoService();
        NotaFiscal nota = new NotaFiscal();
        EmailService email = new EmailService();

        pedido.registrarPedido();
        service.calcularTotal();
        nota.imprimir();
        email.enviarConfirmacao();

        System.out.println(">> Solução: Cada classe tem apenas uma responsabilidade.");
    }
}

