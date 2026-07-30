import java.util.ArrayList;

public class regras_lista {

    public  ArrayList<Regra> lista() {
        ArrayList<Regra> regras = new ArrayList<>();

        regras.add(new Regra("pix", 2));
        regras.add(new Regra("urgente", 3));
        regras.add(new Regra("clique aqui", 5));

        return regras;
    }
}
