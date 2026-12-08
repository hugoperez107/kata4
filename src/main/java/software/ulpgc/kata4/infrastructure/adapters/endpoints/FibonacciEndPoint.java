package software.ulpgc.kata4.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import software.ulpgc.kata4.application.UseCase;
import software.ulpgc.kata4.infrastructure.adapters.EndPoint;

public class FibonacciEndPoint implements EndPoint {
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
        context.result(useCase.execute(context.queryParam("n")));
    }



}
