package services;

import model.LinkModel;
import java.time.Duration;
import java.time.LocalTime;

public class RedirecionaService {

    private LinkModel lm;
    

    public RedirecionaService(LinkModel lm) {
        this.lm = lm;
    }

    private boolean tempoInvalido(String chave){
    
        long tempoValido = 0;

        try{
             tempoValido = Duration
            .between(lm.getTime(chave), LocalTime.now())
            .toMinutes();

        }
        
        catch(ArithmeticException e){
            return(true);
        }

        finally{
            System.out.println("tempo valido " + tempoValido );
            
            //se ultrapassar 2 minuto o link expira
            if(tempoValido < 1){

                return(false);

            }
        }

        return(true);
    }

    //consulta o link curto e retorna o link original
    public String redirecionaLink(String chave) {
        
        if (chave.isEmpty()) {// erro ao converter a string -1 no redirecionaControle

            return ("{\"url\": \"erro\"}");
        }

        if (!lm.containsKey(chave)) {
            return ("{\"url\": \"não existe link correspondente para esse endereço\"}");
        }

        if(tempoInvalido(chave)){
            
            return("{\"url\": \"esse link teve o tempo expirado\"}");
        }

        String resposta = lm.getLink(chave);

        return (resposta);
    }

}
