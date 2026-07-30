
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Analisa_msg analisador = new Analisa_msg();
        // Lê a mensagem
        Scanner input = new Scanner(System.in);
        StringBuilder mensagem = new StringBuilder();

        System.out.println("Digite a mensagem:");

        while (true) {

            String linha = input.nextLine();

            if (linha.equalsIgnoreCase("/fim/")) {
                break;
            }

            mensagem.append(linha).append("\n");
        }
        String texto = mensagem.toString().trim();

        int risco =  analisador.analisar(texto);


        Grau_risco.grau(risco);

        input.close();
    }
}