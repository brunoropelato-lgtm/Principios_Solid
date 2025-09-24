interface Atendente {
    void atenderMesa();
}

interface CozinheiroInterface {
    void cozinhar();
}

class Garcom implements Atendente {
    public void atenderMesa() {
        System.out.println("Garçom atendendo mesa...");
    }
}

class Cozinheiro implements CozinheiroInterface {
    public void cozinhar() {
        System.out.println("Cozinheiro preparando prato...");
    }
}

public class comISP {
    public static void main(String[] args) {
        Garcom garcom = new Garcom();
        garcom.atenderMesa();

        Cozinheiro cozinheiro = new Cozinheiro();
        cozinheiro.cozinhar();

        System.out.println(">> Solução: Cada funcionário implementa apenas o que realmente precisa.");
    }
}

