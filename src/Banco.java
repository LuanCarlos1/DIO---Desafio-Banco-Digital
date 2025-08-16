import java.util.ArrayList;
import java.util.List;

public class Banco {

    private final List<Conta> listaContas = new ArrayList<>();

    public void adicionarConta(Conta conta) {
        this.listaContas.add(conta);
    }

    public void listarContas() {
        for (Conta conta : listaContas) {
            conta.imprimirInfosConta();
            System.out.println("----------");
        }
    }
}
