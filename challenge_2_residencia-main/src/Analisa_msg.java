import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Analisa_msg {

    public static int analisar ( String texto){
        int risco = 0;
        boolean temUrl = texto.toLowerCase().contains("http");
        regras_lista banco = new regras_lista();
        ArrayList<Regra> regras = banco.lista();

        // Analisa todas as regras
        for (Regra regra : regras) {

            // \\b garante a busca pela palavra exata/isolada
            // Pattern.CASE_INSENSITIVE ignora diferenças de maiúsculas/minúsculas
            String regex = "\\b" + Pattern.quote(regra.get_palavra()) + "\\b";
            Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(texto);

            if (matcher.find()) {
                System.out.println("Encontrou palavra de risco: " + regra.get_palavra());
                risco += regra.get_peso();
            }
        }


        if (temUrl) {
            System.out.println("URL encontrada.");
            risco += 2;
        }
        return risco;

    }
}
