package model;

import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;

import entidades.Link;

public class LinkModel {

    private HashMap<String, Link> listaLink;

    public LinkModel() {
        listaLink = new HashMap();
    }

    public HashMap<String, Link> getAllLinks() {
        return (listaLink);
    }

    public void setLink(String chave, String link) {

        if (chave == null || link.isEmpty()) {
            return; // chave ou link invalido

        }

        listaLink.put(chave, new Link(link));
    }

    public String getLink(String chave) {

        return (listaLink.get(chave).getUrlOriginal());
    }

    public LocalTime getTime(String chave){
        return(listaLink.get(chave).getTime(););
    }

    public boolean containsKey(String key) {

        return (listaLink.containsKey(key));

    }

    public boolean containsValue(String value) {

        return (listaLink.containsValue(value));

    }

}
