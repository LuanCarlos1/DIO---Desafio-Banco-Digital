public class Main {
    public static void main(String[] args) {

        Cliente luan = new Cliente("Luan Carlos");
        Conta ccLuan = new ContaCorrente(luan);
        Banco banco = new Banco();
        banco.adicionarConta(ccLuan);
        Conta cpLuan = new ContaPoupanca(luan);

        ccLuan.depositar(150);
        ccLuan.sacar(100);
        ccLuan.depositar(300);
        ccLuan.transferir(200, cpLuan);
        ccLuan.imprimirExtrato();
        ccLuan.imprimirInfosConta();
        banco.listarContas();
        cpLuan.imprimirInfosConta();
    }
}