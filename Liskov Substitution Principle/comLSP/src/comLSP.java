class Funcionario { }

class Garcom extends Funcionario {
    public void atenderMesa() {
        System.out.println("Garçom atendendo mesa...");
    }
}

class Cozinheiro extends Funcionario {
    public void prepararPrato() {
        System.out.println("Cozinheiro preparando prato...");
    }
}

public class comLSP {
    public static void main(String[] args) {
        Garcom garcom = new Garcom();
        garcom.atenderMesa();

        Cozinheiro cozinheiro = new Cozinheiro();
        cozinheiro.prepararPrato();

        System.out.println(">> Solução: Cada funcionário faz apenas o que faz sentido para seu papel.");
    }
}
