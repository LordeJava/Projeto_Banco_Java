import java.util.Scanner;

public class Usuario {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();
        ContaTeste contateste = new ContaTeste();
        int opcao;
        do {
            System.out.println("Seu saldo atual é R$" + banco.saldo);
            System.out.println("");
            System.out.println("Oque deseja fazer?");
            System.out.println("1 Adicionar dinheiro");
            System.out.println("2 Enviar dinheiro");
            System.out.println("3 Informações de 'ContaTeste'");
            System.out.println("4 Sair");
            opcao = sc.nextInt();
            sc.nextLine();
            if (opcao != 2 && opcao != 1 && opcao != 3 && opcao != 4) {
                System.out.println("Por favor insira uma opção valida!");
                System.out.println("");
                System.out.println("");
            } else if (opcao == 4) {
                System.out.println("Fim do Programa");
            } else if (opcao == 1) {
                System.out.println("Quanto deseja adicionar?");
                int valor = sc.nextInt();
                banco.Adicionar(valor);
            } else if (opcao == 2) {
                int valor;
                int escolha;
                do {
                    System.out.println("Quanto deseja enviar?");
                    valor = sc.nextInt();
                    if (valor > banco.saldo) {
                        System.out.println("O valor de transferencia é maior do que seu saldo!");
                        System.out.println("Insira um valor que não seja maior que seu saldo de R$" + banco.saldo);
                    }else{
                        System.out.println("Tem certeza que deseja enviar R$"+ valor + " para 'ContaTeste'?");
                        System.out.println("1 - Sim");
                        System.out.println("2 - Não");
                        escolha = sc.nextInt();
                        if(escolha == 1){
                            contateste.Adicionar(valor);
                            System.out.println("Valor enviado com sucesso!");
                        }
                    }
                } while (valor > banco.saldo);
            }else if (opcao == 3){
                System.out.println("Saldo 'ContaTeste': R$" + contateste.getSaldo());
            }
        } while (opcao != 4 || opcao == 1 || opcao == 3 || opcao == 2);

    }
}
