public class Grau_risco {

public static void grau(int risco){
    // Resultado
    System.out.println("Pontuação final: " + risco);

    if (risco >= 10) {

        System.out.println("ALTO RISCO");

    } else if (risco >= 5) {

        System.out.println("MÉDIO RISCO");

    } else {

        System.out.println("BAIXO RISCO");
    }
}
}
