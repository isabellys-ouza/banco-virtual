import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nome de usuário: ");
        String nomeUsuario = input.nextLine();
        System.out.print("Insira o valor de saldo inicial desejado: R$ ");
        double saldo = input.nextInt();

        double valor;

        String divisor = "---------------------------------------------";

        while (true){

            System.out.printf("\n-------------  MENU DE %S  ------------ \n", nomeUsuario);
            System.out.println("1. Consultar saldo.");
            System.out.println("2. Fazer transferência.");
            System.out.println("3. Receber transferência.");
            System.out.println("4. Encerrar.");
            System.out.println(divisor);
            System.out.print("Escolha uma opção: ");
            int opcaoUsuario = input.nextInt();
            System.out.println(divisor);

            switch (opcaoUsuario){
                case 1 -> {
                    System.out.printf("             SALDO DE %S \n", nomeUsuario);
                    System.out.println(divisor);
                    System.out.printf("Valor: R$ %.2f\n", saldo);
                }
                case 2 -> {
                    System.out.println("             FAZER TRANSFERÊNCIA");
                    System.out.println(divisor);
                    System.out.printf("Valor do Saldo: R$ %.2f\n", saldo);

                    System.out.print("Valor de transferência a fazer:");
                    valor = input.nextDouble();

                    if (valor > saldo){
                        System.out.println("Saldo insuficiente para realizar transferência!");
                        break;
                    } else {
                        saldo -= valor;
                        System.out.printf("Valor do saldo após transação: R$ %.2f\n", saldo);
                    }

                }
                case 3 -> {
                    System.out.println("             RECEBER TRANSFERÊNCIA");
                    System.out.println(divisor);
                    System.out.printf("Valor do Saldo: R$ %.2f\n", saldo);
                    System.out.print("Valor de transferência a receber: R$ ");
                    valor = input.nextDouble();

                    saldo += valor;

                    System.out.printf("Valor do saldo após transação: R$ %.2f\n", saldo);
                }
                case 4 -> {
                    System.out.println("ENCERRANDO O PROGRAMA...");
                    return;
                }
                default -> System.out.println("OPÇÃO INVALIDA!");
            }

        }

    }
}
