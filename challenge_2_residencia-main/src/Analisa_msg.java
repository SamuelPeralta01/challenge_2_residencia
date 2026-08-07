import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Analisa_msg {

    private static Set<String> termosEncontrados = new HashSet<>();

    public static int analisar (String texto, boolean temUrl){
        int risco = 0;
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

                termosEncontrados.add(regra.get_palavra());
            }
        }
        if (temUrl) {

            System.out.println("URL encontrada.");

            risco += 4;
        }


        return risco;

    }


    public static Set<String> getTermosEncontrados() {
        return termosEncontrados;
    }

}
