public abstract class Conta {
    private int numero;
    private String titular;
    private double saldo;

    public Conta (int numero, String titular, double saldo){
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public Conta (int numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }
    public void depositar(double valor) {
//lógica

    }

    pubic void sacar(double valor) {
//lógica

    }
}
