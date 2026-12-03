package Encurtador;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        System.out.println("Iniciando o server...");
        Server servidor = new Server();
    }
    /*
        Scanner leitor = new Scanner(System.in);
        GerenciadorLink encurtador = new GerenciadorLink();
        String link = "";

        do {

            Switch()
            {
            
            case "1" -> encurtador.gerarHash(link)
            } 

            try {
                System.out.println(encurtador.gerarHash(link));
            } catch (Exception e) {
                System.out.println("Erro ao gerar hash");
            }

        } while (true);

    }

    public int menu(Scanner leitor) {
        int opcao = 0;
        System.out.println(
                "1- Gerar Hash\n"
                + "2- Redirecionar\n"
                + "3- Sair\n"
                + "Digite uma opção\n");

        try {
            opcao = Integer.parseInt(leitor.nextLine());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return opcao;

    }*/
}
