public class Regra {
    private String palavra;
    private int peso = 0;

    public Regra (String palavra,int peso){
        this.palavra = palavra;
        this.peso = peso;

    }

    public String get_palavra(){
        return palavra;
    }

    public int get_peso(){
        return peso;
    }


}

