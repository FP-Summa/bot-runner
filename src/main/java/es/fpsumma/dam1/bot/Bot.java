package es.fpsumma.dam1.bot;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import es.fpsumma.dam1.game.Game;
import es.fpsumma.dam1.game.BoardItem;
import es.fpsumma.dam1.game.Movement;
import es.fpsumma.dam1.coord.Position;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Bot implements BoardItem {

    public Bot() {
    }

    public Movement next(Game game, Position position) {

        return Movement.RIGHT;
    }

    @Override
    public char symbol() {
        return 'X';
    }
}
