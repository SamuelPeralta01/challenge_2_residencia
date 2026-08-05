public class Grau_risco {

public static void grau(int risco){
    // Resultado
    System.out.println("Pontuação final: " + risco);

    if (risco >= 12) {

        System.out.println("ALTO RISCO");
        System.out.println("Acima de 15 pontos é recomendado fortemente que ");

    } else if (risco >= 5) {

        System.out.println("MÉDIO RISCO");

    } else {

        System.out.println("BAIXO RISCO");
    }
}
}
