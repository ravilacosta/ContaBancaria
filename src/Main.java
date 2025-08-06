import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cliente cliente = new Cliente();
        System.out.println("Digite o nome: ");
        cliente.setNome(sc.next());
        System.out.println("Digite o seu CPF: ");
        cliente.setCpf(sc.next());

        ContaBancaria contaBancaria = new ContaBancaria();
        System.out.println("Qual o valor que você vai depositar?: ");
        contaBancaria.depositar(sc.nextDouble());
        System.out.println("Qual o valor que você vai sacar?: ");
        contaBancaria.sacar(sc.nextDouble());

        ContaEspecial contaEspecial = new ContaEspecial();
        System.out.println("Digite a taxa de juros: ");
        double taxaJuros = sc.nextDouble();
        System.out.println("Preço Final: " + contaBancaria.saldo + taxaJuros);
    }
    }