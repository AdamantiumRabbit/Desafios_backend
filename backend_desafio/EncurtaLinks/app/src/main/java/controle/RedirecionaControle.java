package controle;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import model.LinkModel;
import services.RedirecionaService;

public class RedirecionaControle implements HttpHandler {

    private RedirecionaService rs;

    public RedirecionaControle(LinkModel lm) {

        rs = new RedirecionaService(lm);

    }

    public void handle(HttpExchange exchange) throws IOException {

        String resposta = "";

        if ("GET".equals(exchange.getRequestMethod())) {
            String chave = "";

            try {

                chave = exchange.getRequestURI().toString();
                int ultimaPos = chave.lastIndexOf("/");
                chave = chave.substring(ultimaPos + 1);

            } catch (Exception e) {

                e.printStackTrace();

            }

            resposta = rs.redirecionaLink(chave);

            sendResponse(resposta, exchange);
        }
    }

    private void sendResponse(String resposta, HttpExchange exchange) throws IOException {

        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(200, resposta.getBytes("UTF-8").length);
        OutputStream os = exchange.getResponseBody();
        os.write(resposta.getBytes());

        os.close();
    }
}
