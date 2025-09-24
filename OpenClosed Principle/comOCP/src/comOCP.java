interface Prato {
    void preparar();
}

class Pizza implements Prato {
    public void preparar() {
        System.out.println("Preparando pizza...");
    }
}

class Sopa implements Prato {
    public void preparar() {
        System.out.println("Preparando sopa...");
    }
}

class Cozinha {
    public void prepararPrato(Prato prato) {
        prato.preparar();
    }
}

public class comOCP {
    public static void main(String[] args) {
        Cozinha cozinha = new Cozinha();
        cozinha.prepararPrato(new Pizza());
        cozinha.prepararPrato(new Sopa());

        System.out.println(">> Solução: Basta criar novos pratos sem modificar a Cozinha.");
    }
}
