package Encurtador;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class GerenciadorLink {

    public void gravarLink(String link) {

        if (link.isEmpty()) {
            System.out.println("link não gravado");
        } else {
            System.out.println("link gravado");
        }

    }

    // hash tera no minimo 5 caracteres e no maximo 10
    public String gerarHash(String link) throws NoSuchAlgorithmException {

        MessageDigest hasher = MessageDigest.getInstance("SHA-1");
        byte[] hashBinario = hasher.digest(link.getBytes(StandardCharsets.UTF_8));
        String hash = HexFormat.of().formatHex(hashBinario);

        hash = hash.substring(0, 4) + hash.substring(hash.length() - 4);
        return (hash);
    }

}
