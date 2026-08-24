public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;

    public ContaCorrente(int numero, String titular, double limiteChequeEspecial) {
        super(numero, titular, limiteChequeEspecial);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque deve ser positivo");
        } else if (valor > getSaldo() + limiteChequeEspecial) {
            throw new IllegalArgumentException("Saldo insuficiente, mesmo com limite");
        }
    }

    private double getSaldo() {
        return 0;
    }
}