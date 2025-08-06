public class  ContaEspecial extends ContaBancaria {
    double taxaJuros;

    public ContaEspecial ( int numero, Cliente cliente, double saldo, double limite, double taxaJuros){
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.limite = limite;
        this.taxaJuros = taxaJuros;
    }

    public void adicionarJuros(){
    }
    public ContaEspecial() {

    }
}
