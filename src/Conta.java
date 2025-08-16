import java.util.ArrayList;
import java.util.List;

public class Conta {

    private static int sequencial = 1;

    private double saldo;
    private final int numero;
    private static final int agencia = 1;
    private final Cliente cliente;
    private final List<String> extrato = new ArrayList<>();

    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.numero = sequencial++;
    }

    public void sacar(double valor){
        this.saldo -= valor;
        this.extrato.add("Saque: -" + valor);
    }

    public void depositar(double valor){
        this.saldo += valor;
        this.extrato.add("Depósito: +" + valor);
    }

    public void transferir(double valor, Conta contaDestino){
        this.sacar(valor);
        contaDestino.depositar(valor);
        this.extrato.add("Transferência: -" + valor);
    }

    public void imprimirExtrato(){
        System.out.println("EXTRATO DA CONTA " + this.getClass().getSimpleName().toUpperCase());
        System.out.println(this.extrato);
        System.out.println("Saldo Atual: " + this.saldo);
    }

    public void imprimirInfosConta(){
        System.out.println("Nome: " + this.cliente.nome());
        System.out.println("Agência: " + agencia);
        System.out.println("Número: " + numero);
        System.out.println("Tipo da Conta: " + this.getClass().getSimpleName());
        System.out.println("Saldo: " + this.saldo);
    }
}
