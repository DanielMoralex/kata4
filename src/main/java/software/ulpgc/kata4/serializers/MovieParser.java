package software.ulpgc.kata4.serializers;

import software.ulpgc.kata4.model.Movie;

public interface MovieParser {
    Movie from(String str);
}
