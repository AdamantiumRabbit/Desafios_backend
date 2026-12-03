package services;

import java.util.UUID;

import model.LinkModel;

public class EncurtaService {

    private LinkModel lm;

    public EncurtaService(LinkModel lm) {

        this.lm = lm;
    }

    //transforma o link do usuario em um link curto e guarda no sistema
    public String encurtaLink(String url) {

        boolean linkValido = false;
        UUID uuid;
        String chave = "";

        do {

            uuid = UUID.randomUUID();

            try {
                chave = uuid.toString().substring(0, 8);

            } catch (Exception e) {
                System.err.println("Erro ao gerar chave: " + e.getMessage());

            }

            //a chave não esta registrada
            if (lm.containsValue(url)) {

                return ("{\"url\" : \"link ja criado\"}");

            } else {

                //valida a chave se esta registrada
                if (!lm.containsKey(chave)) {
                    linkValido = true;
                }

            }

        } while (!linkValido);

        lm.setLink(chave, url);

        return ("http://localhost:8080/red/" + chave);
    }

}
