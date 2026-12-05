package util;

import com.sun.net.httpserver.HttpServer;
import javafx.scene.web.WebView;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class PlayerYoutube {
    private static HttpServer servidor;
    private static String paginaAtual = "";

    private static void iniciarServidor() throws Exception {
        if (servidor != null) return;   // só liga uma vez
        servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", 8765), 0);
        servidor.createContext("/", troca -> {
            byte[] corpo = paginaAtual.getBytes(StandardCharsets.UTF_8);
            troca.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
            troca.sendResponseHeaders(200, corpo.length);
            try (OutputStream os = troca.getResponseBody()) {
                os.write(corpo);
            }
        });
        servidor.start();
    }

    public static WebView criarPlayer(String linkYoutube) {
        String id = linkYoutube.substring(linkYoutube.indexOf("v=") + 2);
        if (id.contains("&")) id = id.substring(0, id.indexOf("&"));

        paginaAtual = "<html><body style='margin:0;background:#000'>"
                + "<iframe width='100%' height='100%' frameborder='0' allowfullscreen "
                + "referrerpolicy='strict-origin-when-cross-origin' "
                + "src='https://www.youtube.com/embed/" + id + "'></iframe>"
                + "</body></html>";

        WebView webView = new WebView();
        webView.setPrefSize(640, 360);
        try {
            iniciarServidor();
            webView.getEngine().load("http://127.0.0.1:8765/");
        } catch (Exception e) {
            e.printStackTrace();   // se o servidor não subir, o vídeo não carrega
        }
        return webView;
    }
}