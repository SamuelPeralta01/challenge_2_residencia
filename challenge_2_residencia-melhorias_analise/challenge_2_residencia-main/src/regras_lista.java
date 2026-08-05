import java.util.ArrayList;

public class regras_lista {

    public  ArrayList<Regra> lista() {
        ArrayList<Regra> regras = new ArrayList<>();




        // Urgência
        regras.add(new Regra("urgente", 2));
        regras.add(new Regra("imediatamente", 2));
        regras.add(new Regra("ação necessária", 3));
        regras.add(new Regra("último aviso", 3));
        regras.add(new Regra("última chance", 3));
        regras.add(new Regra("evite o bloqueio", 3));
        regras.add(new Regra("evite a suspensão", 3));
        regras.add(new Regra("não perca", 2));
        regras.add(new Regra("confirme imediatamente", 3));
        regras.add(new Regra("pix", 2));
        regras.add(new Regra("Taxa", 2));
        regras.add(new Regra("ganhou", 2));
        regras.add(new Regra("envie", 1));
        regras.add(new Regra("prêmio", 2));



// Conta / segurança
        regras.add(new Regra("conta bloqueada", 4));
        regras.add(new Regra("sua conta foi bloqueada", 5));
        regras.add(new Regra("conta será bloqueada", 5));
        regras.add(new Regra("atividade suspeita", 3));
        regras.add(new Regra("acesso incomum", 3));
        regras.add(new Regra("tentativa de login", 3));
        regras.add(new Regra("confirme sua identidade", 4));
        regras.add(new Regra("atualize seu cadastro", 4));
        regras.add(new Regra("confirme suas informações", 3));

// Credenciais
        regras.add(new Regra("informe sua senha", 7));
        regras.add(new Regra("confirme sua senha", 7));
        regras.add(new Regra("digite sua senha", 7));
        regras.add(new Regra("código de verificação", 5));
        regras.add(new Regra("código de segurança", 5));
        regras.add(new Regra("token de acesso", 5));
        regras.add(new Regra("confirme seu login", 5));
        regras.add(new Regra("atualize sua senha", 5));
        regras.add(new Regra("seus dados", 5));

// Financeiro

        regras.add(new Regra("faça um pix", 4));
        regras.add(new Regra("pagamento pendente", 4));
        regras.add(new Regra("cobrança pendente", 4));
        regras.add(new Regra("boleto em aberto", 4));
        regras.add(new Regra("reembolso disponível", 3));
        regras.add(new Regra("estorno disponível", 3));
        regras.add(new Regra("transferência pendente", 4));

// Links
        regras.add(new Regra("clique aqui", 3));
        regras.add(new Regra("acesse o link", 3));
        regras.add(new Regra("abra o link", 3));
        regras.add(new Regra("acesse agora", 3));
        regras.add(new Regra("consulte aqui", 2));
        regras.add(new Regra("veja mais", 2));

// Entregas
        regras.add(new Regra("seu pacote foi retido", 4));
        regras.add(new Regra("taxa pendente", 4));
        regras.add(new Regra("confirme seu endereço", 3));
        regras.add(new Regra("atualize seu endereço", 3));
        regras.add(new Regra("entrega suspensa", 4));
        regras.add(new Regra("encomenda aguardando pagamento", 5));

// Prêmios
        regras.add(new Regra("você foi sorteado", 3));
        regras.add(new Regra("você ganhou", 3));
        regras.add(new Regra("resgate seu prêmio", 4));
        regras.add(new Regra("benefício liberado", 3));
        regras.add(new Regra("prêmio disponível", 3));
        regras.add(new Regra("oferta exclusiva", 2));

        //Autoridade
        regras.add(new Regra("Banco do Brasil", 2));
        regras.add(new Regra("Caixa", 2));
        regras.add(new Regra("Nubank", 2));
        regras.add(new Regra("Receita Federal", 2));
        regras.add(new Regra("Correios", 2));
        regras.add(new Regra("Gov.br", 2));
        regras.add(new Regra("Detran", 2));
        regras.add(new Regra("Serasa", 2));

        return regras;
    }
}
