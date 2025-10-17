import java.util.Scanner;

public class EstruturasDeRepeticao2 {

    public static void main() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, insira um número para calcular sua tabuada:");
        int num1 = scanner.nextInt();
        int tabuada = 1;

        while (tabuada <= 10){

            int resultado = num1 * tabuada;
            System.out.println(resultado);
            tabuada++;

        }


        int escolha;
        do {

            System.out.println("Escolha uma das opções abaixo:\n\n 1.Continuar\n 2.Sair");
            escolha = scanner.nextInt();
            scanner.nextLine();

            if (escolha == 1){

                System.out.println("Escreva uma frase abaixo:");
                String frase = scanner.nextLine();
                System.out.println(frase);
                break;

            }else if (escolha == 2){

                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");

            }else {

                System.out.println("Escolha Inválida!");

            }

        }while (escolha != 2);


    }

}
