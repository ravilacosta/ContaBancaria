public class ContaBancaria {

    int numero;
    Cliente cliente;
    double saldo = 0;
    double limite = 100;


    public ContaBancaria (int numero, Cliente cliente, double saldo, double limite){
     this.numero = numero;
     this.cliente = cliente;
     this.saldo = saldo;
     this.limite = limite;
 }
    public ContaBancaria(){
 }
    public void depositar(double valor){
     saldo = saldo + valor;
     exibirSaldo();
    }
    public void  sacar (double valorSaque){
          saldo = saldo - valorSaque;
        if (valorSaque > saldo)
         System.out.println("Não tem saldo suficiente para saque");

        exibirSaldo();
    }

    public  void exibirSaldo (){
        System.out.println(" Novo saldo é " + saldo);

    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }
}
