interface Funcionario {
    void atenderMesa();
    void cozinhar();
}

class Garcom implements Funcionario {
    public void atenderMesa() {
        System.out.println("Garçom atendendo mesa...");
    }
    public void cozinhar() {
        System.out.println("Não faz sentido: garçom não cozinha.");
    }
}

public class semISP {
    public static void main(String[] args) {
        Funcionario f = new Garcom();
        f.atenderMesa();
        f.cozinhar();

        System.out.println(">> Problema: O garçom é forçado a implementar métodos inúteis.");
    }
}
