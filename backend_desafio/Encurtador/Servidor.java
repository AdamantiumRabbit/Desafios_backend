package Encurtador;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class Servidor {

    public Servidor() {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", new EncurtaControle());

        server.setExecutor(null);
        server.start();
    }
}
