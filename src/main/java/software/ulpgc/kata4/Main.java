package software.ulpgc.kata4;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.ContentType;
import io.javalin.http.HttpStatus;
import software.ulpgc.kata4.infrastructure.adapters.ErrorResponse;
import software.ulpgc.kata4.infrastructure.adapters.JsonSeriesSerializer;
import software.ulpgc.kata4.infrastructure.adapters.endpoints.FibonacciEndPoint;
import software.ulpgc.kata4.infrastructure.adapters.endpoints.HolaEndPoint;
import software.ulpgc.kata4.application.usecases.FibonacciCalculationUseCase;

public class Main {
    static void main() {
        Javalin javalin = Javalin.create(c->create(c))
                .start(8081);

    }

    private static void create(JavalinConfig config) {
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        config.routes.get("/saludo/{name}", context -> HolaEndPoint.use(context).execute());
        config.routes.get("/fibonacci", context -> FibonacciEndPoint.use(new FibonacciCalculationUseCase(new JsonSeriesSerializer()), context).execute());
        config.routes.error(404, context -> context.status(HttpStatus.NOT_FOUND)
                .contentType(ContentType.APPLICATION_JSON)
                .result(gson.toJson(new ErrorResponse(404, "El recurso '" + context.path() + "' no existe."))));
    }
}
