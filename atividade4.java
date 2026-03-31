import java.util.Scanner;

public class atividade4
 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int tentativa = 1;
        char resposta;
        boolean acertou = false;

        do {
            System.out.println("\nQual é a linguagem mais usada para desenvolvimento Android?");
            System.out.println("a) Python");
            System.out.println("b) Java");
            System.out.println("c) C++");
            System.out.println("d) PHP");
            System.out.println("e) Ruby");

            System.out.print("Resposta: ");
            resposta = sc.next().toLowerCase().charAt(0);

            switch (resposta) {
                case 'b':
                    System.out.println("Resposta correta na tentativa " + tentativa);
                    acertou = true;
                    break;

                case 'a':
                case 'c':
                case 'd':
                case 'e':
                    System.out.println("Resposta incorreta");
                    tentativa++;
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (!acertou && tentativa <= 3);

        if (!acertou) {
            System.out.println("Resposta incorreta nas 3 tentativas");
        }

        sc.close();
    }
}