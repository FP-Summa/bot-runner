package es.fpsumma.dam1.store;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import es.fpsumma.dam1.game.BoardItem;

import java.nio.file.Path;

public class Store {
    static ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);


    public static void saveList(Path file, BoardItem[][] board) throws Exception {
        mapper.writeValue(file.toFile(), board);
    }

    public static BoardItem[][] load(Path file) throws Exception {
        return mapper.readValue(file.toFile(), new TypeReference<>() {});
    }

}