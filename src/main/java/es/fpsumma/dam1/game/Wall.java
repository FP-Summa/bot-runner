package es.fpsumma.dam1.game;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Wall implements BoardItem{
    public Wall() {
    }

    @Override
    public boolean isFree() {
        return false;
    }
    @Override
    public char symbol() {
        return '#';
    }
}
