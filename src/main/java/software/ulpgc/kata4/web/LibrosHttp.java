package software.ulpgc.kata4.web;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import io.javalin.http.Context;
import software.ulpgc.kata4.catalogo.Catalogo;

import java.util.Map;

public final class LibrosHttp {
    private final Catalogo catalogo;
    private final Gson gson;

    public LibrosHttp(Catalogo catalogo, Gson gson) {
        this.catalogo = catalogo;
        this.gson = gson;
    }

    public void consultar(Context ctx) {
        int id;
        try {
            id = Integer.parseInt(ctx.pathParam("id"));
        } catch (NumberFormatException error) {
            responder(ctx, 400, Map.of("error", "El id debe ser un entero positivo"));
            return;
        }

        if (id <= 0) {
            responder(ctx, 400, Map.of("error", "El id debe ser un entero positivo"));
            return;
        }

        catalogo.buscar(id).ifPresentOrElse(
                libro -> responder(ctx, 200, libro),
                () -> responder(ctx, 404, Map.of("error", "Libro no encontrado")));
    }

    public void crear(Context ctx) {
        try {
            JsonObject datos = gson.fromJson(ctx.body(), JsonObject.class);
            var titulo = datos == null ? null : datos.get("titulo");

            if (titulo == null || !titulo.isJsonPrimitive()
                    || !titulo.getAsJsonPrimitive().isString()) {
                responder(ctx, 400, Map.of("error", "Envía el título como texto"));
                return;
            }

            var libro = catalogo.crear(titulo.getAsString());
            ctx.header("Location", "/libros/" + libro.id());
            responder(ctx, 201, libro);
        } catch (JsonParseException error) {
            responder(ctx, 400, Map.of("error", "El cuerpo debe ser un objeto JSON válido"));
        } catch (IllegalArgumentException error) {
            responder(ctx, 400, Map.of("error", error.getMessage()));
        }
    }

    private void responder(Context ctx, int estado, Object cuerpo) {
        ctx.status(estado)
                .contentType("application/json")
                .result(gson.toJson(cuerpo));
    }
}