package software.ulpgc.kata4.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.ContentType;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import software.ulpgc.kata4.infrastructure.adapters.EndPoint;
import software.ulpgc.kata4.infrastructure.adapters.ErrorResponse;

import java.util.Map;

public class HolaEndPoint implements EndPoint {
    private static final Gson GSON = new Gson();
    private final Context context;

    private HolaEndPoint(Context context) {
        this.context = context;
    }

    public static EndPoint use(Context context) {
        return new HolaEndPoint(context);
    }

    @Override
    public void execute() {
        String name = context.pathParam("name");
        if (name.isBlank()) {
            context.status(HttpStatus.BAD_REQUEST)
                    .contentType(ContentType.APPLICATION_JSON)
                    .result(GSON.toJson(new ErrorResponse(400, "El nombre no puede estar vacío.")));
            return;
        }
        String json = GSON.toJson(Map.of("greeting", "Bienvenido, " + name + "!!!"));
        context.status(HttpStatus.OK)
                .contentType(ContentType.APPLICATION_JSON)
                .result(json);
    }
}