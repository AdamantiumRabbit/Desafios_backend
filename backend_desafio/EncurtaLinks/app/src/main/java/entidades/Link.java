package entidades;

import java.time.LocalTime;

public class Link {

    private LocalTime tempo;
    private String urlOriginal;

    public Link(String urlOriginal) {
        this.urlOriginal = urlOriginal;
        this.tempo = LocalTime.now();
    }

    public String getUrlOriginal() {
        return urlOriginal;
    }

    public void setUrlOriginal(String urlOriginal) {
        this.urlOriginal = urlOriginal;
    }

    public LocalTime getTime(){
        return tempo;
    }

}
