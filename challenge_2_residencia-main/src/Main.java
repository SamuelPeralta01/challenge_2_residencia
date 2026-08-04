
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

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
        boolean temUrl = texto.toLowerCase().contains("http://")
                || texto.toLowerCase().contains("https://")
                || texto.toLowerCase().contains("www.");
        int risco =  Analisa_msg.analisar(texto,temUrl);

        Set<String> termosEncontrados = Analisa_msg.getTermosEncontrados();
        int bonus = Analisa_combinacoes.analisar(termosEncontrados,temUrl);
        risco += bonus;
        Grau_risco.grau(risco);

       input.close();
    }
}