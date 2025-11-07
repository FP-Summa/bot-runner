package es.fpsumma.dam1.game;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Free implements BoardItem{

    public Free() {
    }

    @Override
    public boolean isFree() {
        return true;
    }
    @Override
    public char symbol() {
        return ' ';
    }
}
