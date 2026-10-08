import java.util.Scanner;

public class caixa {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double valorDeposito, valorSaque;
        double saldoAtual = 1000;
        int escolha;
        
        for (int i = 0; i < 5; i++) {

           System.out.println("Olá senhor(a) ciente, como posso ajudar hoje?");
            System.out.println("SERVIÇOS (Digite um numero): ");
            System.out.println("1 - CONSULTAR SALDO");
            System.out.println("2 - REALIZAR DEPOSITO");
            System.out.println("3 - REALIZAR SAQUE");
            System.out.println("4 - ENCERRAR ATENDIMENTO");
            escolha = scanner.nextInt();

            System.out.println("OPÇÃO ESCOLHIDA: " + escolha);

            if (escolha < 1 || escolha > 4) {
            System.out.println("OPÇÃO INVÁLIDA! TENTE NOVAMENTE.");
            }

            if (escolha == 1) {
                System.out.println("Seu saldo é R$" + saldoAtual);
            }

             if (escolha == 2) {
                System.out.println("Qual seria o valor do deposito? ");
                valorDeposito = scanner.nextDouble();

                if (valorDeposito > 0){
                saldoAtual = saldoAtual + valorDeposito;
                System.out.println("Deposito realizado com sucesso! Seu saldo é R$" + saldoAtual);
            } else {
                System.out.println("O DEPOSITADO PRECISA SER MAIOR QUE R$0,00");
                System.out.println("TENTE NOVAMENTE");
            }
        }

             if (escolha == 3) {
                System.out.println("Qual seria o valor do saque? ");
                valorSaque = scanner.nextDouble();

                if (saldoAtual >= valorSaque){
                saldoAtual = saldoAtual - valorSaque;
                System.out.println("Saque realizado com sucesso! Seu saldo é R$" + saldoAtual);
            } else {
                System.out.println("SALDO INSUFICIENTE!!! ");
                System.out.println("TENTE NOVAMENTE");
            }
        }
            
            if (escolha == 4) {
                System.out.println("Agradecemos pela preferencia, volte sempre!");
                break;
            }
        }
    }
}