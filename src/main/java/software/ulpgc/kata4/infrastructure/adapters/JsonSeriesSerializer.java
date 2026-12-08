package software.ulpgc.kata4.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.kata4.application.ports.SeriesSerializer;

public class JsonSeriesSerializer implements SeriesSerializer {
    @Override
    public String serialize(int[] series) {
        return new Gson().toJson(series);
    }
}
