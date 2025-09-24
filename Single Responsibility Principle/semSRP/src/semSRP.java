class Pedido {
    public void registrarPedido() {
        System.out.println("Pedido registrado.");
    }
    public void calcularTotal() {
        System.out.println("Total calculado.");
    }
    public void imprimirNotaFiscal() {
        System.out.println("Nota fiscal impressa.");
    }
    public void enviarConfirmacao() {
        System.out.println("Confirmação enviada por e-mail.");
    }
}

public class semSRP {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.registrarPedido();
        pedido.calcularTotal();
        pedido.imprimirNotaFiscal();
        pedido.enviarConfirmacao();

        System.out.println(">> Problema: A classe Pedido faz muitas coisas diferentes.");
    }
}
