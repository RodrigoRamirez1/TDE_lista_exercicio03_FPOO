package domain;

public class ContaBancaria {

    private Integer numeroConta;
    private Double saldo;
    private Cliente cliente;

    public ContaBancaria() {
    }

    public ContaBancaria(Integer numeroConta, Double saldo, Cliente cliente) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public Integer getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(Integer numeroConta) {
        this.numeroConta = numeroConta;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void depositar(Double valor){
        Double deposito = this.saldo + valor;
        setSaldo(deposito);
    }

    public void sacar(Double valor){
        if(this.saldo < valor){
            IO.println("Saldo insuficiente - Saldo em conta R$ " + getSaldo());
        } else {
            Double saque = this.saldo - valor;
        }

    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "numeroConta=" + numeroConta +
                ", saldo=" + saldo +
                ", cliente=" + cliente.toString() +
                '}';
    }
}
