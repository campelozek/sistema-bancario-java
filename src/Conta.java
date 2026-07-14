public class Conta {

    private Cliente cliente;
    private int numeroConta;
    private double saldo;

    public Conta(Cliente cliente, int numeroConta) {

        this.cliente = cliente;
        this.numeroConta = numeroConta;
        this.saldo = 0;

    }

    public void depositar(double valor) {

        if (valor > 0) {

            saldo += valor;

        } else {

            System.out.println("Valor inválido.");

        }

    }

    public void sacar(double valor) {

        if (valor <= saldo) {

            saldo -= valor;

        } else {

            System.out.println("Saldo insuficiente.");

        }

    }

    public void mostrarSaldo() {

        System.out.printf("Saldo: R$ %.2f%n", saldo);

    }

    public Cliente getCliente() {

        return cliente;

    }

    public int getNumeroConta() {

        return numeroConta;

    }

    public double getSaldo() {

        return saldo;

    }

}