class Funcionario {
    public void atenderMesa() {
        System.out.println("Atendendo cliente...");
    }
}

class Cozinheiro extends Funcionario {
    @Override
    public void atenderMesa() {
        throw new UnsupportedOperationException("Cozinheiro não atende mesas!");
    }
}

public class semLSP {
    public static void main(String[] args) {
        Funcionario f = new Cozinheiro();
        f.atenderMesa(); // Erro conceitual

        System.out.println(">> Problema: O Cozinheiro não pode substituir um Funcionário genérico.");
    }
}
