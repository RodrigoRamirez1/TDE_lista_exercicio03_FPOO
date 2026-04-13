import domain.Cliente;
import domain.ContaBancaria;

void main(){
    Cliente cliente = new Cliente("Fulano", "11111111111");
    ContaBancaria contaBancaria = new ContaBancaria(1111, 200.00, cliente);

    contaBancaria.depositar(100.00);
    IO.println("Saldo: " + contaBancaria.getSaldo());

    contaBancaria.sacar(30.00);
    IO.println("Saldo: " + contaBancaria.getSaldo());
}
