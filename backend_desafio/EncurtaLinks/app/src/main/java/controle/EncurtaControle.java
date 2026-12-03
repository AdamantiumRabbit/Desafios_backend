package controle;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import model.LinkModel;
import services.EncurtaService;

public class EncurtaControle implements HttpHandler {

    private EncurtaService es;
    private String url;

    public EncurtaControle(LinkModel lm) {
        es = new EncurtaService(lm);
    }

    public void handle(HttpExchange exchange) throws IOException {
        if ("POST".equals(exchange.getRequestMethod())) {
            url = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);


            url = es.encurtaLink(url);
            sendResponse(url, exchange);
        }

        if ("GET".equals(exchange.getRequestMethod())) {
            url = exchange.getRequestBody().toString();

            sendResponse("funfou brah", exchange);

        } else {
            exchange.sendResponseHeaders(405, -1);

        }

        exchange.close();

    }

    private void sendResponse(String resposta, HttpExchange exchange) throws IOException {

        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(200, resposta.getBytes("UTF-8").length);
        OutputStream os = exchange.getResponseBody();
        os.write(resposta.getBytes());

        url = "";
        os.close();
    }
}
