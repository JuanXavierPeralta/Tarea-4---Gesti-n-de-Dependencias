package modelo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.io.File;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class JsonContactos {

    // Configuración de la biblioteca Gson
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .setStrictness(Strictness.STRICT)
            .create();

    // Definir el tipo de lista de contactos
    private static final Type TIPO_LISTA
            = new TypeToken<List<persona>>() {
            }.getType();

    // SERIALIZACIÓN: convertir contactos a JSON
    public void exportarJSON(List<persona> contactos, File destino)
            throws IOException {

        try (Writer escritor = Files.newBufferedWriter(
                destino.toPath(), StandardCharsets.UTF_8)) {

            gson.toJson(contactos, TIPO_LISTA, escritor);
        }
    }

    // DESERIALIZACIÓN: recuperar contactos desde JSON
    public List<persona> importarJSON(File origen)
            throws IOException {

        try (Reader lector = Files.newBufferedReader(
                origen.toPath(), StandardCharsets.UTF_8)) {

            List<persona> contactos
                    = gson.fromJson(lector, TIPO_LISTA);

            if (contactos == null) {
                throw new IOException("json.error.lista");
            }

            return contactos;

        } catch (com.google.gson.JsonParseException ex) {

            throw new IOException("json.error.formato", ex);
        }
    }
}
