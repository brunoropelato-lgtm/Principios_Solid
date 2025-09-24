class Cozinha {
    public void prepararPrato(String prato) {
        if (prato.equals("pizza")) {
            System.out.println("Preparando pizza...");
        } else if (prato.equals("sopa")) {
            System.out.println("Preparando sopa...");
        }
    }
}

public class semOCP {
    public static void main(String[] args) {
        Cozinha cozinha = new Cozinha();
        cozinha.prepararPrato("pizza");

        System.out.println(">> Problema: Para cada novo prato, preciso mudar a classe Cozinha.");
    }
}
