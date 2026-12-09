package software.ulpgc.kata4.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.javalin.http.ContentType;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import software.ulpgc.kata4.application.UseCase;
import software.ulpgc.kata4.infrastructure.adapters.EndPoint;
import software.ulpgc.kata4.infrastructure.adapters.ErrorResponse;

public class FibonacciEndPoint implements EndPoint {
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();
    private final UseCase useCase;
    private final Context context;

    public FibonacciEndPoint(UseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(UseCase useCase, Context context) {
        return new FibonacciEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        String param = context.queryParam("n");
        if (param == null || param.isBlank()) {
            sendError(HttpStatus.BAD_REQUEST, "Falta el parámetro 'n' en la petición. Indica cuántos términos deseas calcular.");
            return;
        }

        try {
            int n = Integer.parseInt(param);
            if (n < 0) {
                sendError(HttpStatus.BAD_REQUEST, "El parámetro 'n' debe ser un número entero mayor o igual que 0.");
                return;
            }
            context.status(HttpStatus.OK)
                    .contentType(ContentType.APPLICATION_JSON)
                    .result(useCase.execute(param));
        } catch (NumberFormatException e) {
            sendError(HttpStatus.BAD_REQUEST, "El parámetro 'n' debe ser un número entero válido.");
        }
    }

    private void sendError(HttpStatus status, String message) {
        context.status(status)
                .contentType(ContentType.APPLICATION_JSON)
                .result(GSON.toJson(new ErrorResponse(status.getCode(), message)));
    }
}
