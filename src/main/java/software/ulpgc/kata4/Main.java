package software.ulpgc.kata4;

import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;
import io.javalin.Javalin;
import software.ulpgc.kata4.catalogo.Catalogo;
import software.ulpgc.kata4.web.LibrosHttp;

public final class Main {
    public static void main(String[] args) {
        var catalogo = new Catalogo();
        catalogo.crear("Órbitas");
        var gson = new GsonBuilder().setStrictness(Strictness.STRICT).create();
        var http = new LibrosHttp(catalogo, gson);

        Javalin.create(config -> {
            config.routes.get("/libros/{id}", http::consultar);
            config.routes.post("/libros", http::crear);
        }).start(8084);
    }
}