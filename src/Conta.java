import java.util.Scanner;

public class Conta {
    public static void main(String[] args) {
        //Dados do cliente
        String nome = "Nícolas Freire";
        String tipoDeConta = "Corrente";
        double saldoInicial = 2500;


        //Apresentando as interações ao usuario
        Scanner operacoes = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4){
            System.out.println("""
                    Operações
                    
                    1 - Consultar dados
                    2 - Receber Valor
                    3 - Transferir valor
                    4 - Sair"""
            );

            opcao = operacoes.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Nome: " + nome);
                    System.out.println("Tipo de conta: " + tipoDeConta);
                    System.out.println("Saldo atual: R$" + saldoInicial);
                    break;

                case 2:
                    System.out.println("Digite quanto você quer receber.");
                    double valorRecebido = operacoes.nextDouble(); //guarda o valor recebido
                    saldoInicial += valorRecebido; // soma o valor recebido com o valor inicial
                    System.out.println("O novo saldo é de R$: " + saldoInicial);
                    break;

                case 3:
                    System.out.println("Digite quanto você quer transferir.");
                    double valorTransferido = operacoes.nextDouble(); // guarda o valor transferido
                    if (valorTransferido > saldoInicial){
                        System.out.println("Saldo insuficiente!"); // fazendo uma verificação se há saldo suficiente
                    } else {
                        saldoInicial -= valorTransferido;
                        System.out.println("O novo saldo é de R$ " + saldoInicial);
                    }
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção invalida! Digite um número de 1 a 4.");
            }
        }
    operacoes.close();
    }
}
