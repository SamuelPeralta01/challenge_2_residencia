
    import java.util.Set;

    public class Analisa_combinacoes {

        public static int analisar(Set<String> encontrados, boolean temUrl) {

            int bonus = 0;

            // Combinação: "clique aqui" + URL
            if (encontrados.contains("clique aqui") && temUrl) {
                bonus += 5;
            }

            // Combinação: "pix" + "urgente"
            if (encontrados.contains("pix")
                    && encontrados.contains("urgente")) {

                bonus += 4;
            }

            // Combinação: "informe sua senha" + URL
            if (encontrados.contains("informe sua senha") && temUrl || encontrados.contains("seus dados") && temUrl)  {

                bonus += 7;
            }
            System.out.println(encontrados);
            return bonus;
        }
    }

